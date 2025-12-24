package com.floweditor.editor.engine;

import org.quartz.*;
import org.quartz.impl.StdSchedulerFactory;

import java.util.UUID;

public class QuartzScheduler {
    private final Scheduler scheduler;

    public QuartzScheduler() throws SchedulerException {
        scheduler = StdSchedulerFactory.getDefaultScheduler();
        scheduler.start();
    }

    public void schedule(String cronExpr, Runnable task) throws SchedulerException {
        JobDetail job = JobBuilder.newJob(TaskWrapper.class)
            .withIdentity(UUID.randomUUID().toString())
            .build();

        job.getJobDataMap().put("task", task);

        Trigger trigger = TriggerBuilder.newTrigger()
            .withSchedule(CronScheduleBuilder.cronSchedule(cronExpr))
            .build();

        scheduler.scheduleJob(job, trigger);
    }

    public static class TaskWrapper implements Job {
        @Override
        public void execute(JobExecutionContext context) {
            Runnable task = (Runnable) context.getMergedJobDataMap().get("task");
            task.run();
        }
    }

    public void shutdown() throws SchedulerException {
        scheduler.shutdown();
    }
}
