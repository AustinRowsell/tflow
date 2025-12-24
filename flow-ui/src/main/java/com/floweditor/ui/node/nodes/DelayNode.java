package com.floweditor.ui.node.nodes;

import com.floweditor.core.api.AsyncNode;
import com.floweditor.ui.node.BaseNode;
import com.floweditor.ui.theme.NodeStyleUtil;
import io.qt.widgets.QFrame;
import io.qt.widgets.QLabel;
import io.qt.widgets.QVBoxLayout;
import io.qt.widgets.QWidget;

import java.util.concurrent.CompletableFuture;

public class DelayNode extends BaseNode implements AsyncNode {
    public DelayNode() {
        super("Delay");
        setObjectName("BaseNode");
        setMinimumSize(180, 100);

        QVBoxLayout layout = getRootLayout();

        // Header
        QFrame header = new QFrame();
        header.setObjectName("NodeHeader");
        QVBoxLayout headerLayout = new QVBoxLayout(header);
        headerLayout.setContentsMargins(10, 4, 10, 4);
        QLabel title = new QLabel("Delay");
        title.setObjectName("NodeTitle");
        headerLayout.addWidget(title);

        // Body
        QWidget body = new QWidget();
        body.setObjectName("NodeBody");
        QVBoxLayout bodyLayout = new QVBoxLayout(body);
        bodyLayout.setContentsMargins(10, 6, 10, 10);
        bodyLayout.setSpacing(4);

        QLabel info = new QLabel("wait 1000 ms");
        info.setStyleSheet("color: #aaa; font-size: 12px;");
        bodyLayout.addWidget(info);
        bodyLayout.addStretch();

        layout.addWidget(header);
        layout.addWidget(body);

        NodeStyleUtil.applyStyle(this, "logic");
        NodeStyleUtil.addStandardAnchors(this, true, true);
    }

    @Override
    public CompletableFuture<Object> executeAsync(Object input) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500); // simulate delay
            } catch (InterruptedException ignored) {}
            return "Delayed: " + input;
        });
    }

    @Override
    public Object execute(Object input) {
        try {
            return executeAsync(input).get();
        } catch (Exception e) {
            return "Error";
        }
    }
}
