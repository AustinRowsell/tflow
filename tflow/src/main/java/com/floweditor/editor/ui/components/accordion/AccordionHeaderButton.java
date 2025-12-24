package com.floweditor.editor.ui.components.accordion;

import io.qt.core.Qt;
import io.qt.gui.QKeyEvent;
import io.qt.widgets.QPushButton;

class AccordionHeaderButton extends QPushButton {
    private final Runnable onEnterPress;

    public AccordionHeaderButton(String text, Runnable onEnterPress) {
        super(text);
        this.onEnterPress = onEnterPress;
    }

    @Override
    protected void keyPressEvent(QKeyEvent event) {
        if (event.key() == Qt.Key.Key_Return.value() || event.key() == Qt.Key.Key_Enter.value()) {
            onEnterPress.run();
        } else {
            super.keyPressEvent(event);
        }
    }
}