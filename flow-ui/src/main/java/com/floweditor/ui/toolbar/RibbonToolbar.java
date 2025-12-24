package com.floweditor.ui.toolbar;

import io.qt.core.QMetaObject;
import io.qt.core.QTimer;
import io.qt.widgets.QHBoxLayout;
import io.qt.widgets.QLabel;
import io.qt.widgets.QPushButton;
import io.qt.widgets.QWidget;

import java.util.function.Supplier;

public class RibbonToolbar extends QWidget {
    private QHBoxLayout layout;
    private QLabel zoomLabel;

    public RibbonToolbar() {
        layout = new QHBoxLayout(this);
        layout.setContentsMargins(10, 6, 10, 6);
        layout.setSpacing(12);
        setLayout(layout);

        setStyleSheet("""
            QWidget {
                background-color: #e1e1e1;
                border-bottom: 1px solid #cccccc;
            }
            QPushButton {
                background-color: #f5f5f5;
                border: 1px solid #ccc;
                border-radius: 4px;
                padding: 4px 10px;
            }
            QPushButton:hover {
                background-color: #dbeeff;
                border-color: #0078d7;
            }
        """);
    }

    public void setZoomLabelProvider(Supplier<String> zoomTextSupplier) {
        zoomLabel = new QLabel();
        layout.addStretch();
        layout.addWidget(zoomLabel);

        QTimer timer = new QTimer(this);
        timer.timeout.connect(() -> zoomLabel.setText(zoomTextSupplier.get()));
        timer.start(200);
    }

    public void addActionButton(String label, QMetaObject.Slot0 onClick) {
        QPushButton button = new QPushButton(label);
        button.clicked.connect(onClick);
        layout.addWidget(button);
    }

    public void addSpacer() {
        layout.addStretch();
    }
}
