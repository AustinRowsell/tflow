package io.magi.tasker.tcanvas.api;

public class CanvasConfig {
    public boolean showGrid = true;
    public boolean snapToGrid = true;
    public int gridSize = 20;
    public double zoomFactor = 1.0;

    public static CanvasConfig defaultConfig() {
        return new CanvasConfig();
    }
}
