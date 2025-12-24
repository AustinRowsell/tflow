package com.floweditor.editor.ui.dashboard;

import com.floweditor.editor.engine.execution.ExecutionLog;
import com.floweditor.editor.repository.WorkflowRepository;

public class RealDashboardService implements DashboardService {
    @Override
    public int getWorkflowCount() {
        return WorkflowRepository.getInstance().countAll();
    }

    @Override
    public int getExecutionsToday() {
        return ExecutionLog.getInstance().countToday();
    }

    @Override
    public int getFailureCount() {
        return ExecutionLog.getInstance().countFailures();
    }

    @Override
    public String[] getRecentLogs() {
        return ExecutionLog.getInstance().latestMessages(10);
    }
}
