
package com.floweditor.editor.ui.components.sidebar;

import io.qt.widgets.*;

public class SidebarItemWidget extends QWidget {
    public SidebarItemWidget(QWidget innerWidget) {
        QVBoxLayout layout = new QVBoxLayout();
        layout.addWidget(innerWidget);
        setLayout(layout);
    }
}
