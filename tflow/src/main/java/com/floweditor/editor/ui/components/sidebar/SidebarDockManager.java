
package com.floweditor.editor.ui.components.sidebar;

import io.qt.core.Qt;
import io.qt.widgets.*;

public class SidebarDockManager {
    public static void dockSidebar(QMainWindow window, Sidebar sidebar, Qt.DockWidgetArea area) {
        QDockWidget dock = new QDockWidget("Sidebar");
        dock.setWidget(sidebar);
        dock.setFeatures(
                QDockWidget.DockWidgetFeature.DockWidgetMovable,
                QDockWidget.DockWidgetFeature.DockWidgetFloatable
        );
        window.addDockWidget(area, dock);
    }
}
