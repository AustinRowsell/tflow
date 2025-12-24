package com.floweditor.editor.api;

import com.floweditor.editor.ui.node.BaseNode;

import java.util.function.Supplier;

public interface NodePlugin {
    String getType();
    Supplier<BaseNode> getFactory();
}
