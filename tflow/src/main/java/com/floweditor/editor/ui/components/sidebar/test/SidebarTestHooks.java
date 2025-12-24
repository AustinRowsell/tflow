package com.floweditor.editor.ui.components.sidebar.test;


import com.floweditor.editor.ui.components.sidebar.SidebarItem;

public class SidebarTestHooks {
    public static void simulateClick(SidebarItem item) {
        item.click();
    }
}
