package io.magi.tasker.tcanvas.core;

import io.magi.tasker.tcanvas.api.CanvasConfig;
import io.magi.tasker.tcanvas.api.GridRenderer;
import io.qt.core.*;
import io.qt.gui.*;
import io.qt.widgets.*;

public class TCanvasScene extends QGraphicsScene {

    private final CanvasConfig config;
    private final GridRenderer gridRenderer;

    public TCanvasScene(CanvasConfig config) {
        this.config = config;
        this.gridRenderer = new DefaultGridRenderer(config);
        setSceneRect(0, 0, 5000, 5000);
    }

    @Override
    protected void drawBackground(QPainter painter, QRectF rect) {
        gridRenderer.drawGrid(painter, rect);
    }

    public QPointF snap(QPointF point) {
        if (!config.snapToGrid) return point;
        double x = Math.round(point.x() / config.gridSize) * config.gridSize;
        double y = Math.round(point.y() / config.gridSize) * config.gridSize;
        return new QPointF(x, y);
    }

    public CanvasConfig getConfig() {
        return config;
    }
}
