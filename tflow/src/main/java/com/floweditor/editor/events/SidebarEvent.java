package com.floweditor.editor.events;

public class SidebarEvent {
    public enum Type {
        VaultRefreshRequested,
        WorkflowListReload,
        SettingsOpened
    }

    public final Type type;
    public final String sectionName;
    public final Object payload;

    public SidebarEvent(Type type, String sectionName, Object payload) {
        this.type = type;
        this.sectionName = sectionName;
        this.payload = payload;
    }

    public static SidebarEvent of(Type type) {
        return new SidebarEvent(type, null, null);
    }

    public static SidebarEvent with(String section, Type type, Object payload) {
        return new SidebarEvent(type, section, payload);
    }
}
