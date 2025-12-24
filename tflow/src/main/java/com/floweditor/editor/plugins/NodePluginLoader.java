package com.floweditor.editor.plugins;

import com.floweditor.editor.ui.node.BaseNode;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;

public class NodePluginLoader {

    public static BaseNode loadNode(String jarPath, String className) throws Exception {
        File jar = new File(jarPath);
        URL[] urls = { jar.toURI().toURL() };
        try (URLClassLoader loader = new URLClassLoader(urls, NodePluginLoader.class.getClassLoader())) {
            Class<?> clazz = Class.forName(className, true, loader);
            return (BaseNode) clazz.getDeclaredConstructor().newInstance();
        }
    }
}
