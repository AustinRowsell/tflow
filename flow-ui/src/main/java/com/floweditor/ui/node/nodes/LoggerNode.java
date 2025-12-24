package com.floweditor.ui.node.nodes;

import com.floweditor.core.api.ExecutableNode;
import com.floweditor.ui.node.BaseNode;
import com.floweditor.ui.theme.NodeStyleUtil;
import io.qt.widgets.QFrame;
import io.qt.widgets.QLabel;
import io.qt.widgets.QVBoxLayout;
import io.qt.widgets.QWidget;

public class LoggerNode extends BaseNode implements ExecutableNode {
    public LoggerNode() {
        super("Logger");
        setObjectName("BaseNode");
        setMinimumSize(180, 100);

        QVBoxLayout layout = getRootLayout();

        // Header
        QFrame header = new QFrame();
        header.setObjectName("NodeHeader");
        QVBoxLayout headerLayout = new QVBoxLayout(header);
        headerLayout.setContentsMargins(10, 4, 10, 4);
        QLabel title = new QLabel("Logger");
        title.setObjectName("NodeTitle");
        headerLayout.addWidget(title);

        // Body
        QWidget body = new QWidget();
        body.setObjectName("NodeBody");
        QVBoxLayout bodyLayout = new QVBoxLayout(body);
        bodyLayout.setContentsMargins(10, 6, 10, 10);
        bodyLayout.setSpacing(4);

        QLabel info = new QLabel("Logs input values");
        info.setStyleSheet("color: #aaa; font-size: 12px;");
        bodyLayout.addWidget(info);
        bodyLayout.addStretch();

        layout.addWidget(header);
        layout.addWidget(body);

        NodeStyleUtil.applyStyle(this, "log");
        NodeStyleUtil.addStandardAnchors(this, true, false);
    }

    @Override
    public Object execute(Object input) {
        System.out.println("📝 Log: " + input);
        return input;
    }
}
