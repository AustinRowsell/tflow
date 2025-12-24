package com.floweditor.ui.dashboard;

import com.floweditor.ui.engine.execution.ExecutionLog;
import com.floweditor.ui.repository.WorkflowRepository;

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
