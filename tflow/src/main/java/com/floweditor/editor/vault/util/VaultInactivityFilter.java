package com.floweditor.editor.vault.util;

import io.qt.core.*;

public class VaultInactivityFilter extends QObject {
    private final Runnable callback;

    public VaultInactivityFilter(Runnable callback) {
        this.callback = callback;
    }

    @Override
    public boolean eventFilter(QObject obj, QEvent event) {
        QEvent.Type type = event.type();
        if (type.value() >= QEvent.Type.MouseMove.value()
                && type.value() <= QEvent.Type.KeyRelease.value()) {
            callback.run();
        }
        return false;
    }
} 
