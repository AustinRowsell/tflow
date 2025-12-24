package io.magi.tasker.tcanvas.api;

public interface Zoomable {
    void setZoom(double factor);
    double getZoom();
    void zoomIn();
    void zoomOut();
}
