package com.floweditor.editor.ui.connection;

import io.qt.core.QPointF;
import io.qt.gui.QPainterPath;
import io.qt.widgets.QGraphicsPathItem;

public class ConnectionPreviewLine extends QGraphicsPathItem {
    public void updateLine(QPointF start, QPointF end) {
        double dx = (end.x() - start.x()) * 0.5;
        QPointF ctrl1 = new QPointF(start.x() + dx, start.y());
        QPointF ctrl2 = new QPointF(end.x() - dx, end.y());

        QPainterPath path = new QPainterPath(start);
        path.cubicTo(ctrl1, ctrl2, end);
        setPath(path);
    }
}
