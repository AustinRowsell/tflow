package com.floweditor.ui.components.accordion;

import io.qt.core.QEasingCurve;
import io.qt.core.QPropertyAnimation;
import io.qt.core.Qt;
import io.qt.gui.QTransform;
import io.qt.widgets.QHBoxLayout;
import io.qt.widgets.QLabel;
import io.qt.widgets.QVBoxLayout;
import io.qt.widgets.QWidget;

class AccordionSection extends QWidget {
    private final AccordionHeaderButton headerButton;
    private final QLabel arrowIcon;
    private final QWidget content;
    private final QVBoxLayout contentLayout;
    private final QPropertyAnimation contentAnimation;
    private final QPropertyAnimation arrowRotationAnimation;
    private final Accordion parentAccordion;
    private final String sectionTitle;
    private boolean isExpanded = false;

    private final QTransform rotateDown = new QTransform().rotate(0);
    private final QTransform rotateUp = new QTransform().rotate(180);

    public AccordionSection(String title, QWidget contentWidget, Accordion parent) {
        this.parentAccordion = parent;
        this.sectionTitle = title;

        QVBoxLayout layout = new QVBoxLayout(this);
        layout.setSpacing(0);
        layout.setContentsMargins(0, 0, 0, 0);

        QWidget headerWidget = new QWidget();
        QHBoxLayout headerLayout = new QHBoxLayout(headerWidget);
        headerLayout.setContentsMargins(0, 0, 0, 0);

        headerButton = new AccordionHeaderButton(title, this::toggle);
        headerButton.setFlat(true);
        headerButton.setFocusPolicy(Qt.FocusPolicy.StrongFocus);
        headerButton.setStyleSheet("""
            QPushButton {
                background-color: #444;
                color: white;
                padding: 8px;
                font-weight: bold;
                text-align: left;
                border: 2px solid transparent;
            }
            QPushButton:hover {
                background-color: #555;
            }
            QPushButton:focus {
                border: 2px solid #00aaff;
                border-radius: 4px;
                transition: border 0.3s ease;
            }
        """);

        arrowIcon = new QLabel("\u25BC"); // Down arrow unicode
        arrowIcon.setStyleSheet("color: white; font-weight: bold; padding-right: 8px;");
        headerLayout.addWidget(headerButton);
        headerLayout.addStretch();
        headerLayout.addWidget(arrowIcon);
        layout.addWidget(headerWidget);

        content = new QWidget();
        content.setMaximumHeight(0);
        content.setStyleSheet("background-color: #eee;");
        contentLayout = new QVBoxLayout(content);
        contentLayout.setContentsMargins(10, 10, 10, 10);
        contentLayout.addWidget(contentWidget);
        layout.addWidget(content);

        contentAnimation = new QPropertyAnimation(content, "maximumHeight");
        contentAnimation.setDuration(300);
        contentAnimation.setEasingCurve(QEasingCurve.Type.InOutQuad);

        arrowRotationAnimation = new QPropertyAnimation(arrowIcon, "rotation");
        arrowRotationAnimation.setDuration(300);
        arrowRotationAnimation.setEasingCurve(QEasingCurve.Type.InOutQuad);

        headerButton.clicked.connect(this, "toggle()");

        if (Accordion.getStoredExpandedSections().contains(title)) {
            expandImmediately();
        }
    }

    public void toggle() {
        if (!isExpanded && !parentAccordion.isMultiExpandEnabled()) {
            parentAccordion.collapseAllExcept(this);
        }

        int startHeight = isExpanded ? content.sizeHint().height() : 0;
        int endHeight = isExpanded ? 0 : content.sizeHint().height();

        contentAnimation.stop();
        contentAnimation.setStartValue(startHeight);
        contentAnimation.setEndValue(endHeight);
        contentAnimation.start();

        arrowRotationAnimation.stop();
        arrowRotationAnimation.setStartValue(isExpanded ? 180 : 0);
        arrowRotationAnimation.setEndValue(isExpanded ? 0 : 180);
        arrowRotationAnimation.start();

        isExpanded = !isExpanded;
        Accordion.updateStoredExpandedSections(sectionTitle, isExpanded);
    }

    public void collapse() {
        if (isExpanded) {
            int startHeight = content.sizeHint().height();
            contentAnimation.stop();
            contentAnimation.setStartValue(startHeight);
            contentAnimation.setEndValue(0);
            contentAnimation.start();

            arrowRotationAnimation.stop();
            arrowRotationAnimation.setStartValue(180);
            arrowRotationAnimation.setEndValue(0);
            arrowRotationAnimation.start();

            isExpanded = false;
            Accordion.updateStoredExpandedSections(sectionTitle, false);
        }
    }

    private void expandImmediately() {
        content.setMaximumHeight(content.sizeHint().height());
        arrowIcon.setStyleSheet("transform: rotate(180deg); color: white; font-weight: bold; padding-right: 8px;");
        isExpanded = true;
    }
}
