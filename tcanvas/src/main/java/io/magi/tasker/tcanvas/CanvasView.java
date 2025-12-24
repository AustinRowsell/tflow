package io.magi.tasker.tcanvas;

import io.magi.tasker.tflow.api.CanvasConfig;
import io.magi.tasker.tflow.api.Zoomable;
import io.magi.tasker.tflow.ui.debugger.DebuggerPanel;
import io.magi.tasker.tflow.ui.workflow.node.TNode;
import io.qt.core.QPoint;
import io.qt.core.QPointF;
import io.qt.core.Qt;
import io.qt.gui.QMouseEvent;
import io.qt.gui.QPainter;
import io.qt.gui.QWheelEvent;
import io.qt.widgets.QGraphicsItem;
import io.qt.widgets.QGraphicsView;

import static io.qt.widgets.QGraphicsView.ViewportAnchor.AnchorUnderMouse;

public class CanvasView extends QGraphicsView implements Zoomable {
    private QPoint lastMousePos;
    private boolean isDraggingNode = false;
    private DebuggerPanel debugger;
    private double zoom = 1.0;

    public CanvasView(CanvasConfig config) {
        super.setScene(new CanvasScene(config));
        setRenderHint(QPainter.RenderHint.Antialiasing, true);
        setTransformationAnchor(AnchorUnderMouse);
        setDragMode(DragMode.ScrollHandDrag);
        setViewportUpdateMode(ViewportUpdateMode.FullViewportUpdate);

        centerOn(0, 0); // focus top-left
    }

    public void setDebugger(DebuggerPanel debugger) {
        this.debugger = debugger;
    }

    public void logDebug(String msg) {
        if (debugger != null) debugger.log(msg);
    }


    @Override
    public void setZoom(double factor) {
        this.zoom = factor;
        resetTransform();
        scale(factor, factor);
    }

    @Override
    public double getZoom() {
        return zoom;
    }

    @Override
    public void zoomIn() {
        setZoom(zoom * 1.1);
    }

    @Override
    public void zoomOut() {
        setZoom(zoom / 1.1);
    }

    @Override
    protected void wheelEvent(QWheelEvent event) {
        double scaleFactor = event.angleDelta().y() > 0 ? 1.15 : 1.0 / 1.15;
        scale(scaleFactor, scaleFactor);
    }

    @Override
    protected void mousePressEvent(QMouseEvent event) {
        logDebug("Mouse Press at " + event.pos().toString());
        if (itemAt(event.pos()) != null) {
            isDraggingNode = true;
            logDebug("Node press detected.");
        } else {
            isDraggingNode = false;
            lastMousePos = event.pos();
            logDebug("Canvas press.");
        }
        super.mousePressEvent(event);
    }

    @Override
    protected void mouseMoveEvent(QMouseEvent event) {
        if (debugger != null) debugger.updateMouseCoords(mapToScene(event.pos()));
        if (!isDraggingNode && event.buttons().testFlag(Qt.MouseButton.LeftButton)) {
            QPoint delta = event.pos().subtract(lastMousePos);
            translate(delta.x(), delta.y());
            lastMousePos = event.pos();
            logDebug("Canvas translated.");
        }
        super.mouseMoveEvent(event);
    }

    public void addSnappedItem(QGraphicsItem item, QPointF position) {
        QPointF snapped = getScene().snapToGrid(position);
        item.setPos(snapped);
        getScene().addItem(item);
        if (item instanceof TNode node) {
            node.nodeSelected.connect(() ->
                    logDebug("Node selected: " + node.data(0))
            );
            node.dragCompleted.connect((duration, distance) ->
                    logDebug("Node drag completed - Duration: " + duration + "ms, Distance: " + String.format("%.2f", distance))
            );
        }

        logDebug("Item added at: " + snapped.toString());
    }

    public CanvasScene getScene() {
        return (CanvasScene) scene();
    }
}
