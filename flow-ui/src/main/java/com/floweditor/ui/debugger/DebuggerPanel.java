package com.floweditor.ui.debugger;

import com.floweditor.ui.canvas.FlowCanvas;
import io.qt.core.QPointF;
import io.qt.core.Qt;
import io.qt.gui.QTextCursor;
import io.qt.widgets.*;

public class DebuggerPanel extends QWidget {
    private final FlowCanvas canvasView;
    private final QLabel coordLabel;
    private final QVBoxLayout layout;
    private QTextEdit logArea;

    public DebuggerPanel(FlowCanvas canvasView) {
        this.canvasView = canvasView;
        this.layout = new QVBoxLayout(this);
        this.coordLabel = new QLabel("Mouse: (0, 0)");
        coordLabel.setAlignment(Qt.AlignmentFlag.AlignRight);
        logArea = new QTextEdit();
        logArea.setReadOnly(true);
        logArea.cursorPositionChanged.connect(this::onLogClick);
        layout.addWidget(coordLabel);
        layout.addWidget(logArea);
        setLayout(layout);
        setMinimumHeight(120);
    }

    private void onLogClick() {
        String[] lines = logArea.toPlainText().split("\\n");
        int index = logArea.textCursor().blockNumber();
        if (index < lines.length) {
            String line = lines[index];
            if (line.contains("Node")) {
                String id = line.replaceAll(".*Node(\\\\d+).*", "$1");
                String targetId = "Node" + id;
                for (QGraphicsItem item : canvasView.getScene().items()) {
                    if (targetId.equals(item.data(0))) {
                        item.setSelected(true);
                        canvasView.centerOn(item);
                        canvasView.logDebug("Selected " + targetId + " from debugger log.");
                        break;
                    }
                }
            }
        }
    }

    public void log(String message) {
        logArea.append("[Debug] " + message);
        logArea.moveCursor(QTextCursor.MoveOperation.End);
        logArea.setTextCursor(logArea.textCursor());
    }

    public void updateMouseCoords(QPointF pos) {
        StringBuilder sb = new StringBuilder();
        sb.append("Mouse: (").append(pos.x()).append(", ").append(pos.y()).append(")");
        QGraphicsItem item = canvasView.itemAt(canvasView.mapFromScene(pos));
        if (item != null) {
            sb.append(" | Hovering: ").append(item.getClass().getSimpleName());
            if (item.data(0) != null) {
                sb.append(" (ID: ").append(item.data(0).toString()).append(")");
            }
            sb.append(" Pos: (").append(item.pos().x()).append(", ").append(item.pos().y()).append(")");
            sb.append(item.isSelected() ? " [SELECTED]" : "");
        }
        coordLabel.setText(sb.toString());
    }
}