package com.floweditor.editor.events;

public class DashboardEvent {
    public enum Type { LOG, ALERT, COUNTS }

    public final Type type;
    public final String message;
    public final int workflowCount;
    public final int executionCount;
    public final int failureCount;

    private DashboardEvent(Type type, String message, int workflows, int executions, int failures) {
        this.type = type;
        this.message = message;
        this.workflowCount = workflows;
        this.executionCount = executions;
        this.failureCount = failures;
    }

    public static DashboardEvent log(String msg) {
        return new DashboardEvent(Type.LOG, msg, -1, -1, -1);
    }

    public static DashboardEvent counts(int workflows, int executions, int failures) {
        return new DashboardEvent(Type.COUNTS, null, workflows, executions, failures);
    }

    public static DashboardEvent alert(String msg) {
        return new DashboardEvent(Type.ALERT, msg, -1, -1, -1);
    }
}
