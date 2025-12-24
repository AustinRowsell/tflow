package com.floweditor.editor.ui.canvas;

import com.floweditor.editor.api.CanvasConfig;
import com.floweditor.editor.api.SnapStrategy;
import io.qt.core.QPointF;

public class DefaultSnapStrategy implements SnapStrategy {
    private final CanvasConfig config;

    public DefaultSnapStrategy(CanvasConfig config) {
        this.config = config;
    }

    @Override
    public QPointF snap(QPointF point) {
        double x = Math.round(point.x() / config.fineGridSize) * config.fineGridSize;
        double y = Math.round(point.y() / config.fineGridSize) * config.fineGridSize;
        return new QPointF(x, y);
    }
}
