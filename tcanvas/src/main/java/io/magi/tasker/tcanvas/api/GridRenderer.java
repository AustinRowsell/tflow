package io.magi.tasker.tcanvas.api;

import io.qt.gui.QPainter;
import io.qt.core.QRectF;

public interface GridRenderer {
    void drawGrid(QPainter painter, QRectF rect);
}
