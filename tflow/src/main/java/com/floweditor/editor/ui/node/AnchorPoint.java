package com.floweditor.editor.ui.node;

import io.qt.core.Qt;
import io.qt.gui.QColor;
import io.qt.widgets.QGraphicsEllipseItem;
import io.qt.widgets.QGraphicsSceneHoverEvent;

public class AnchorPoint extends QGraphicsEllipseItem {
    private final ConnectionAnchor anchor;

    public AnchorPoint(ConnectionAnchor anchor) {
        super(0, 0, 12, 12);
        this.anchor = anchor;
        setBrush(new QColor(anchor.getType() == ConnectionAnchor.Type.INPUT ? "#ff6b6b" : "#28c76f"));
        setPen(Qt.PenStyle.NoPen);
        setZValue(1);
        setAcceptHoverEvents(true);
        setToolTip(anchor.getType().toString() + " anchor: " + anchor.getId());
    }

    @Override
    protected void hoverEnterEvent(QGraphicsSceneHoverEvent event) {
        setBrush(new QColor("#FFD700"));
        super.hoverEnterEvent(event);
    }

    @Override
    protected void hoverLeaveEvent(QGraphicsSceneHoverEvent event) {
        setBrush(new QColor(anchor.getType() == ConnectionAnchor.Type.INPUT ? "#ff6b6b" : "#28c76f"));
        super.hoverLeaveEvent(event);
    }

    public ConnectionAnchor getAnchor() { return anchor; }
}
