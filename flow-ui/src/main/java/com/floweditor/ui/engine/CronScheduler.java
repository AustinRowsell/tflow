package com.floweditor.ui.engine;

import java.util.Timer;
import java.util.TimerTask;

public class CronScheduler {
    private final Timer timer = new Timer();

    public void scheduleEvery(int seconds, Runnable task) {
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                task.run();
            }
        }, 0, seconds * 1000L);
    }

    public void stop() {
        timer.cancel();
    }
}
