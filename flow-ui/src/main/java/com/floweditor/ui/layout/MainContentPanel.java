package com.floweditor.ui.layout;

import com.floweditor.ui.utils.AnimationUtil;
import io.qt.widgets.QStackedWidget;
import io.qt.widgets.QWidget;

public class MainContentPanel extends QStackedWidget {
    public MainContentPanel(QWidget dashboardView, QWidget workflowView, QWidget vaultPanel, QWidget settingsPanel) {
        addWidget(dashboardView);   // index 0
        addWidget(workflowView);    // index 1
        addWidget(vaultPanel);      // index 2
        addWidget(settingsPanel);   // index 3
    }

    public void switchTo(String name) {
        int targetIndex = switchIndex(name);
        if (targetIndex >= 0 && targetIndex != currentIndex()) {
            animateTo(targetIndex);
        }
    }

    private int switchIndex(String name) {
        return switch (name) {
            case "Dashboard" -> 0;
            case "Workflows" -> 1;
            case "Secrets"   -> 2;
            case "Settings"  -> 3;
            default -> -1;
        };
    }

    private void animateTo(int targetIndex) {
        QWidget next = widget(targetIndex);
        setCurrentIndex(targetIndex);
        AnimationUtil.fadeIn(next, 200).start();
    }
}
