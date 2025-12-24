package com.floweditor.ui;

import com.floweditor.ui.plugins.NodePlugin;
import com.floweditor.ui.node.NodeRegistry;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ServiceLoader;

public class PluginLoader {
    public static void loadPlugins(File pluginDir) throws Exception {
        File[] jars = pluginDir.listFiles((d, name) -> name.endsWith(".jar"));
        if (jars == null) return;

        for (File jar : jars) {
            URLClassLoader loader = new URLClassLoader(new URL[]{ jar.toURI().toURL() });
            ServiceLoader<NodePlugin> plugins = ServiceLoader.load(NodePlugin.class, loader);
            for (NodePlugin plugin : plugins) {
                NodeRegistry.register(plugin.getType(), plugin.getFactory());
            }
        }
    }
}
