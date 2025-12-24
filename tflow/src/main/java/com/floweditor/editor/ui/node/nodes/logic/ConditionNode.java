package com.floweditor.editor.ui.node.nodes.logic;

import com.floweditor.editor.theme.NodeStyleUtil;
import com.floweditor.editor.ui.node.BaseNode;
import com.floweditor.editor.api.BranchingNode;
import io.qt.widgets.*;

import java.util.HashMap;
import java.util.Map;

public class ConditionNode extends BaseNode implements BranchingNode {
    public ConditionNode() {
        super("Condition");
        setObjectName("BaseNode");
        setMinimumSize(180, 100);

        QVBoxLayout layout = getRootLayout();

        // Header
        QFrame header = new QFrame();
        header.setObjectName("NodeHeader");
        QVBoxLayout headerLayout = new QVBoxLayout(header);
        headerLayout.setContentsMargins(10, 4, 10, 4);
        QLabel title = new QLabel("Condition");
        title.setObjectName("NodeTitle");
        headerLayout.addWidget(title);

        // Body
        QWidget body = new QWidget();
        body.setObjectName("NodeBody");
        QVBoxLayout bodyLayout = new QVBoxLayout(body);
        bodyLayout.setContentsMargins(10, 6, 10, 10);
        bodyLayout.setSpacing(4);

        QLabel info = new QLabel("if (x > 10)");
        info.setStyleSheet("color: #aaa; font-size: 12px;");
        bodyLayout.addWidget(info);
        bodyLayout.addStretch();

        layout.addWidget(header);
        layout.addWidget(body);

        NodeStyleUtil.applyStyle(this, "logic");
        NodeStyleUtil.addStandardAnchors(this, true, true);
    }

    @Override
    public Map<String, Object> executeWithBranches(Object input) {
        Map<String, Object> result = new HashMap<>();
        if (input instanceof Number num && num.intValue() > 10) {
            result.put("true", "Above 10");
        } else {
            result.put("false", "10 or below");
        }
        result.put("next", result.get("true") != null ? result.get("true") : result.get("false"));
        return result;
    }

    @Override
    public Object execute(Object input) {
        return executeWithBranches(input).get("next");
    }
}
