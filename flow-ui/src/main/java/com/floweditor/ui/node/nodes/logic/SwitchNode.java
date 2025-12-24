package com.floweditor.ui.node.nodes.logic;

import com.floweditor.ui.node.BaseNode;
import com.floweditor.ui.theme.NodeStyleUtil;
import io.qt.widgets.QFrame;
import io.qt.widgets.QLabel;
import io.qt.widgets.QVBoxLayout;
import io.qt.widgets.QWidget;

public class SwitchNode extends BaseNode {
    public SwitchNode() {
        super("Switch");
        setObjectName("BaseNode");
        setMinimumSize(180, 100);

        QVBoxLayout layout = getRootLayout();

        // Header
        QFrame header = new QFrame();
        header.setObjectName("NodeHeader");
        QVBoxLayout headerLayout = new QVBoxLayout(header);
        headerLayout.setContentsMargins(10, 4, 10, 4);
        QLabel title = new QLabel("Switch");
        title.setObjectName("NodeTitle");
        headerLayout.addWidget(title);

        // Body
        QWidget body = new QWidget();
        body.setObjectName("NodeBody");
        QVBoxLayout bodyLayout = new QVBoxLayout(body);
        bodyLayout.setContentsMargins(10, 6, 10, 10);
        bodyLayout.setSpacing(4);

        QLabel info = new QLabel("switch (value)");
        info.setStyleSheet("color: #aaa; font-size: 12px;");
        bodyLayout.addWidget(info);
        bodyLayout.addStretch();

        layout.addWidget(header);
        layout.addWidget(body);

        NodeStyleUtil.applyStyle(this, "logic");
        NodeStyleUtil.addStandardAnchors(this, true, true);
    }
}
