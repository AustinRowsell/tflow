package com.floweditor.editor.ui.canvas;

import com.floweditor.editor.api.CanvasConfig;
import com.floweditor.editor.api.GridRenderer;
import io.qt.core.QRectF;
import io.qt.gui.QColor;
import io.qt.gui.QPainter;
import io.qt.gui.QPen;

public class DefaultGridRenderer implements GridRenderer {
    private final CanvasConfig config;

    public DefaultGridRenderer(CanvasConfig config) {
        this.config = config;
    }

    @Override
    public void drawGrid(QPainter painter, QRectF rect) {
        if (!config.showGrid) return;

        QPen finePen = new QPen(new QColor(220, 240, 240, 50)); // light lines
        finePen.setWidth(1);
        QPen boldPen = new QPen(new QColor(0, 128, 128, 50));   // bold lines
        boldPen.setWidth(1);

        double left = Math.floor(rect.left());
        double top = Math.floor(rect.top());
        double right = Math.ceil(rect.right());
        double bottom = Math.ceil(rect.bottom());

        // Vertical lines
        for (int x = (int)(left - left % config.fineGridSize); x < right; x += config.fineGridSize) {
            painter.setPen(x % config.boldGridSize == 0 ? boldPen : finePen);
            painter.drawLine(x, (int)top, x, (int)bottom);
        }

        // Horizontal lines
        for (int y = (int)(top - top % config.fineGridSize); y < bottom; y += config.fineGridSize) {
            painter.setPen(y % config.boldGridSize == 0 ? boldPen : finePen);
            painter.drawLine((int)left, y, (int)right, y);
        }
    }
}
