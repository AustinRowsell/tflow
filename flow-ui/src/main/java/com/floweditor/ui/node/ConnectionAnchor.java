package com.floweditor.ui.node;

import io.qt.core.Qt;
import io.qt.gui.QCursor;
import io.qt.widgets.QLabel;

public class ConnectionAnchor extends QLabel {
    public enum Type { INPUT, OUTPUT }

    private final String id;
    private final Type type;
    private final BaseNode node;

    public ConnectionAnchor(String id, Type type, BaseNode node) {
        this.id = id;
        this.type = type;
        this.node = node;
        setFixedSize(12, 12);
        setStyleSheet("""
            QLabel {
                background-color: %s;
                border-radius: 6px;
                border: 1px solid #333;
            }
        """.formatted(type == Type.INPUT ? "#FF6347" : "#4CAF50"));
        setCursor(new QCursor(Qt.CursorShape.CrossCursor));
    }

    public BaseNode getNode() { return node; }
    public Type getType() { return type; }
    public String getId() { return id; }
}
