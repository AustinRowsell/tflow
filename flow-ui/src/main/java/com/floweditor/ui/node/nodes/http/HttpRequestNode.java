package com.floweditor.ui.node.nodes.http;

import com.floweditor.core.api.PropertyInspectable;
import com.floweditor.core.model.NodeDTO;
import com.floweditor.ui.node.BaseNode;
import com.floweditor.ui.vault.SecureVault;
import io.qt.gui.QColor;
import io.qt.widgets.*;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HttpRequestNode extends BaseNode implements PropertyInspectable {
    private QComboBox methodSelector;
    private QLineEdit urlField;
    private QLabel summaryLabel;
    private QTableWidget headersTable;
    private QTableWidget paramsTable;
    private String method = "GET";
    private String url = "";

    public HttpRequestNode() {
        super("HTTP Request");
        setupUI();
    }

    private void setupUI() {
        setObjectName("BaseNode");
        setMinimumSize(200, 120);

        QVBoxLayout rootLayout = getRootLayout();

        QFrame header = new QFrame();
        header.setObjectName("NodeHeader");
        QVBoxLayout headerLayout = new QVBoxLayout(header);
        headerLayout.setContentsMargins(10, 4, 10, 4);
        QLabel title = new QLabel("HTTP Request");
        title.setObjectName("NodeTitle");
        headerLayout.addWidget(title);

        QWidget body = new QWidget();
        body.setObjectName("NodeBody");
        QVBoxLayout bodyLayout = new QVBoxLayout(body);
        bodyLayout.setContentsMargins(10, 6, 10, 10);
        bodyLayout.setSpacing(4);

        summaryLabel = new QLabel(method + " → " + url);
        summaryLabel.setStyleSheet("color: #aaa; font-size: 12px;");
        bodyLayout.addWidget(summaryLabel);
        bodyLayout.addStretch();

        rootLayout.addWidget(header);
        rootLayout.addWidget(body);

        addInputAnchor("input");
        addOutputAnchor("output");
        restoreState();
    }

    @Override
    public QWidget createInspector() {
        QWidget panel = new QWidget();
        QVBoxLayout layout = new QVBoxLayout(panel);

        QHBoxLayout methodUrlLayout = new QHBoxLayout();
        methodSelector = new QComboBox();
        methodSelector.addItems(List.of("GET", "POST", "PUT", "DELETE", "PATCH"));
        urlField = new QLineEdit();
        urlField.setPlaceholderText("https://api.example.com");
        urlField.editingFinished.connect(() -> {
            String text = urlField.text();
            if (!text.matches("^https?://.*")) {
                QMessageBox.warning(this, "Invalid URL", "Please enter a valid HTTP/HTTPS URL.");
            }
        });
        urlField.setToolTip("Enter a valid URL (e.g. https://api.example.com)");
        methodSelector.setToolTip("Choose the HTTP method (GET, POST, etc.)");

        methodUrlLayout.addWidget(methodSelector);
        methodUrlLayout.addWidget(urlField);
        layout.addLayout(methodUrlLayout);

        QLabel headersLabel = new QLabel("Headers:");
        headersTable = createKeyValueTable();
        layout.addWidget(headersLabel);
        layout.addWidget(headersTable);

        QLabel paramsLabel = new QLabel("Query Parameters:");
        paramsTable = createKeyValueTable();
        layout.addWidget(paramsLabel);
        layout.addWidget(paramsTable);

        QPushButton testButton = new QPushButton("Test Request");
        testButton.clicked.connect(() -> {
            try {
                String method = methodSelector.currentText();
                String url = resolveVault(urlField.text());
                Map<String, String> headers = getTableData(headersTable);
                Map<String, String> params = getTableData(paramsTable);

                String fullUrl = appendParams(url, params);
                HttpRequest.Builder builder = HttpRequest.newBuilder().uri(URI.create(fullUrl));

                headers.forEach((k, v) -> builder.header(k, resolveVault(v)));

                if (method.equals("POST") || method.equals("PUT") || method.equals("PATCH")) {
                    builder.method(method, HttpRequest.BodyPublishers.noBody());
                } else {
                    builder.method(method, HttpRequest.BodyPublishers.noBody());
                }

                HttpClient client = HttpClient.newHttpClient();
                HttpResponse<String> response = client.send(builder.build(), HttpResponse.BodyHandlers.ofString());

                QMessageBox.information(this, "Response", "Status: " + response.statusCode() + "\n" + response.body());

            } catch (Exception e) {
                QMessageBox.critical(this, "Request Error", e.getMessage());
            }
        });
        layout.addWidget(testButton);

        methodSelector.currentTextChanged.connect(text -> bodyState.put("method", text));
        urlField.textChanged.connect(text -> bodyState.put("url", text));

        return panel;
    }

    private String resolveVault(String value) {
        if (value != null && value.startsWith("{vault:")) {
            String key = value.substring(7, value.length() - 1);
            return SecureVault.getInstance().retrieve(key);
        }
        return value;
    }

    private String appendParams(String url, Map<String, String> params) {
        if (params.isEmpty()) return url;
        StringBuilder sb = new StringBuilder(url);
        if (!url.contains("?")) sb.append("?");
        else if (!url.endsWith("&")) sb.append("&");

        for (Map.Entry<String, String> entry : params.entrySet()) {
            sb.append(URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8));
            sb.append("=");
            sb.append(URLEncoder.encode(resolveVault(entry.getValue()), StandardCharsets.UTF_8));
            sb.append("&");
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    private QTableWidget createKeyValueTable() {
        QTableWidget table = new QTableWidget(2, 2);
        table.setHorizontalHeaderLabels(Arrays.asList("Key", "Value"));
        table.horizontalHeader().setStretchLastSection(true);
        table.verticalHeader().setVisible(false);
        table.setSelectionMode(QAbstractItemView.SelectionMode.NoSelection);
        return table;
    }

    private Map<String, String> getTableData(QTableWidget table) {
        Map<String, String> map = new HashMap<>();
        for (int row = 0; row < table.rowCount(); row++) {
            QTableWidgetItem keyItem = table.item(row, 0);
            QTableWidgetItem valueItem = table.item(row, 1);
            if (keyItem != null && valueItem != null) {
                String key = keyItem.text().trim();
                String value = valueItem.text().trim();
                if (!key.isEmpty()) {
                    map.put(key, value);
                }
            }
        }
        return map;
    }

    private void setTableData(QTableWidget table, Map<String, String> data) {
        table.setRowCount(Math.max(data.size(), 2));
        int row = 0;
        for (Map.Entry<String, String> entry : data.entrySet()) {
            table.setItem(row, 0, new QTableWidgetItem(entry.getKey()));
            table.setItem(row, 1, new QTableWidgetItem(entry.getValue()));
            row++;
        }
    }

    private void restoreState() {
        if (bodyState.containsKey("method"))
            methodSelector.setCurrentText(bodyState.get("method").toString());

        if (bodyState.containsKey("url"))
            urlField.setText(bodyState.get("url").toString());

        if (bodyState.containsKey("headers") && bodyState.get("headers") instanceof Map<?, ?> headers) {
            Map<String, String> converted = new HashMap<>();
            headers.forEach((k, v) -> converted.put(k.toString(), v.toString()));
            setTableData(headersTable, converted);
        }

        if (bodyState.containsKey("params") && bodyState.get("params") instanceof Map<?, ?> params) {
            Map<String, String> converted = new HashMap<>();
            params.forEach((k, v) -> converted.put(k.toString(), v.toString()));
            setTableData(paramsTable, converted);
        }
    }

    @Override
    public QColor getNodeColor() {
        return QColor.fromRgb(0, 120, 215);
    }

    @Override
    public NodeDTO toDTO() {
        bodyState.put("method", methodSelector.currentText());
        bodyState.put("url", urlField.text());
        bodyState.put("headers", getTableData(headersTable));
        bodyState.put("params", getTableData(paramsTable));
        return super.toDTO();
    }

    @Override
    public void fromDTO(NodeDTO dto) {
        super.fromDTO(dto);
        restoreState();
    }

    public void setMethod(String method) {
        this.method = method;
        updateSummary();
    }

    public void setUrl(String url) {
        this.url = url;
        updateSummary();
    }

    public String getMethod() {
        return method;
    }

    public String getUrl() {
        return url;
    }

    private void updateSummary() {
        if (summaryLabel != null) {
            summaryLabel.setText(method + " → " + url);
        }
    }
}