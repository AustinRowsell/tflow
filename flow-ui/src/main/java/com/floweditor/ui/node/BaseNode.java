package com.floweditor.ui.node;

import com.floweditor.core.model.NodeDTO;
import io.qt.core.*;
import io.qt.gui.QColor;
import io.qt.gui.QContextMenuEvent;
import io.qt.widgets.QGraphicsProxyWidget;
import io.qt.widgets.QMenu;
import io.qt.widgets.QVBoxLayout;
import io.qt.widgets.QWidget;

import java.util.*;
import java.util.function.Consumer;

public class BaseNode extends QWidget {
    private String name;
    private QVBoxLayout rootLayout;
    private QPoint position;
    protected Map<String, Object> bodyState = new HashMap<>();
    private final String id = UUID.randomUUID().toString();
    private QGraphicsProxyWidget proxy;
    private final List<ConnectionAnchor> inputAnchors = new ArrayList<>();
    private final List<ConnectionAnchor> outputAnchors = new ArrayList<>();

    public BaseNode(String name) {
        this.name = name;
        initUI();
    }

    private void initUI() {
        setObjectName("BaseNode");
        setMinimumSize(150, 100);
        setAttribute(Qt.WidgetAttribute.WA_Hover);

        rootLayout = new QVBoxLayout(this);
        rootLayout.setContentsMargins(0, 0, 0, 0);
        rootLayout.setSpacing(0);
    }

    public String getId() {
        return id;
    }

    public void setNodePosition(QPoint pos) {
        this.position = pos;
        move(pos);
    }

    public QPoint getNodePosition() {
        return position;
    }

    public Map<String, Object> getBodyState() {
        return bodyState;
    }

    public void setBodyState(Map<String, Object> state) {
        this.bodyState = state;
    }

    public void setTitle(String newTitle) {
        this.name = newTitle;
    }

    public NodeDTO toDTO() {
        NodeDTO dto = new NodeDTO();
        dto.type = this.getClass().getSimpleName();
        dto.title = getTitle();
        dto.x = position.x();
        dto.y = position.y();
        dto.body = new HashMap<>(bodyState);
        return dto;
    }

    public String getTitle() {
        return this.name;
    }

    public QColor getNodeColor() {
        return QColor.fromRgb(0, 120, 215); // default blue
    }

    public void fromDTO(NodeDTO dto) {
        setTitle(dto.title);
        setNodePosition(new QPoint(dto.x, dto.y));
        setBodyState(dto.body);
    }

    @Override
    public boolean event(QEvent event) {
        if (event.type() == QEvent.Type.HoverEnter) {
            setStyleSheet(getStyleSheet() + "QWidget#BaseNode { border: 1px solid #0078D7; }");
        } else if (event.type() == QEvent.Type.HoverLeave) {
            setStyleSheet(getStyleSheet().replace("QWidget#BaseNode { border: 1px solid #0078D7; }", ""));
        }
        return super.event(event);
    }

    @Override
    protected void contextMenuEvent(QContextMenuEvent event) {
        QMenu menu = new QMenu(this);
//        menu.addAction("Delete", () -> this.deleteLater());
        menu.addAction("Duplicate", () -> {
            // Emit custom signal or delegate to canvas to duplicate
        });
        menu.exec(event.globalPos());
    }

    public void setOnConnectionRequest(Consumer<BaseNode> handler) {
        // Save handler for click-drag anchor to another node
    }

    public QVBoxLayout getRootLayout() {
        return rootLayout;
    }

    public void setProxy(QGraphicsProxyWidget proxy) {
        this.proxy = proxy;
    }

    public QGraphicsProxyWidget getProxy() {
        return proxy;
    }

    public QPointF getInputAnchorPoint() {
        if (proxy == null) return new QPointF();
        QRectF bounds = proxy.boundingRect();
        QPointF topLeft = proxy.pos();
        return new QPointF(topLeft.x(), topLeft.y() + bounds.height() / 2.0);
    }

    public QPointF getOutputAnchorPoint() {
        if (proxy == null) return new QPointF();
        QRectF bounds = proxy.boundingRect();
        QPointF topLeft = proxy.pos();
        return new QPointF(topLeft.x() + bounds.width(), topLeft.y() + bounds.height() / 2.0);
    }

    public void addInputAnchor(String id) {
        inputAnchors.add(new ConnectionAnchor(id, ConnectionAnchor.Type.INPUT, this));
    }

    public void addOutputAnchor(String id) {
        outputAnchors.add(new ConnectionAnchor(id, ConnectionAnchor.Type.OUTPUT, this));
    }

    public List<ConnectionAnchor> getInputAnchors() { return inputAnchors; }

    public List<ConnectionAnchor> getOutputAnchors() { return outputAnchors; }

    public void setExecutionState(String state) {
        switch (state) {
            case "success" -> setStyleSheet(getStyleSheet() +
                    "QWidget#BaseNode { border: 2px solid #4CAF50; }");
            case "error" -> setStyleSheet(getStyleSheet() +
                    "QWidget#BaseNode { border: 2px solid #F44336; }");
            default -> setStyleSheet(getStyleSheet() +
                    "QWidget#BaseNode { border: 1px solid #cccccc; }");
        }
    }
}
