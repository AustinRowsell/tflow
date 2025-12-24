package com.floweditor.editor.ui;

import com.floweditor.editor.api.NodePlugin;
import com.floweditor.editor.ui.node.NodeRegistry;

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
