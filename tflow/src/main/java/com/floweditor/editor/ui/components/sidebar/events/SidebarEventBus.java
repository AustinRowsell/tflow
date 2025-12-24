
package com.floweditor.editor.ui.components.sidebar.events;

import java.util.*;

public class SidebarEventBus {
    private static Map<String, List<Runnable>> listeners = new HashMap<>();

    public static void register(String event, Runnable listener) {
        listeners.computeIfAbsent(event, k -> new ArrayList<>()).add(listener);
    }

    public static void emit(String event) {
        if (listeners.containsKey(event)) {
            for (Runnable r : listeners.get(event)) {
                r.run();
            }
        }
    }
}
