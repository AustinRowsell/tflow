package com.floweditor.ui.node.nodes.math;

import com.floweditor.ui.node.BaseNode;
import com.floweditor.ui.theme.NodeStyleUtil;
import io.qt.widgets.QFrame;
import io.qt.widgets.QLabel;
import io.qt.widgets.QVBoxLayout;
import io.qt.widgets.QWidget;

public class MathNode extends BaseNode {
    public MathNode() {
        super("Math");
        setObjectName("BaseNode");
        setMinimumSize(180, 100);

        QVBoxLayout layout = getRootLayout();

        // Header
        QFrame header = new QFrame();
        header.setObjectName("NodeHeader");
        QVBoxLayout headerLayout = new QVBoxLayout(header);
        headerLayout.setContentsMargins(10, 4, 10, 4);
        QLabel title = new QLabel("Math Node");
        title.setObjectName("NodeTitle");
        headerLayout.addWidget(title);

        // Body
        QWidget body = new QWidget();
        body.setObjectName("NodeBody");
        QVBoxLayout bodyLayout = new QVBoxLayout(body);
        bodyLayout.setContentsMargins(10, 6, 10, 10);
        bodyLayout.setSpacing(4);

        QLabel result = new QLabel("a + b");
        result.setStyleSheet("color: #aaa; font-size: 12px;");
        bodyLayout.addWidget(result);
        bodyLayout.addStretch();

        layout.addWidget(header);
        layout.addWidget(body);

        NodeStyleUtil.applyStyle(this, "math");
        NodeStyleUtil.addStandardAnchors(this, true, true);
    }
}