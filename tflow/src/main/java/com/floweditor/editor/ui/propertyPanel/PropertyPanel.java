package com.floweditor.editor.ui.propertyPanel;

import com.floweditor.editor.api.PropertyInspectable;
import com.floweditor.editor.ui.node.BaseNode;
import io.qt.widgets.QLabel;
import io.qt.widgets.QLayoutItem;
import io.qt.widgets.QVBoxLayout;
import io.qt.widgets.QWidget;

public class PropertyPanel extends QWidget {
    private QVBoxLayout layout;

    public PropertyPanel() {
        setMinimumWidth(250);
        layout = new QVBoxLayout(this);
        layout.setContentsMargins(10, 10, 10, 10);
        layout.setSpacing(8);
    }

    public void showPropertiesFor(BaseNode node) {
        clearPanel(); // Safely removes any previous widgets

        if (node instanceof PropertyInspectable inspectable) {
            QWidget editor = inspectable.createInspector();
            layout.addWidget(editor);
        } else {
            layout.addWidget(new QLabel("No editable properties"));
        }
    }

    public void clearPanel() {
        while (layout.count() > 0) {
            QLayoutItem item = layout.takeAt(0);
            if (item != null && item.widget() != null) {
                item.widget().hide();
                layout.removeWidget(item.widget());
            }
        }
    }
}
