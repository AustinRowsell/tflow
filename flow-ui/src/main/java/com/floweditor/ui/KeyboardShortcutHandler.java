package com.floweditor.ui;

import com.floweditor.ui.canvas.FlowCanvas;
import com.floweditor.ui.search.SearchDialog;
import io.qt.core.QEvent;
import io.qt.core.QObject;
import io.qt.core.Qt;
import io.qt.gui.QKeyEvent;

public class KeyboardShortcutHandler extends QObject {
    private final FlowCanvas canvas;

    public KeyboardShortcutHandler(FlowCanvas canvas) {
        this.canvas = canvas;
    }

    @Override
    public boolean eventFilter(QObject obj, QEvent event) {
        if (event.type() == QEvent.Type.KeyPress) {
            QKeyEvent key = (QKeyEvent) event;
            if (key.key() == Qt.Key.Key_P.value() &&
                key.modifiers().testFlag(Qt.KeyboardModifier.ControlModifier)) {

                new SearchDialog(canvas).exec();
                return true;
            }
        }
        return false;
    }
}
