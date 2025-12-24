package com.floweditor.editor.api;

import io.qt.core.QPointF;

public interface SnapStrategy {
    QPointF snap(QPointF point);
}
