package io.magi.tasker.tcanvas.nodes;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.util.*;

public class LoopNode extends BaseNode {
    public LoopNode() {
        super("Loop Node");
    }

    @Override
    public void execute() {
        Object list = inputs.get("list");
        outputs = new HashMap<>();

        if (list instanceof List<?>) {
            List<Object> inputList = (List<Object>) list;
            List<Object> results = new ArrayList<>();

            for (Object item : inputList) {
                Map<String, Object> loopInput = new HashMap<>();
                loopInput.put("item", item);

                // In a real engine, we'd run children nodes here.
                results.add(item); // Simulated
            }

            outputs.put("results", results);
        } else {
            outputs.put("error", "Input 'list' must be a List");
        }
    }
}
