package com.floweditor.ui.components.sidebar;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.HashMap;
import java.util.Map;
import java.util.ServiceLoader;

public class SidebarPluginManager {
    public interface SidebarPlugin {
        String getSectionName();
        SidebarItem createItem();
    }

    private static final Map<String, SidebarSection> dynamicSections = new HashMap<>();

    public static void loadPluginsFromDir(String pluginDir, Sidebar sidebar) {
        File dir = new File(pluginDir);
        if (!dir.exists()) return;

        File[] jars = dir.listFiles((d, name) -> name.endsWith(".jar"));
        if (jars == null) return;

        for (File jar : jars) {
            try {
                URLClassLoader loader = new URLClassLoader(new URL[]{jar.toURI().toURL()});
                ServiceLoader<SidebarPlugin> serviceLoader = ServiceLoader.load(SidebarPlugin.class, loader);
                for (SidebarPlugin plugin : serviceLoader) {
                    String sectionName = plugin.getSectionName();
                    SidebarSection section = dynamicSections.computeIfAbsent(sectionName, name -> {
                        SidebarSection newSection = new SidebarSection(name);
                        sidebar.addSection(newSection);
                        return newSection;
                    });

                    SidebarItem item = plugin.createItem();
                    section.addItem(item);
                    System.out.println("Loaded plugin item: " + item.text());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
