package com.floweditor.editor.ui.command;

import com.floweditor.editor.ui.canvas.FlowScene;
import com.floweditor.editor.ui.node.BaseNode;
import io.qt.core.QPointF;

public class RemoveNodeCommand implements Command {
    private final FlowScene scene;
    private final BaseNode node;

    public RemoveNodeCommand(FlowScene scene, BaseNode node) {
        this.scene = scene;
        this.node = node;
    }

    @Override
    public void execute() {
        scene.removeNodeWidget(node);
    }

    @Override
    public void undo() {
        scene.addNodeWidget(node, new QPointF(node.getNodePosition()));
    }
}
