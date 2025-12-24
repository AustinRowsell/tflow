package io.magi.tasker.tcanvas.nodes;

import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.util.*;

public class MergeNode extends BaseNode {
    public MergeNode() {
        super("Merge Node");
    }

    @Override
    public void execute() {
        outputs = new HashMap<>();
        outputs.putAll(inputs); // Naive merge: all input maps collapsed
    }
}
