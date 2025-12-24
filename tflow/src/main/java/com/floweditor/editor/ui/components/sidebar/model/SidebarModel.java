
package com.floweditor.editor.ui.components.sidebar.model;

public class SidebarModel {
    private String id;
    private String label;
    private String iconPath;
    private int badge;

    public SidebarModel(String id, String label, String iconPath, int badge) {
        this.id = id;
        this.label = label;
        this.iconPath = iconPath;
        this.badge = badge;
    }

    public String getId() { return id; }
    public String getLabel() { return label; }
    public String getIconPath() { return iconPath; }
    public int getBadge() { return badge; }
}
