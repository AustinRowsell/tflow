
package com.floweditor.editor.ui.components.sidebar.utils;

import io.qt.widgets.*;

public class SidebarDebugOverlay {
    public static void showDebugBorder(QWidget widget) {
        widget.setStyleSheet("border: 1px solid red;");
    }
}
