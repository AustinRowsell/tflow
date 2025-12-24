package com.floweditor.ui.nodePalette;

import io.qt.core.QMimeData;
import io.qt.core.QPoint;
import io.qt.core.Qt;
import io.qt.gui.QDrag;
import io.qt.gui.QIcon;
import io.qt.gui.QMouseEvent;
import io.qt.widgets.QTreeWidget;
import io.qt.widgets.QTreeWidgetItem;

public class NodePalettePanel extends QTreeWidget {
    private QPoint dragStartPos;

    public NodePalettePanel() {
        setHeaderHidden(true);
        setDragEnabled(true);

        addCategory("HTTP", "resources/icons/http.png", new String[]{"HttpRequestNode"});
        addCategory("Logic", "resources/icons/logic.png", new String[]{"IfConditionNode"});
    }

    private void addCategory(String name, String iconPath, String[] nodeTypes) {
        QTreeWidgetItem category = new QTreeWidgetItem();
        category.setText(0, name);
        category.setIcon(0, new QIcon(iconPath));
        addTopLevelItem(category);

        for (String type : nodeTypes) {
            QTreeWidgetItem item = new QTreeWidgetItem();
            item.setText(0, type);
            category.addChild(item);
        }
        category.setExpanded(true);
    }

    @Override
    protected void mousePressEvent(QMouseEvent event) {
        super.mousePressEvent(event);
        dragStartPos = event.pos();
    }

    @Override
    protected void mouseMoveEvent(QMouseEvent event) {
        if (dragStartPos == null || currentItem() == null) return;

        int dx = event.pos().x() - dragStartPos.x();
        int dy = event.pos().y() - dragStartPos.y();

        if (Math.sqrt(dx * dx + dy * dy) >= 4) {
            QTreeWidgetItem item = currentItem();
            if (item.parent() == null) return;

            String type = item.text(0);
            System.out.println("Starting drag: " + type); // ✅ Confirm this prints

            QMimeData mimeData = new QMimeData();
            mimeData.setText(type);

            QDrag drag = new QDrag(this);
            drag.setMimeData(mimeData);
            drag.exec(Qt.DropAction.CopyAction); // You can skip pixmap for test
        }
    }
} 
