package com.floweditor.editor.vault.ui;

import com.floweditor.editor.vault.SecureVault;
import io.qt.widgets.*;

import java.nio.file.Path;

public class VaultManagerPanel extends QWidget {
    private final QLineEdit passwordField = new QLineEdit();
    private final QPushButton unlockButton = new QPushButton("Unlock Vault");
    private final QListWidget keyList = new QListWidget();
    private final QPushButton addButton = new QPushButton("Add");
    private final QPushButton editButton = new QPushButton("Edit");
    private final QPushButton removeButton = new QPushButton("Remove");
    private final QPushButton saveButton = new QPushButton("Save Vault");
    private final QPushButton loadButton = new QPushButton("Load Vault");

    public VaultManagerPanel() {
        QVBoxLayout layout = new QVBoxLayout(this);

        // Unlock section
        passwordField.setEchoMode(QLineEdit.EchoMode.Password);
        layout.addWidget(new QLabel("Master Password:"));
        layout.addWidget(passwordField);
        layout.addWidget(unlockButton);

        unlockButton.clicked.connect(() -> {
            try {
                char[] pw = passwordField.text().toCharArray();
                SecureVault.getInstance().initialize(pw);
                QMessageBox.information(this, "Vault", "Vault unlocked successfully");
            } catch (Exception e) {
                QMessageBox.critical(this, "Error", "Failed to unlock vault: " + e.getMessage());
            }
        });

        layout.addWidget(new QLabel("Stored Keys:"));
        layout.addWidget(keyList);

        // Button row
        QHBoxLayout buttonRow = new QHBoxLayout();
        buttonRow.addWidget(addButton);
        buttonRow.addWidget(editButton);
        buttonRow.addWidget(removeButton);
        layout.addLayout(buttonRow);

        QHBoxLayout fileRow = new QHBoxLayout();
        fileRow.addWidget(loadButton);
        fileRow.addWidget(saveButton);
        layout.addLayout(fileRow);

        addButton.clicked.connect(this::onAdd);
        editButton.clicked.connect(this::onEdit);
        removeButton.clicked.connect(this::onRemove);
        saveButton.clicked.connect(this::onSave);
        loadButton.clicked.connect(this::onLoad);

        updateList();
    }

    private void onAdd() {
        String key = QInputDialog.getText(this, "Add Secret", "Key:");
        if (key != null && !key.isEmpty()) {
            String value = QInputDialog.getText(this, "Add Secret", "Value:");
            if (value != null) {
                SecureVault.getInstance().store(key, value);
                updateList();
            }
        }
    }

    private void onEdit() {
        QListWidgetItem selected = keyList.currentItem();
        if (selected == null) return;
        String key = selected.text();
        String oldValue = SecureVault.getInstance().retrieve(key);
        String newValue = QInputDialog.getText(this, "Edit Secret", "Value:", QLineEdit.EchoMode.Normal, oldValue);
        if (newValue != null) {
            SecureVault.getInstance().store(key, newValue);
        }
    }

    private void onRemove() {
        QListWidgetItem selected = keyList.currentItem();
        if (selected != null) {
            SecureVault.getInstance().store(selected.text(), null);
            updateList();
        }
    }

    private void onSave() {
        String filePath = QFileDialog.getSaveFileName(this, "Save Vault", "", "Vault Files (*.vault)").result;
        if (filePath != null && !filePath.isEmpty()) {
            try {
                SecureVault.getInstance().persistToDisk(Path.of(filePath));
                QMessageBox.information(this, "Vault", "Vault saved successfully.");
            } catch (Exception e) {
                QMessageBox.critical(this, "Error", e.getMessage());
            }
        }
    }

    private void onLoad() {
        String filePath = QFileDialog.getOpenFileName(this, "Load Vault", "", "Vault Files (*.vault)").result;
        if (filePath != null && !filePath.isEmpty()) {
            try {
                SecureVault.getInstance().loadFromDisk(Path.of(filePath));
                updateList();
                QMessageBox.information(this, "Vault", "Vault loaded successfully.");
            } catch (Exception e) {
                QMessageBox.critical(this, "Error", e.getMessage());
            }
        }
    }

    private void updateList() {
        keyList.clear();
        for (String key : SecureVault.getInstance().getKeys()) {
            keyList.addItem(key);
        }
    }
}
