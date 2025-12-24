package com.floweditor.editor.ui.dashboard;

public class MockDashboardService implements DashboardService {
    @Override
    public int getWorkflowCount() {
        return 57;
    }

    @Override
    public int getExecutionsToday() {
        return 12;
    }

    @Override
    public int getFailureCount() {
        return 3;
    }

    @Override
    public String[] getRecentLogs() {
        return new String[]{
            "✅ Executed HttpRequestNode",
            "✅ Triggered Scheduled Flow",
            "❌ Failed JSON validation",
            "🔐 Vault accessed",
            "📝 Node updated"
        };
    }
}
