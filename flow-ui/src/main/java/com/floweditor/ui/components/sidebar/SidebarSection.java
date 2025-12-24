
package com.floweditor.ui.components.sidebar;

import io.qt.widgets.QGroupBox;
import io.qt.widgets.QVBoxLayout;

import java.util.ArrayList;
import java.util.List;

public class SidebarSection extends QGroupBox {
    private QVBoxLayout layout;
    private List<SidebarItem> items = new ArrayList<>();

    public SidebarSection(String title) {
        super(title);
        layout = new QVBoxLayout(this);
        layout.setContentsMargins(0, 0, 0, 0);  // no padding around items
        layout.setSpacing(4);                  // small gap between items
        setLayout(layout);
        setCheckable(false);
        setStyleSheet("""
    QGroupBox {
        border: none;
        margin-top: 10px; /* Space between sections */
    }
    QGroupBox:title {
        subcontrol-origin: margin;
        left: 4px;
        padding: 2px 0px;
    }
""");
//        setChecked(true);
    }

    public void addItem(SidebarItem item) {
        items.add(item);
        layout.addWidget(item);
    }

    public void setExpanded(boolean expanded) {
        for (SidebarItem item : items) {
            item.setVisible(expanded);
        }
    }
}
