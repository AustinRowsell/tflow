
package com.floweditor.ui.components.sidebar.utils;

import io.qt.widgets.QWidget;

public class SidebarDebugOverlay {
    public static void showDebugBorder(QWidget widget) {
        widget.setStyleSheet("border: 1px solid red;");
    }
}
