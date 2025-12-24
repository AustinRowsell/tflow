
package com.floweditor.ui.components.sidebar.events;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
