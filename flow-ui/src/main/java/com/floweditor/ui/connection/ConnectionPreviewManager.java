package com.floweditor.ui.connection;

import com.floweditor.ui.node.AnchorPoint;
import com.floweditor.ui.node.ConnectionAnchor;
import io.qt.core.QPointF;
import io.qt.gui.QColor;
import io.qt.gui.QPainterPath;
import io.qt.gui.QPen;
import io.qt.widgets.QGraphicsPathItem;
import io.qt.widgets.QGraphicsScene;

import java.util.List;

public class ConnectionPreviewManager {
    private final QGraphicsScene scene;
    private final QGraphicsPathItem previewLine;
    private AnchorPoint startAnchor;
    private AnchorPoint currentTarget;
    private final List<ConnectionLine> connections;

    public ConnectionPreviewManager(QGraphicsScene scene, List<ConnectionLine> connections) {
        this.scene = scene;
        this.connections = connections;
        this.previewLine = new QGraphicsPathItem();
        QPen pen = new QPen(new QColor("#AAAAAA"));
        pen.setWidth(2);
        previewLine.setPen(pen);
        previewLine.setZValue(-1); // behind anchors
    }

    public void startPreview(AnchorPoint start) {
        this.startAnchor = start;
        if (!scene.items().contains(previewLine)) {
            scene.addItem(previewLine);
        }
    }

    public void updatePreview(QPointF currentPos, List<AnchorPoint> allAnchors) {
        if (startAnchor == null) return;

        QPointF start = startAnchor.scenePos().add(new QPointF(6, 6));
        QPointF end = currentPos;

        double dx = (end.x() - start.x()) * 0.5;
        QPointF ctrl1 = new QPointF(start.x() + dx, start.y());
        QPointF ctrl2 = new QPointF(end.x() - dx, end.y());

        QPainterPath path = new QPainterPath(start);
        path.cubicTo(ctrl1, ctrl2, end);
        previewLine.setPath(path);

        highlightClosestTarget(currentPos, allAnchors);
    }

    private void highlightClosestTarget(QPointF cursorPos, List<AnchorPoint> allAnchors) {
        AnchorPoint best = null;
        double minDist = 24; // snap radius

        for (AnchorPoint point : allAnchors) {
            if (point == startAnchor) continue;
            if (!isCompatibleTarget(point)) continue;

            double dist = point.scenePos().subtract(cursorPos).manhattanLength();
            if (dist < minDist) {
                minDist = dist;
                best = point;
            }
        }

        if (currentTarget != null && currentTarget != best) {
            currentTarget.setBrush(new QColor("#28c76f")); // reset
        }

        if (best != null) {
            best.setBrush(new QColor("#FFD700")); // highlight
        }

        currentTarget = best;
    }

    private boolean isCompatibleTarget(AnchorPoint point) {
        return startAnchor.getAnchor().getType() == ConnectionAnchor.Type.OUTPUT
                && point.getAnchor().getType() == ConnectionAnchor.Type.INPUT;
    }

    public void completeConnection() {
        if (startAnchor != null && currentTarget != null) {
            ConnectionLine line = new ConnectionLine(startAnchor.getAnchor().getNode(), currentTarget.getAnchor().getNode());
            connections.add(line);
            scene.addItem(line);
        }
        cancelPreview();
    }

    public void cancelPreview() {
        scene.removeItem(previewLine);
        previewLine.setPath(new QPainterPath());
        if (currentTarget != null) {
            currentTarget.setBrush(new QColor("#28c76f"));
            currentTarget = null;
        }
        startAnchor = null;
    }

    public AnchorPoint getStartAnchor() {
        return startAnchor;
    }

    public AnchorPoint getTargetAnchor() {
        return currentTarget;
    }

    public boolean isPreviewing() {
        return startAnchor != null;
    }
}
