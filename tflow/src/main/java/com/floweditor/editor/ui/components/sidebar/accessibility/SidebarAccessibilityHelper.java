
package com.floweditor.editor.ui.components.sidebar.accessibility;

import io.qt.widgets.*;

public class SidebarAccessibilityHelper {
    public static void makeAccessible(QWidget widget, String description) {
        widget.setAccessibleDescription(description);
    }
}
