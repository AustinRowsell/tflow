package com.floweditor.ui;

import io.qt.core.QPoint;
import io.qt.core.QTimer;
import io.qt.core.Qt;
import io.qt.widgets.QFrame;
import io.qt.widgets.QLabel;
import io.qt.widgets.QVBoxLayout;
import io.qt.widgets.QWidget;

public class ToastManager {

    public enum Type { INFO, WARNING, ERROR }

    public static void show(QWidget parent, String message) {
        show(parent, message, Type.INFO);
    }

    public static void show(QWidget parent, String message, Type type) {
        QFrame toast = new QFrame(parent);
        toast.setWindowFlags(Qt.WindowType.FramelessWindowHint);
        toast.setAttribute(Qt.WidgetAttribute.WA_TranslucentBackground, true);
        toast.setStyleSheet(switchStyle(type));

        QLabel label = new QLabel(message, toast);
        label.setWordWrap(true);
        label.setAlignment(Qt.AlignmentFlag.AlignCenter);
        label.setMargin(10);

        QVBoxLayout layout = new QVBoxLayout(toast);
        layout.addWidget(label);
        toast.setLayout(layout);
        toast.adjustSize();

        // Position bottom-right
        QPoint globalPos = parent.mapToGlobal(new QPoint(parent.width(), parent.height()));
        toast.move(globalPos.x() - toast.width() - 20, globalPos.y() - toast.height() - 20);

        toast.show();

        // Auto-dismiss
        QTimer.singleShot(3000, toast::close);
    }

    private static String switchStyle(Type type) {
        return switch (type) {
            case INFO -> """
                QFrame {
                    background-color: rgba(50, 150, 250, 200);
                    border-radius: 8px;
                }
                QLabel {
                    color: white;
                    font-weight: bold;
                }
                """;
            case WARNING -> """
                QFrame {
                    background-color: rgba(255, 200, 0, 220);
                    border-radius: 8px;
                }
                QLabel {
                    color: black;
                    font-weight: bold;
                }
                """;
            case ERROR -> """
                QFrame {
                    background-color: rgba(255, 80, 80, 220);
                    border-radius: 8px;
                }
                QLabel {
                    color: white;
                    font-weight: bold;
                }
                """;
        };
    }
}
