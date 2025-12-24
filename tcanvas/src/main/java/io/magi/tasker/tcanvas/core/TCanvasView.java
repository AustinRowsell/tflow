package io.magi.tasker.tcanvas.core;

import io.magi.tasker.tcanvas.api.CanvasConfig;
import io.magi.tasker.tcanvas.api.Zoomable;
import io.qt.widgets.*;
import io.qt.gui.*;

import static io.qt.widgets.QGraphicsView.ViewportAnchor.AnchorUnderMouse;

public class TCanvasView extends QGraphicsView implements Zoomable {

    private final TCanvasScene scene;
    private double zoom = 1.0;

    public TCanvasView(CanvasConfig config) {
        this.scene = new TCanvasScene(config);
        setScene(scene);
        setRenderHint(QPainter.RenderHint.Antialiasing, true);
        setTransformationAnchor(AnchorUnderMouse);
        setDragMode(DragMode.ScrollHandDrag);
        setViewportUpdateMode(ViewportUpdateMode.FullViewportUpdate);
    }

    @Override
    public void setZoom(double factor) {
        this.zoom = factor;
        resetTransform();
        scale(factor, factor);
    }

    @Override
    public double getZoom() {
        return zoom;
    }

    @Override
    public void zoomIn() {
        setZoom(zoom * 1.1);
    }

    @Override
    public void zoomOut() {
        setZoom(zoom / 1.1);
    }

    public TCanvasScene getCanvasScene() {
        return scene;
    }
}
