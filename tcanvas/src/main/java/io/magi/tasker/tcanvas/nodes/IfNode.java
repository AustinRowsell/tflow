package io.magi.tasker.tcanvas.nodes;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.util.Map;

public class IfNode extends BaseNode {
    public IfNode() {
        super("If Node");
    }

    @Override
    public void execute() {
        Object condition = inputs.get("condition");

        boolean result = false;
        if (condition instanceof Boolean) {
            result = (Boolean) condition;
        } else if (condition instanceof String) {
            result = Boolean.parseBoolean((String) condition);
        }

        outputs = Map.of("then", result, "else", !result);
    }
}
