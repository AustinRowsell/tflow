package com.floweditor.ui.plugins;

import com.floweditor.ui.node.BaseNode;

import java.util.function.Supplier;

public interface NodePlugin {
    String getType();
    Supplier<BaseNode> getFactory();
}
