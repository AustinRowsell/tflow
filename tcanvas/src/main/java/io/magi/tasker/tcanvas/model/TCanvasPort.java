package io.magi.tasker.tcanvas.model;

import io.qt.core.*;
import io.qt.gui.*;
import io.qt.widgets.*;

public class TCanvasPort implements QGraphicsItem {

    private final boolean isInput;
    private final int radius = 6;

    public TCanvasPort(boolean isInput) {
        this.isInput = isInput;
        setFlags(GraphicsItemFlag.ItemIsSelectable);
    }

    @Override
    public QRectF boundingRect() {
        return new QRectF(-radius, -radius, radius * 2, radius * 2);
    }

    @Override
    public void paint(QPainter painter, QStyleOptionGraphicsItem option, QWidget widget) {
        painter.setRenderHint(QPainter.RenderHint.Antialiasing);

        QColor color = isInput ? new QColor("#4A90E2") : new QColor("#F5A623");
        painter.setBrush(color);
        painter.setPen(new QPen(Qt.PenStyle.NoPen));
        painter.drawEllipse(boundingRect());
    }

    public boolean isInput() {
        return isInput;
    }
}
