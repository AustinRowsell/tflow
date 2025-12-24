package com.floweditor.editor.ui.components.accordion;

import io.qt.core.QTimer;
import io.qt.gui.QColor;
import io.qt.gui.QPalette;
import io.qt.widgets.*;

public class AccordionDemo {
    public static void main(String[] args) {
        QApplication.initialize(args);

        QWidget window = new QWidget();
        window.setWindowTitle("Qt Jambi Accordion");
        window.resize(400, 300);

        Accordion accordion = new Accordion();

        QCheckBox toggleMultiExpand = new QCheckBox("Enable Multi-Expand");
        toggleMultiExpand.setChecked(accordion.isMultiExpandEnabled());
        toggleMultiExpand.stateChanged.connect(() -> {
            accordion.setMultiExpandEnabled(toggleMultiExpand.isChecked());
            QPalette palette = toggleMultiExpand.palette();
            QColor original = palette.color(QPalette.ColorRole.Button);
            toggleMultiExpand.setStyleSheet("background-color: yellow;");
            QTimer.singleShot(300, () -> toggleMultiExpand.setStyleSheet(""));
        });

        accordion.addSection("Section 1", new QLabel("This is content of section 1"));
        accordion.addSection("Section 2", new QLabel("Another section content here"));

        QTextEdit longContent = new QTextEdit();
        longContent.setPlainText("Line 1\nLine 2\nLine 3\nLine 4\nLine 5\nLine 6");
        accordion.addSection("Section 3", longContent);

        QVBoxLayout layout = new QVBoxLayout(window);
        layout.addWidget(toggleMultiExpand);
        layout.addWidget(accordion);
        window.setLayout(layout);

        window.show();
        QApplication.exec();
    }
}