package com.floweditor.ui.canvas;

import com.floweditor.core.api.CanvasConfig;
import com.floweditor.core.model.CanvasDTO;
import com.floweditor.core.model.ConnectionDTO;
import com.floweditor.core.model.NodeDTO;
import com.floweditor.ui.command.AddNodeCommand;
import com.floweditor.ui.command.CommandManager;
import com.floweditor.ui.connection.ConnectionLine;
import com.floweditor.ui.connection.ConnectionPreviewLine;
import com.floweditor.ui.connection.ConnectionPreviewManager;
import com.floweditor.ui.debugger.DebuggerPanel;
import com.floweditor.ui.node.AnchorPoint;
import com.floweditor.ui.node.BaseNode;
import com.floweditor.ui.node.ConnectionAnchor;
import com.floweditor.ui.node.NodeRegistry;
import com.floweditor.ui.propertyPanel.PropertyPanel;
import com.google.gson.Gson;
import io.qt.core.QPoint;
import io.qt.core.QPointF;
import io.qt.core.QRectF;
import io.qt.core.Qt;
import io.qt.gui.*;
import io.qt.widgets.QGraphicsItem;
import io.qt.widgets.QGraphicsProxyWidget;
import io.qt.widgets.QGraphicsView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FlowCanvas extends QGraphicsView {
    private FlowScene scene;
    private Map<BaseNode, QGraphicsProxyWidget> nodeProxies = new HashMap<>();
    private DebuggerPanel debugger;
    private double currentZoom = 1.0;
    private final double zoomStep = 1.1;
    private final double minZoom = 0.25;
    private final double maxZoom = 3.0;
    private QPoint lastPanPoint;
    private CommandManager commandManager; // assign via constructor or setter
    private PropertyPanel propertyPanel;
    private ConnectionPreviewLine connectionPreviewLine;
    private QPointF startAnchorPoint;
    private ConnectionPreviewManager connectionPreviewManager;
    private List<AnchorPoint> anchorPoints = new ArrayList<>();
    private List<ConnectionLine> connections = new ArrayList<>();

    public FlowCanvas(CanvasConfig config, CommandManager commandManager) {
        this.commandManager = commandManager;
        scene = new FlowScene(this, config);
        setScene(scene);
        this.connectionPreviewManager = new ConnectionPreviewManager(scene, connections);


        setRenderHint(QPainter.RenderHint.Antialiasing);
        setAcceptDrops(true);
        setDragMode(DragMode.RubberBandDrag);
        setTransformationAnchor(ViewportAnchor.AnchorUnderMouse);
        setResizeAnchor(ViewportAnchor.AnchorUnderMouse);
        scene.setBackgroundBrush(new QBrush(new QColor("#f0f0f0")));
//        setStyleSheet("background-color: #e0ffe0; border: 1px dashed #009900;");
    }

    public void setPropertyPanel(PropertyPanel panel) {
        this.propertyPanel = panel;
    }

    public void fitToView() {
        QRectF boundingRect = scene().itemsBoundingRect();
        if (!boundingRect.isEmpty()) {
            fitInView(boundingRect, Qt.AspectRatioMode.KeepAspectRatio);
        }
    }

    @Override
    protected void wheelEvent(QWheelEvent event) {
        double factor = event.angleDelta().y() > 0 ? zoomStep : 1.0 / zoomStep;
        double nextZoom = currentZoom * factor;
        if (nextZoom < minZoom || nextZoom > maxZoom) return;
        scale(factor, factor);
        currentZoom = nextZoom;
    }

    @Override
    protected void mousePressEvent(QMouseEvent event) {
        QGraphicsItem item = itemAt(event.pos());
        if (item instanceof AnchorPoint anchor && anchor.getAnchor().getType() == ConnectionAnchor.Type.OUTPUT) {
            connectionPreviewManager.startPreview(anchor);
            startAnchorPoint = anchor.scenePos().add(new QPointF(6, 6));
        } else if (event.button() == Qt.MouseButton.RightButton) {
            lastPanPoint = event.pos();
            setCursor(new QCursor(Qt.CursorShape.ClosedHandCursor));
            event.accept();
        } else if (item instanceof QGraphicsProxyWidget proxy) {
            if (proxy.widget() instanceof BaseNode node && propertyPanel != null) {
                propertyPanel.showPropertiesFor(node);
            }
        } else {
            if (propertyPanel != null) {
                propertyPanel.clearPanel();
            }
        }
        super.mousePressEvent(event);
    }

    @Override
    protected void mouseMoveEvent(QMouseEvent event) {
        if (connectionPreviewManager.isPreviewing()) {
            connectionPreviewManager.updatePreview(mapToScene(event.pos()), anchorPoints);
        } else if (lastPanPoint != null) {
            QPointF oldCenter = mapToScene(lastPanPoint);
            QPointF newCenter = mapToScene(event.pos());
            QPointF delta = oldCenter.subtract(newCenter);

            QTransform moved = new QTransform(transform());
            moved.translate(delta.x(), delta.y());
            setTransform(moved);

            lastPanPoint = event.pos();
            event.accept();
        } else {
            super.mouseMoveEvent(event);
        }
    }

    @Override
    protected void mouseReleaseEvent(QMouseEvent event) {
        if (connectionPreviewManager.isPreviewing()) {
            connectionPreviewManager.completeConnection();
        } else if (event.button() == Qt.MouseButton.RightButton) {
            setCursor(new QCursor(Qt.CursorShape.ArrowCursor));
            lastPanPoint = null;
            event.accept();
        } else {
            super.mouseReleaseEvent(event);
        }
    }

    public void setDebugger(DebuggerPanel debugger) {
        this.debugger = debugger;
    }

    public void logDebug(String msg) {
        if (debugger != null) debugger.log(msg);
    }

    public void addNode(BaseNode node, QPointF position) {
        scene.addNodeWidget(node, position);
    }

    public void clearCanvas() {
        scene.removeAll();
    }

    public void resetZoom() {
        resetTransform();
        currentZoom = 1.0;
    }

    public double getZoomLevel() {
        return currentZoom;
    }

    public String getZoomPercentage() {
        return String.format("%.0f%%", currentZoom * 100);
    }


    public List<BaseNode> getAllNodes() {
        return new ArrayList<>(nodeProxies.keySet());
    }

    public String exportToJson() {
        return CanvasSerializer.serializeCanvas(getScene());
    }

    public void importFromJson(String json) {
        FlowScene flowScene = (FlowScene) scene;
        flowScene.removeAll(); // Clear existing nodes and connections

        Gson gson = new Gson();
        CanvasDTO canvasDTO = gson.fromJson(json, CanvasDTO.class);

        Map<String, BaseNode> idToNodeMap = new HashMap<>();

        // Recreate nodes
        for (NodeDTO dto : canvasDTO.nodes) {
            BaseNode node = NodeRegistry.create(dto.type);

            node.fromDTO(dto); // sets position, title, body, etc.
            idToNodeMap.put(dto.id, node);
            flowScene.addNodeWidget(node, new QPointF(dto.x, dto.y));
        }

        // Recreate connections
        for (ConnectionDTO connDTO : canvasDTO.connections) {
            BaseNode from = idToNodeMap.get(connDTO.fromNodeId);
            BaseNode to = idToNodeMap.get(connDTO.toNodeId);

            if (from != null && to != null) {
                ConnectionLine conn = new ConnectionLine(from, to);
                flowScene.addConnection(conn);
            }
        }
    }

    @Override
    protected void resizeEvent(QResizeEvent event) {
        super.resizeEvent(event);
        scene.updateAnchorPositions();
    }

    @Override
    protected void dragEnterEvent(QDragEnterEvent event) {
        System.out.println("dragEnterEvent fired"); // ✅ This must print
        if (event.mimeData().hasText()) {
            event.acceptProposedAction();
        }
    }

    @Override
    protected void dragMoveEvent(QDragMoveEvent event) {
        if (event.mimeData().hasText()) {
            event.acceptProposedAction();
        }
    }

    @Override
    protected void dropEvent(QDropEvent event) {
        System.out.println("dropEvent fired"); // ✅ Must appear
        if (event.mimeData().hasText()) {
            String type = event.mimeData().text();
            System.out.println("Dropped node type: " + type); // ✅ debug

            BaseNode node = NodeRegistry.create(type);
            if (node == null) {
                System.err.println("Unknown node type: " + type);
                event.ignore();
                return;
            }

            QPointF pos = mapToScene(event.pos());
            QPointF snapped = ((FlowScene) scene()).snapToGrid(pos);

            commandManager.execute(new AddNodeCommand((FlowScene) scene(), node, snapped));
            anchorPoints = getScene().getAllAnchorPoints();
            event.acceptProposedAction();
        } else {
            event.ignore();
        }
    }

    public FlowScene getScene() {
        return (FlowScene) scene();
    }

}
