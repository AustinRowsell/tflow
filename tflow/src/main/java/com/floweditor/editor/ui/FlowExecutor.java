package com.floweditor.editor.ui;

import com.floweditor.editor.ui.canvas.FlowScene;
import com.floweditor.editor.ui.node.BaseNode;

public class FlowExecutor {
    public static void run(FlowScene scene) {
        for (BaseNode node : scene.getNodes()) {
            node.setExecutionState("processing");

            try {
                // Simulate delay
                Thread.sleep(300);
                node.setExecutionState("success");
            } catch (Exception e) {
                node.setExecutionState("error");
            }
        }
    }
}
