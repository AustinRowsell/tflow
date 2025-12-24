package com.floweditor.ui.vault.util;

import io.qt.core.QEvent;
import io.qt.core.QObject;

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
