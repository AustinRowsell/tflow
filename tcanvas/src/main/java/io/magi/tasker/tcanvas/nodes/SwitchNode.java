package io.magi.tasker.tcanvas.nodes;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.util.Map;

public class SwitchNode extends BaseNode {
    public SwitchNode() {
        super("Switch Node");
    }

    @Override
    public void execute() {
        String caseValue = String.valueOf(inputs.get("value"));
        outputs = Map.of(caseValue, true);
    }
}
