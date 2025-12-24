package com.floweditor.ui.canvas;

import com.floweditor.core.api.CanvasConfig;
import com.floweditor.core.api.GridRenderer;
import com.floweditor.core.api.SnapStrategy;
import com.floweditor.ui.MovableProxyWidget;
import com.floweditor.ui.connection.ConnectionLine;
import com.floweditor.ui.node.AnchorPoint;
import com.floweditor.ui.node.BaseNode;
import com.floweditor.ui.node.ConnectionAnchor;
import io.qt.core.QPoint;
import io.qt.core.QPointF;
import io.qt.core.QRectF;
import io.qt.core.Qt;
import io.qt.gui.QColor;
import io.qt.gui.QPainter;
import io.qt.gui.QPen;
import io.qt.widgets.*;

import java.util.*;

public class FlowScene extends QGraphicsScene {
    private final List<ConnectionLine> connections = new ArrayList<>();
    private final List<BaseNode> nodes = new ArrayList<>();
    private QGraphicsLineItem guideX, guideY;
    private final CanvasConfig config;
    private final GridRenderer gridRenderer;
    private final SnapStrategy snapStrategy;
    private ConnectionLine tempConnection = null;
    private BaseNode connectionStartNode = null;
    private QPointF connectionStartPoint = null;
    private final Map<BaseNode, QGraphicsProxyWidget> nodeProxies = new HashMap<>();
    private final Map<ConnectionAnchor, AnchorPoint> anchorVisualMap = new HashMap<>();
    private QGraphicsProxyWidget proxy;

    public FlowScene(QWidget parent, CanvasConfig config) {
        super(parent);
        this.config = config;
        this.gridRenderer = new DefaultGridRenderer(config);
        this.snapStrategy = new DefaultSnapStrategy(config);
        setSceneRect(0, 0, 5000, 5000);
        guideX = new QGraphicsLineItem();
        guideY = new QGraphicsLineItem();
        guideX.setPen(new QPen(new QColor(255, 0, 0, 150), 1, Qt.PenStyle.DashLine));
        guideY.setPen(new QPen(new QColor(255, 0, 0, 150), 1, Qt.PenStyle.DashLine));
        addItem(guideX);
        addItem(guideY);
        guideX.setVisible(false);
        guideY.setVisible(false);
//        setBackgroundBrush(new QBrush(new QColor("#f0f0f0")));
    }

    public void updateAnchorPositions() {
        for (Map.Entry<ConnectionAnchor, AnchorPoint> entry : anchorVisualMap.entrySet()) {
            ConnectionAnchor anchor = entry.getKey();
            AnchorPoint point = entry.getValue();
            BaseNode node = anchor.getNode();
            QGraphicsProxyWidget proxy = node.getProxy();

            if (proxy == null) continue;

            QRectF bounds = proxy.boundingRect();
            QPointF pos = proxy.pos();

            if (anchor.getType() == ConnectionAnchor.Type.INPUT) {
                point.setPos(pos.x() - 6, pos.y() + bounds.height() / 2 - 6);
            } else {
                point.setPos(pos.x() + bounds.width() - 6, pos.y() + bounds.height() / 2 - 6);
            }
        }
    }

    public void startConnection(BaseNode fromNode, QPointF scenePos) {
        this.connectionStartNode = fromNode;
        this.connectionStartPoint = scenePos;

        tempConnection = new ConnectionLine(scenePos, scenePos);
        addItem(tempConnection);
    }

    public void updateConnection(QPointF currentPos) {
        if (tempConnection != null) {
            tempConnection.updateLine(connectionStartPoint, currentPos);
        }
    }

    public void finalizeConnection(BaseNode toNode) {
        if (tempConnection != null && connectionStartNode != null) {
            removeItem(tempConnection);

            ConnectionLine line = new ConnectionLine(connectionStartNode, toNode);
            addConnection(line);

            tempConnection = null;
            connectionStartNode = null;
            connectionStartPoint = null;
        }
    }

