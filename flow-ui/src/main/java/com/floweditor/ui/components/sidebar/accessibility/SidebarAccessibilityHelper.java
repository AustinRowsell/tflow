
package com.floweditor.ui.components.sidebar.accessibility;

import io.qt.widgets.QWidget;

public class SidebarAccessibilityHelper {
    public static void makeAccessible(QWidget widget, String description) {
        widget.setAccessibleDescription(description);
    }
}
