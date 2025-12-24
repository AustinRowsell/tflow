package io.magi.tasker.tcanvas.nodes;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.util.Map;

public class ErrorHandlerNode extends BaseNode {
    public ErrorHandlerNode() {
        super("Error Handler Node");
    }

    @Override
    public void execute() {
        if (inputs.containsKey("error")) {
            System.err.println("[ERROR] " + inputs.get("error"));
        }
        outputs = Map.of("handled", true);
    }
}
