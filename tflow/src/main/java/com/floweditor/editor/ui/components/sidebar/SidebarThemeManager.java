
package com.floweditor.editor.ui.components.sidebar;

import io.qt.core.QFile;
import io.qt.widgets.QWidget;

public class SidebarThemeManager {
    public static void applyTheme(QWidget widget, String themePath) {
        QFile file = new QFile(themePath);
        if (file.open(QFile.OpenModeFlag.ReadOnly)) {
            widget.setStyleSheet(file.readAll().toString());
            file.close();
        }
    }
}
