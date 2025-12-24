package com.floweditor.editor.api;

public interface Zoomable {
    void setZoom(double factor);
    double getZoom();
    void zoomIn();
    void zoomOut();
}
