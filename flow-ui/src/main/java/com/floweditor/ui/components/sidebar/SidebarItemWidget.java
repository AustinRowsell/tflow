
package com.floweditor.ui.components.sidebar;

import io.qt.widgets.QVBoxLayout;
import io.qt.widgets.QWidget;

public class SidebarItemWidget extends QWidget {
    public SidebarItemWidget(QWidget innerWidget) {
        QVBoxLayout layout = new QVBoxLayout();
        layout.addWidget(innerWidget);
        setLayout(layout);
    }
}
