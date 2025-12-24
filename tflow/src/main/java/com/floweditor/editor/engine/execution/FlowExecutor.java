package com.floweditor.editor.engine.execution;

import com.floweditor.editor.api.AsyncNode;
import com.floweditor.editor.api.BranchingNode;
import com.floweditor.editor.api.ExecutableNode;

import java.util.*;

public class FlowExecutor {
    public static void run(List<ExecutableNode> nodes, Object initialInput) {
        Object input = initialInput;
        for (ExecutableNode node : nodes) {
            try {
                if (node instanceof AsyncNode asyncNode) {
                    input = asyncNode.executeAsync(input).get();
                    System.out.println("⚡ Async Executed " + node.getClass().getSimpleName() + ": " + input);
                } else if (node instanceof BranchingNode branchingNode) {
                    Map<String, Object> branches = branchingNode.executeWithBranches(input);
                    for (Map.Entry<String, Object> entry : branches.entrySet()) {
                        System.out.println("🔀 Branch " + entry.getKey() + ": " + entry.getValue());
                    }
                    input = branches.getOrDefault("next", null);
                } else {
                    input = node.execute(input);
                    System.out.println("✅ Executed " + node.getClass().getSimpleName() + ": " + input);
                }
                ExecutionLog.getInstance().logExecution("✅ Flow executed: ", false);
            } catch (Exception ex) {
                System.err.println("❌ Error in " + node.getClass().getSimpleName() + ": " + ex.getMessage());
                ExecutionLog.getInstance().logExecution("❌ Flow failed: ", true);
                break;
            }
        }
        System.out.println("🎯 Final Output: " + input);
    }
}
