package com.floweditor.editor.ui.command;

import com.floweditor.editor.ui.canvas.FlowScene;
import com.floweditor.editor.ui.node.BaseNode;
import io.qt.core.QPointF;

public class AddNodeCommand implements Command {
    private final FlowScene scene;
    private final BaseNode node;
    private final QPointF position;

    public AddNodeCommand(FlowScene scene, BaseNode node, QPointF position) {
        this.scene = scene;
        this.node = node;
        this.position = position;
    }

    @Override
    public void execute() {
        System.out.println("Adding node: " + node.getTitle() + " at " + position);
        scene.addNodeWidget(node, position);
    }

    @Override
    public void undo() {
        scene.removeNodeWidget(node);
    }
}
