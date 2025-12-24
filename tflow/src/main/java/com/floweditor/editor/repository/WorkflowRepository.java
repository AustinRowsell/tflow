package com.floweditor.editor.repository;

import com.floweditor.editor.engine.execution.ExecutionLog;
import com.floweditor.editor.events.DashboardEvent;
import com.floweditor.editor.events.DashboardEventBus;

import java.util.concurrent.atomic.AtomicInteger;

public class WorkflowRepository {
    private static final WorkflowRepository INSTANCE = new WorkflowRepository();
    private final AtomicInteger count = new AtomicInteger(57);

    private WorkflowRepository() {}

    public static WorkflowRepository getInstance() {
        return INSTANCE;
    }

    public int countAll() {
        return count.get();
    }

    public void registerWorkflow() {
        count.incrementAndGet();
        ExecutionLog.getInstance().logExecution("🆕 Workflow registered", false);
//        DashboardEventBus.getInstance().emit(DashboardEvent.log("🆕 Workflow registered"));
        DashboardEventBus.getInstance().emit(
                DashboardEvent.counts(
                        countAll(), // or however you track it
                        ExecutionLog.getInstance().countToday(),
                        ExecutionLog.getInstance().countFailures()
                )
        );
    }

    public void removeWorkflow() {
        count.decrementAndGet();
//        ExecutionLog.getInstance().logExecution("🗑️ Workflow removed", false);
        DashboardEventBus.getInstance().emit(DashboardEvent.log("🗑️ Workflow removed"));
        DashboardEventBus.getInstance().emit(
                DashboardEvent.counts(
                        countAll(),
                        ExecutionLog.getInstance().countToday(),
                        ExecutionLog.getInstance().countFailures()
                )
        );
    }
} 
