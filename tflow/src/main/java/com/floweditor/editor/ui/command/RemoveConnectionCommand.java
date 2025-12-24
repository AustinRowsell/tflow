package com.floweditor.editor.ui.command;

import com.floweditor.editor.ui.canvas.FlowScene;
import com.floweditor.editor.ui.connection.ConnectionLine;

public class RemoveConnectionCommand implements Command {
    private final FlowScene scene;
    private final ConnectionLine connection;

    public RemoveConnectionCommand(FlowScene scene, ConnectionLine connection) {
        this.scene = scene;
        this.connection = connection;
    }

    public void execute() {
        scene.removeConnection(connection);
    }

    public void undo() {
        scene.addConnection(connection);
    }
}
