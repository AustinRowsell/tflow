
package com.floweditor.ui.components.sidebar;

import io.qt.widgets.QFrame;
import io.qt.widgets.QVBoxLayout;

import java.util.ArrayList;
import java.util.List;

public class Sidebar extends QFrame {
    private final QVBoxLayout layout;
    private List<SidebarSection> sections = new ArrayList<>();

    public Sidebar() {
        layout = new QVBoxLayout();
        layout.setSpacing(0);
        layout.setContentsMargins(0, 0, 0, 0);
        setLayout(layout);
        setFixedWidth(220);
        setStyleSheet("background-color: #2c3e50; color: white;");
    }

    public void addSection(SidebarSection section) {
        sections.add(section);
        layout.addWidget(section);
    }

    public void toggleExpand(boolean expanded) {
        setFixedWidth(expanded ? 220 : 60);
        for (SidebarSection section : sections) {
            section.setExpanded(expanded);
        }
    }
}
