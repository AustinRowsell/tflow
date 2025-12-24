package com.floweditor.editor.ui.dashboard;

public interface DashboardService {
    int getWorkflowCount();
    int getExecutionsToday();
    int getFailureCount();
    String[] getRecentLogs();
}
