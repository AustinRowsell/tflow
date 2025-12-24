package com.floweditor.editor.events;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class DashboardEventBus {
    private static final DashboardEventBus INSTANCE = new DashboardEventBus();
    private final List<Consumer<DashboardEvent>> listeners = new ArrayList<>();

    public static DashboardEventBus getInstance() {
        return INSTANCE;
    }

    public void subscribe(Consumer<DashboardEvent> listener) {
        listeners.add(listener);
    }

    public void emit(DashboardEvent event) {
        for (Consumer<DashboardEvent> listener : listeners) {
            listener.accept(event);
        }
    }

}
