package com.floweditor.ui.connection;

import com.floweditor.ui.node.BaseNode;
import io.qt.core.QLineF;
import io.qt.core.QPointF;
import io.qt.gui.QColor;
import io.qt.gui.QPainter;
import io.qt.gui.QPainterPath;
import io.qt.gui.QPen;
import io.qt.widgets.QGraphicsLineItem;
import io.qt.widgets.QStyleOptionGraphicsItem;
import io.qt.widgets.QWidget;

public class ConnectionLine extends QGraphicsLineItem {
    private BaseNode fromNode;
    private BaseNode toNode;
    private String fromNodeId;
    private String toNodeId;

    // For temporary (preview) connections
    public ConnectionLine(QPointF start, QPointF end) {
        super(new QLineF(start, end));
        setPen(new QPen(QColor.fromRgb(0, 120, 215), 2));
        setZValue(-1);
    }

    public ConnectionLine(BaseNode from, BaseNode to) {
        this.fromNode = from;
        this.toNode = to;
        this.fromNodeId = from.getId(); // Ensure BaseNode has getId()
        this.toNodeId = to.getId();

        QPointF start = fromNode.getOutputAnchorPoint();
        QPointF end = toNode.getInputAnchorPoint();
        setLine(new QLineF(start, end));

        setPen(new QPen(QColor.fromRgb(0, 120, 215), 2));
        setZValue(-1); // behind nodes
    }

    public void updateLine(QPointF start, QPointF end) {
        setLine(new QLineF(start, end));
    }

    @Override
    public void paint(QPainter painter, QStyleOptionGraphicsItem option, QWidget widget) {
        painter.setRenderHint(QPainter.RenderHint.Antialiasing);
        painter.setPen(new QPen(new QColor("#CCCCCC"), 2));

        QPointF start = fromNode.getOutputAnchorPoint();
        QPointF end = toNode.getInputAnchorPoint();

        // Optional: draw bezier instead of straight line
        double dx = (end.x() - start.x()) * 0.5;
        QPointF ctrl1 = new QPointF(start.x() + dx, start.y());
        QPointF ctrl2 = new QPointF(end.x() - dx, end.y());

        QPainterPath path = new QPainterPath(start);
        path.cubicTo(ctrl1, ctrl2, end);

        painter.drawPath(path);
    }

    public String getStartNodeId() {
        return fromNodeId;
    }

    public String getEndNodeId() {
        return toNodeId;
    }

    public BaseNode getFromNode() {
        return fromNode;
    }

    public BaseNode getToNode() {
        return toNode;
    }
}
