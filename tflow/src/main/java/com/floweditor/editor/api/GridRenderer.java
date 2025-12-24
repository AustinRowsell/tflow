package com.floweditor.editor.api;

import io.qt.core.QRectF;
import io.qt.gui.QPainter;

public interface GridRenderer {
    void drawGrid(QPainter painter, QRectF rect);
}
