package io.magi.tasker.tcanvas;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.util.*;

public class WorkflowEngine {
    private final List<BaseNode> workflow = new ArrayList<>();

    private Map<String, Object> globalVars = new HashMap<>();

    public void setGlobal(String key, Object value) {
        globalVars.put(key, value);
    }

    public Object getGlobal(String key) {
        return globalVars.get(key);
    }

    public void addNode(BaseNode node) {
        workflow.add(node);
    }

    public void execute() {
        for (BaseNode node : workflow) {
            try {
                node.execute();
            } catch (Exception e) {
                System.err.println("Node failed: " + node.getName());
                e.printStackTrace();
            }
        }
    }
}
