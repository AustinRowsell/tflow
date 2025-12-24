
package com.floweditor.ui.components.sidebar;

import io.qt.gui.QIcon;
import io.qt.widgets.QHBoxLayout;
import io.qt.widgets.QLabel;
import io.qt.widgets.QPushButton;

public class SidebarItem extends QPushButton {
    private QLabel label;
    private QLabel badge;

    public SidebarItem(String text, QIcon icon, Runnable onClick) {
        super();
        setIcon(icon);
        setCheckable(true);
        setLayout(new QHBoxLayout());
        label = new QLabel(text);
        badge = new QLabel();
        badge.setVisible(false);

        QHBoxLayout layout = (QHBoxLayout) this.layout();
        layout.setContentsMargins(5, 2, 5, 2);  // reduce top/bottom padding
        layout.setSpacing(5);                  // icon-label-badge spacing
        setMinimumHeight(32);
        QLabel iconLabel = new QLabel();
        iconLabel.setPixmap(icon.pixmap(24, 24));
        layout.addWidget(iconLabel);
        layout.addWidget(label);
        layout.addStretch();
        layout.addWidget(badge);

        clicked.connect(onClick::run);
    }

    public void setBadge(int value) {
        if (value > 0) {
            badge.setText(String.valueOf(value));
            badge.setVisible(true);
        } else {
            badge.setVisible(false);
        }
    }

    public void setExpanded(boolean expanded) {
        label.setVisible(expanded);
    }
}
