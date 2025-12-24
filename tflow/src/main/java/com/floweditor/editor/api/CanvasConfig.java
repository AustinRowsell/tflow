package com.floweditor.editor.api;

public class CanvasConfig {
    public boolean showGrid = true;
    public boolean snapToGrid = true;
    public int fineGridSize = 20;
    public int boldGridSize = 50;
    public int gridSquare = 100;
    public double zoomFactor = 1.0;

    public static CanvasConfig defaultConfig() {
        return new CanvasConfig();
    }
}
