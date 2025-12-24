package io.magi.tasker.tcanvas.nodes;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.util.Map;

public class LoggerNode extends BaseNode {
    public LoggerNode() {
        super("Logger Node");
    }

    @Override
    public void execute() {
        System.out.println("[LoggerNode] Inputs: " + inputs);
        outputs = Map.of("logged", true);
    }
}
