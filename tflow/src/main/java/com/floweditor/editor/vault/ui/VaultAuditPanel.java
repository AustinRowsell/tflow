package com.floweditor.editor.vault.ui;

import com.floweditor.editor.vault.SecureVault;
import io.qt.widgets.*;

public class VaultAuditPanel extends QWidget {
    private final QListWidget logList = new QListWidget();
    private final QLineEdit filterField = new QLineEdit();
    private final QPushButton refreshButton = new QPushButton("Refresh");

    public VaultAuditPanel() {
        QVBoxLayout layout = new QVBoxLayout(this);

        filterField.setPlaceholderText("Filter by keyword...");
        layout.addWidget(new QLabel("Audit Log:"));
        layout.addWidget(filterField);
        layout.addWidget(refreshButton);
        layout.addWidget(logList);

        refreshButton.clicked.connect(this::refresh);
        filterField.textChanged.connect(this::refresh);

        refresh();
    }

    private void refresh() {
        logList.clear();
        String keyword = filterField.text().trim().toLowerCase();
        for (String entry : SecureVault.getInstance().getAuditLog()) {
            if (keyword.isEmpty() || entry.toLowerCase().contains(keyword)) {
                logList.addItem(entry);
            }
        }
    }
}
