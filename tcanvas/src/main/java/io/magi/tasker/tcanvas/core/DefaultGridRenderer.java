package io.magi.tasker.tcanvas.core;

import io.magi.tasker.tcanvas.api.CanvasConfig;
import io.magi.tasker.tcanvas.api.GridRenderer;
import io.qt.core.*;
import io.qt.gui.*;

public class DefaultGridRenderer implements GridRenderer {

    private final CanvasConfig config;

    public DefaultGridRenderer(CanvasConfig config) {
        this.config = config;
    }

    @Override
    public void drawGrid(QPainter painter, QRectF rect) {
        if (!config.showGrid) return;

        painter.setPen(new QPen(new QColor("#dddddd")));

        double left = Math.floor(rect.left() / config.gridSize) * config.gridSize;
        double top = Math.floor(rect.top() / config.gridSize) * config.gridSize;

        for (double x = left; x < rect.right(); x += config.gridSize)
            painter.drawLine((int)x, (int)rect.top(), (int)x, (int)rect.bottom());

        for (double y = top; y < rect.bottom(); y += config.gridSize)
            painter.drawLine((int)rect.left(), (int)y, (int)rect.right(), (int)y);
    }
}
