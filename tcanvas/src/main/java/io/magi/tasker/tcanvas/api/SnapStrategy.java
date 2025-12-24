package io.magi.tasker.tcanvas.api;

import io.qt.core.QPointF;

public interface SnapStrategy {
    QPointF snap(QPointF point);
}
