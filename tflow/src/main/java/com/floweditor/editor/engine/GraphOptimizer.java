package com.floweditor.editor.engine;

import com.floweditor.editor.ui.node.BaseNode;

import java.util.*;

public class GraphOptimizer {

    public static List<BaseNode> sortDAG(List<BaseNode> nodes, Map<BaseNode, List<BaseNode>> edges) {
        Map<BaseNode, Integer> indegree = new HashMap<>();
        for (BaseNode node : nodes) {
            indegree.put(node, 0);
        }
        for (var deps : edges.values()) {
            for (BaseNode dep : deps) {
                indegree.put(dep, indegree.get(dep) + 1);
            }
        }

        Queue<BaseNode> queue = new LinkedList<>();
        for (BaseNode node : indegree.keySet()) {
            if (indegree.get(node) == 0) queue.add(node);
        }

        List<BaseNode> sorted = new ArrayList<>();
        while (!queue.isEmpty()) {
            BaseNode node = queue.poll();
            sorted.add(node);
            for (BaseNode dep : edges.getOrDefault(node, List.of())) {
                indegree.put(dep, indegree.get(dep) - 1);
                if (indegree.get(dep) == 0) queue.add(dep);
            }
        }

        return sorted;
    }
}
