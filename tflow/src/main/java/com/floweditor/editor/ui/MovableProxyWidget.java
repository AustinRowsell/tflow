package com.floweditor.editor.ui;

import io.qt.widgets.QGraphicsProxyWidget;

public class MovableProxyWidget extends QGraphicsProxyWidget {
    private final Runnable onMove;

    public MovableProxyWidget(Runnable onMove) {
        this.onMove = onMove;
        setFlag(GraphicsItemFlag.ItemIsMovable, true);
        setFlag(GraphicsItemFlag.ItemSendsGeometryChanges, true);
    }

    @Override
    public Object itemChange(GraphicsItemChange change, Object value) {
        if (change == GraphicsItemChange.ItemPositionHasChanged && onMove != null) {
            onMove.run();
        }
        return super.itemChange(change, value);
    }
}
