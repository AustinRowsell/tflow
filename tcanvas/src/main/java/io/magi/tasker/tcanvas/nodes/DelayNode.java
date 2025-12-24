package io.magi.tasker.tcanvas.nodes;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.util.Map;

public class DelayNode extends BaseNode {
    public DelayNode() {
        super("Delay Node");
    }

    @Override
    public void execute() {
        try {
            Object delay = inputs.getOrDefault("ms", 1000);
            long ms = (delay instanceof Number) ? ((Number) delay).longValue() : 1000L;
            Thread.sleep(ms);
            outputs = Map.of("done", true);
        } catch (InterruptedException e) {
            outputs = Map.of("error", e.getMessage());
        }
    }
}
