package com.floweditor.ui.node.nodes;

import com.floweditor.core.api.ExecutableNode;
import com.floweditor.core.api.PropertyInspectable;
import com.floweditor.core.model.NodeDTO;
import com.floweditor.ui.node.BaseNode;
import com.floweditor.ui.theme.NodeStyleUtil;
import com.floweditor.ui.utils.JsonUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.qt.core.Qt;
import io.qt.widgets.*;

public class JsonParserNode extends BaseNode implements PropertyInspectable, ExecutableNode {
    private QLineEdit fieldKey;
    private QLabel info;
    private QLabel preview;
    private String key = "data";

    public JsonParserNode() {
        super("JsonParser");
        setObjectName("BaseNode");
        setMinimumSize(180, 100);

        QVBoxLayout layout = getRootLayout();

        // Header
        QFrame header = new QFrame();
        header.setObjectName("NodeHeader");
        QVBoxLayout headerLayout = new QVBoxLayout(header);
        headerLayout.setContentsMargins(10, 4, 10, 4);
        QLabel title = new QLabel("JSON Parser");
        title.setObjectName("NodeTitle");
        headerLayout.addWidget(title);

        // Body
        QWidget body = new QWidget();
        body.setObjectName("NodeBody");
        QVBoxLayout bodyLayout = new QVBoxLayout(body);
        bodyLayout.setContentsMargins(10, 6, 10, 10);
        bodyLayout.setSpacing(4);

        info = new QLabel("Extract: " + key);
        info.setStyleSheet("color: #aaa; font-size: 12px;");
        bodyLayout.addWidget(info);
        bodyLayout.addStretch();

        layout.addWidget(header);
        layout.addWidget(body);

        NodeStyleUtil.applyStyle(this, "math");
        NodeStyleUtil.addStandardAnchors(this, true, true);
    }

    @Override
    public QWidget createInspector() {
        QWidget panel = new QWidget();
        QVBoxLayout layout = new QVBoxLayout(panel);

        QLabel label = new QLabel("Key to extract:");
        fieldKey = new QLineEdit(key);
        layout.addWidget(label);
        layout.addWidget(fieldKey);

        preview = new QLabel("""
{
  \"data\": \"Hello World\",
  \"user\": { \"name\": \"Alice\" },
  \"items\": [1, 2, 3]
}
""");
        preview.setTextInteractionFlags(Qt.TextInteractionFlag.TextSelectableByMouse);
        preview.setStyleSheet("font-family: monospace; font-size: 12px; color: #999;");
        layout.addWidget(new QLabel("Sample JSON Preview:"));
        layout.addWidget(preview);

        QPushButton simulate = new QPushButton("Simulate Parse");
        simulate.clicked.connect(() -> {
            String text = fieldKey.text().trim();
            if (text.isEmpty()) {
                QMessageBox.warning(this, "Missing Key", "Please enter a key to extract.");
                return;
            }

            try {
                JsonObject json = JsonParser.parseString("{" +
                        "\"data\": \"Hello World\", " +
                        "\"user\": { \"name\": \"Alice\" }, " +
                        "\"items\": [1, 2, 3] }").getAsJsonObject();
                JsonElement result = JsonUtils.extractValue(json, text);
                if (result != null && !result.isJsonNull()) {
                    String output = result.isJsonArray() ? "Array: " + result.getAsJsonArray() : result.toString();
                    QMessageBox.information(this, "Parsed Output", "Value: " + output);
                } else {
                    QMessageBox.information(this, "Parsed Output", "Key not found: " + text);
                }
            } catch (Exception e) {
                QMessageBox.critical(this, "Error", e.getMessage());
            }
        });

        fieldKey.textChanged.connect(text -> {
            key = text;
            info.setText("Extract: " + key);
        });

        layout.addStretch();
        layout.addWidget(simulate);

        return panel;
    }

//    protected JsonElement extractValue(JsonObject json, String dottedKey) {
//        String[] parts = dottedKey.split("\\.");
//        JsonElement current = json;
//        for (String part : parts) {
//            if (current.isJsonObject()) {
//                JsonObject obj = current.getAsJsonObject();
//                if (!obj.has(part)) return null;
//                current = obj.get(part);
//            } else if (current.isJsonArray()) {
//                try {
//                    int index = Integer.parseInt(part);
//                    JsonArray array = current.getAsJsonArray();
//                    if (index >= 0 && index < array.size()) {
//                        current = array.get(index);
//                    } else {
//                        return null;
//                    }
//                } catch (NumberFormatException e) {
//                    return null;
//                }
//            } else {
//                return null;
//            }
//        }
//        return current;
//    }

    public String getKey() {
        return key;
    }

    @Override
    public NodeDTO toDTO() {
        bodyState.put("key", key);
        return super.toDTO();
    }

    @Override
    public void fromDTO(NodeDTO dto) {
        super.fromDTO(dto);
        if (bodyState.containsKey("key")) {
            key = bodyState.get("key").toString();
        }
        if (fieldKey != null) fieldKey.setText(key);
        if (info != null) info.setText("Extract: " + key);
    }

    @Override
    public Object execute(Object input) {
        if (input instanceof String jsonStr) {
            try {
                JsonObject json = JsonParser.parseString(jsonStr).getAsJsonObject();
                JsonElement value = JsonUtils.extractValue(json, key);
                return value != null ? value.toString() : null;
            } catch (Exception e) {
                return "Invalid JSON: " + e.getMessage();
            }
        }
        return "Unsupported input";
    }
}
