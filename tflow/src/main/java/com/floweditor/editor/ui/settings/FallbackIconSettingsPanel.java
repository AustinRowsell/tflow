package com.floweditor.editor.ui.settings;

import com.floweditor.editor.AppState;
import io.qt.widgets.*;

public class FallbackIconSettingsPanel extends QWidget {

    public FallbackIconSettingsPanel() {
        QVBoxLayout layout = new QVBoxLayout(this);

        QLabel bgLabel = new QLabel("Background Color (Hex):");
        QLineEdit bgField = new QLineEdit(AppState.getString("icon.fallback.bg", "#cccccc"));

        QLabel fgLabel = new QLabel("Text Color (Hex):");
        QLineEdit fgField = new QLineEdit(AppState.getString("icon.fallback.fg", "#444444"));

        QLabel charLabel = new QLabel("Fallback Character:");
        QLineEdit charField = new QLineEdit(AppState.getString("icon.fallback.char", "?"));

        QPushButton saveButton = new QPushButton("Save");
        saveButton.clicked.connect(() -> {
            AppState.set("icon.fallback.bg", bgField.text());
            AppState.set("icon.fallback.fg", fgField.text());
            AppState.set("icon.fallback.char", charField.text());
            AppState.save();
            QMessageBox.information(this, "Saved", "Fallback icon settings updated.");
        });

        layout.addWidget(bgLabel);
        layout.addWidget(bgField);
        layout.addWidget(fgLabel);
        layout.addWidget(fgField);
        layout.addWidget(charLabel);
        layout.addWidget(charField);
        layout.addStretch();
        layout.addWidget(saveButton);
    }
}
