package io.magi.tasker.tcanvas.nodes;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.util.HashMap;

public class TriggerNode extends BaseNode {
    public TriggerNode() {
        super("Trigger Node");
    }

    @Override
    public void execute() {
        outputs = new HashMap<>();
        outputs.put("start", true);
        System.out.println("Trigger executed.");
    }
}
