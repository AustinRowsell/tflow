package io.magi.tasker.tcanvas.nodes;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.util.Map;

public class RemoteNode extends BaseNode {
    public RemoteNode() {
        super("Remote Node");
    }

    @Override
    public void execute() {
        try {
            // Mock HTTP call or real gRPC client here
            String url = inputs.get("url").toString();
            outputs = Map.of("status", "sent to " + url);
        } catch (Exception e) {
            outputs = Map.of("error", e.getMessage());
        }
    }
}