    public void cancelConnection() {
        if (tempConnection != null) {
            removeItem(tempConnection);
            tempConnection = null;
            connectionStartNode = null;
            connectionStartPoint = null;
        }
    }

    public List<AnchorPoint> getAllAnchorPoints() {
        return new ArrayList<>(anchorVisualMap.values());
    }

    @Override
    protected void drawBackground(QPainter painter, QRectF rect) {
        gridRenderer.drawGrid(painter, rect);
    }

    public QPointF snapToGrid(QPointF point) {
        if (!config.snapToGrid) return point;
        return this.snapStrategy.snap(point);
    }

    public void setProxy(QGraphicsProxyWidget proxy) {
        this.proxy = proxy;
    }

    public QGraphicsProxyWidget getProxy() {
        return proxy;
    }

    public void updateGuides(QGraphicsItem movingItem) {
        double tol = 5.0;
        guideX.setVisible(false);
        guideY.setVisible(false);

        QRectF rect = movingItem.sceneBoundingRect();
        double cx = rect.center().x();
        double cy = rect.center().y();

        for (QGraphicsItem item : items()) {
            if (item == movingItem || !(item instanceof BaseNode)) continue;

            QRectF r = item.sceneBoundingRect();
            double tx = r.center().x();
            double ty = r.center().y();

            if (Math.abs(cx - tx) < tol) {
                guideX.setLine(tx, sceneRect().top(), tx, sceneRect().bottom());
                guideX.setVisible(true);
            }
            if (Math.abs(cy - ty) < tol) {
                guideY.setLine(sceneRect().left(), ty, sceneRect().right(), ty);
                guideY.setVisible(true);
            }
        }
    }

    public void removeAll() {
        clear();
        connections.clear();
        nodes.clear();
    }

    public void addConnection(ConnectionLine connection) {
        addItem(connection);
        connections.add(connection);
    }

    public void removeConnection(ConnectionLine connection) {
        removeItem(connection);
        connections.remove(connection);
    }

    public List<BaseNode> getNodes() {
        return Collections.unmodifiableList(nodes);
    }

    public List<ConnectionLine> getConnections() {
        return Collections.unmodifiableList(connections);
    }

    public void addNodeWidget(BaseNode node, QPointF position) {
        // Snap to grid
        QPointF snapped = snapToGrid(position);

        // Create and place the proxy
        MovableProxyWidget proxy = new MovableProxyWidget(this::updateAnchorPositions);
        addItem(proxy);
        proxy.setWidget(node);
        proxy.setPos(snapped);
        proxy.setFlag(QGraphicsItem.GraphicsItemFlag.ItemIsMovable, true);
        proxy.setFlag(QGraphicsItem.GraphicsItemFlag.ItemSendsGeometryChanges, true);

        // ✅ Safely apply shadow after widget is added
        QGraphicsDropShadowEffect shadow = new QGraphicsDropShadowEffect();
        shadow.setBlurRadius(12);
        shadow.setColor(new QColor(0, 0, 0, 60));
        shadow.setOffset(2, 2);
        proxy.setGraphicsEffect(shadow); // ✅ Apply to proxy, not node

        // Store reverse references
        node.setNodePosition(new QPoint((int) snapped.x(), (int) snapped.y()));
        node.setProxy(proxy);

        for (ConnectionAnchor anchor : node.getInputAnchors()) {
            AnchorPoint point = new AnchorPoint(anchor);
            addItem(point);
            anchorVisualMap.put(anchor, point);
        }

        for (ConnectionAnchor anchor : node.getOutputAnchors()) {
            AnchorPoint point = new AnchorPoint(anchor);
            addItem(point);
            anchorVisualMap.put(anchor, point);
        }
        // Track node
        nodes.add(node);
        nodeProxies.put(node, proxy);

        updateAnchorPositions();
        System.out.println("✔ Node widget added at " + snapped); // ✅ Log this

    }

    public void removeNodeWidget(BaseNode node) {
        QGraphicsProxyWidget proxy = nodeProxies.get(node);
        if (proxy != null) {
            removeItem(proxy);
        }
        nodeProxies.remove(node);
        nodes.remove(node);
    }
}
