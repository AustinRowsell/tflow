package com.floweditor.ui.dashboard;

import com.floweditor.ui.ToastManager;
import com.floweditor.ui.events.DashboardEventBus;
import io.qt.core.QMetaObject;
import io.qt.core.QPropertyAnimation;
import io.qt.core.Qt;
import io.qt.gui.QColor;
import io.qt.gui.QFont;
import io.qt.widgets.*;

public class DashboardPanel extends QWidget {
    private final QLabel workflowsLabel = new QLabel("0");
    private final QLabel executionsLabel = new QLabel("0");
    private final QLabel failedLabel = new QLabel("0");
    private final QListWidget log = new QListWidget();

    public DashboardPanel() {
        QVBoxLayout layout = new QVBoxLayout(this);
        layout.setSpacing(12);
        layout.setContentsMargins(16, 16, 16, 16);

        QLabel header = new QLabel("📊 TaskFlow Dashboard");
        header.setFont(new QFont("Arial", 18, QFont.Weight.Bold.value()));
        layout.addWidget(header);

        QHBoxLayout cardRow = new QHBoxLayout();
        cardRow.setSpacing(10);
        cardRow.addWidget(createCard("Total Workflows", workflowsLabel));
        cardRow.addWidget(createCard("Executions Today", executionsLabel));
        cardRow.addWidget(createCard("Failed Jobs", failedLabel));
        layout.addLayout(cardRow);

        QLabel chartPlaceholder = new QLabel("[Chart Placeholder: Executions Over Time]");
        chartPlaceholder.setAlignment(Qt.AlignmentFlag.AlignCenter);
        chartPlaceholder.setMinimumHeight(120);
        chartPlaceholder.setStyleSheet("border: 1px dashed #aaa; color: #666;");
        layout.addWidget(chartPlaceholder);

        QLabel recent = new QLabel("Recent Activity:");
        recent.setFont(new QFont("Arial", 12, QFont.Weight.Bold.value()));
        layout.addWidget(recent);

        layout.addWidget(log);

        // Optional fade-in animation
        QGraphicsOpacityEffect fade = new QGraphicsOpacityEffect(this);
        setGraphicsEffect(fade);
        QPropertyAnimation anim = new QPropertyAnimation(fade, "opacity");
        anim.setDuration(500);
        anim.setStartValue(0);
        anim.setEndValue(1);
        anim.start();

        loadLiveData(new RealDashboardService());

        DashboardEventBus.getInstance().subscribe(event -> {
            QMetaObject.invokeMethod(() -> {
                switch (event.type) {
                    case LOG -> {
                        log.insertItem(0, event.message);
                        if (log.count() > 10) log.takeItem(log.count() - 1);
                    }
                    case COUNTS -> {
                        workflowsLabel.setText(String.valueOf(event.workflowCount));
                        executionsLabel.setText(String.valueOf(event.executionCount));
                        failedLabel.setText(String.valueOf(event.failureCount));
                    }
                    case ALERT -> {
                        // Log the alert
                        QListWidgetItem item = new QListWidgetItem("⚠️ ALERT: " + event.message);
                        item.setForeground(new QColor("red"));
                        log.insertItem(0, item);

                        // Show toast
                        ToastManager.show(this, event.message, ToastManager.Type.WARNING);
                    }
                }
            });
        });
    }

    private QWidget createCard(String title, QLabel valueLabel) {
        QWidget card = new QWidget();
        QVBoxLayout layout = new QVBoxLayout(card);
        layout.setContentsMargins(12, 8, 12, 8);
        layout.setSpacing(4);

        QLabel titleLabel = new QLabel(title);
        titleLabel.setStyleSheet("color: #666;");
        valueLabel.setFont(new QFont("Arial", 16, QFont.Weight.Bold.value()));

        layout.addWidget(titleLabel);
        layout.addWidget(valueLabel);
        card.setStyleSheet("background-color: #f6f6f6; border: 1px solid #ddd; border-radius: 6px;");
        return card;
    }

    private void loadLiveData(DashboardService service) {
        QMetaObject.invokeMethod(() -> {
            workflowsLabel.setText(String.valueOf(service.getWorkflowCount()));
            executionsLabel.setText(String.valueOf(service.getExecutionsToday()));
            failedLabel.setText(String.valueOf(service.getFailureCount()));

            log.clear();
            for (String entry : service.getRecentLogs()) {
                log.addItem(entry);
            }
        });
    }
}
