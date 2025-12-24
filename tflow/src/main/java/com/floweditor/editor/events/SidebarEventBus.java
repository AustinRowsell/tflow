package com.floweditor.editor.events;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class SidebarEventBus {
    public enum Event {
        VaultRefreshRequested,
        WorkflowListReload,
        SettingsOpened
    }

    private static final SidebarEventBus INSTANCE = new SidebarEventBus();
    private final List<Consumer<SidebarEvent>> listeners = new ArrayList<>();

    public void subscribe(Consumer<SidebarEvent> listener) {
        listeners.add(listener);
    }

    public void emit(SidebarEvent event) {
        for (Consumer<SidebarEvent> listener : listeners) {
            listener.accept(event);
        }
    }

    public static SidebarEventBus getInstance() {
        return INSTANCE;
    }
}
