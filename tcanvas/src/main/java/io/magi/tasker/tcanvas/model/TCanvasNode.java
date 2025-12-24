package io.magi.tasker.tcanvas.model;

import io.magi.tasker.tcanvas.api.Themeable;
import io.magi.tasker.tcanvas.core.TCanvasScene;
import io.qt.core.*;
import io.qt.gui.*;
import io.qt.widgets.*;

public class TCanvasNode implements Themeable, QGraphicsItem {

    private QRectF rect = new QRectF(0, 0, 120, 60);
    private String label = "Node";

    public TCanvasNode(String label) {
        this.label = label;
        setFlags(GraphicsItemFlag.ItemIsMovable, GraphicsItemFlag.ItemIsSelectable);
    }

    @Override
    public QRectF boundingRect() {
        return rect.adjusted(-1, -1, 1, 1);
    }

    @Override
    public void paint(QPainter painter, QStyleOptionGraphicsItem option, QWidget widget) {
        painter.setRenderHint(QPainter.RenderHint.Antialiasing);

        painter.setBrush(isSelected() ? QColor.fromRgb(255, 255, 204) : QColor.fromRgb(245, 245, 245));
        painter.setPen(new QPen(QColor.fromRgb(120, 120, 120)));

        painter.drawRoundedRect(rect, 8, 8);

        painter.setPen(QColor.fromRgb(0, 0, 0));
        painter.drawText(rect.adjusted(6, 6, -6, -6), label, Qt.AlignmentFlag.AlignLeft.asFlags());
    }

    public void mouseReleaseEvent(QGraphicsSceneMouseEvent event) {
        if (scene() instanceof TCanvasScene scene && scene.getConfig().snapToGrid) {
            setPos(scene.snap(pos()));
        }
    }

    public void addPort(TCanvasPort port, boolean left) {
        port.setParentItem(this);
        double y = 10 + (childItems().size() * 20);
        double x = left ? -port.boundingRect().width() : rect.width();
        port.setPos(new QPointF(x, y));
    }

    @Override
    public void applyTheme() {
        update();
    }
}
