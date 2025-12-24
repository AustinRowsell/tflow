package com.floweditor.editor.engine;

import java.util.*;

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
