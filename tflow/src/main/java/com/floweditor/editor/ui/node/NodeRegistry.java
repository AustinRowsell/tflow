package com.floweditor.editor.ui.node;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

public class NodeRegistry {
    private static final Map<String, Supplier<BaseNode>> registry = new HashMap<>();

    public static void register(String type, Supplier<BaseNode> factory) {
        registry.put(type, factory);
    }

    public static BaseNode create(String type) {
        return registry.containsKey(type) ? registry.get(type).get() : new BaseNode("Unknown");
    }

    public static Set<String> getAllTypes() {
        return registry.keySet();
    }
}
