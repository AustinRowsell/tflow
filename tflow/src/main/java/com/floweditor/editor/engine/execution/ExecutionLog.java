package com.floweditor.editor.engine.execution;

import com.floweditor.editor.events.DashboardEvent;
import com.floweditor.editor.events.DashboardEventBus;
import com.floweditor.editor.repository.WorkflowRepository;

import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ExecutionLog {
    private static final ExecutionLog INSTANCE = new ExecutionLog();
    private final List<LocalDate> executionDates = new CopyOnWriteArrayList<>();
    private final Deque<String> messages = new ArrayDeque<>();
    private final List<String> failures = new CopyOnWriteArrayList<>();

    private ExecutionLog() {}

    public static ExecutionLog getInstance() {
        return INSTANCE;
    }

    public void logExecution(String message, boolean failed) {
        DashboardEventBus.getInstance().emit(DashboardEvent.log("✅ Flow executed: "));
        executionDates.add(LocalDate.now());
        messages.addFirst(message);
        while (messages.size() > 100) messages.removeLast();
        if (failed) {
            DashboardEventBus.getInstance().emit(DashboardEvent.log("❌ Flow failed: "));
            failures.add(message);
        }
        DashboardEventBus.getInstance().emit(
                DashboardEvent.counts(
                        WorkflowRepository.getInstance().countAll(),
                        ExecutionLog.getInstance().countToday(),
                        ExecutionLog.getInstance().countFailures()
                )
        );
    }

    public int countToday() {
        LocalDate today = LocalDate.now();
        return (int) executionDates.stream().filter(d -> d.equals(today)).count();
    }

    public int countFailures() {
        return failures.size();
    }

    public String[] latestMessages(int limit) {
        return messages.stream().limit(limit).toArray(String[]::new);
    }
} 
