package com.xiaomi.milab.videosdk.utils;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class BackgroundExecutor {
    private static final ThreadLocal<String> CURRENT_SERIAL;
    public static final Executor DEFAULT_EXECUTOR;
    private static final String TAG = "BackgroundExecutor";
    private static final List<Task> TASKS;
    private static Executor executor;

    public static abstract class Task implements Runnable {
        private boolean executionAsked;
        private Future<?> future;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f19185id;
        private AtomicBoolean managed = new AtomicBoolean();
        private long remainingDelay;
        private String serial;
        private long targetTimeMillis;

        public Task(String str, long j10, String str2) {
            if (!"".equals(str)) {
                this.f19185id = str;
            }
            if (j10 > 0) {
                this.remainingDelay = j10;
                this.targetTimeMillis = System.currentTimeMillis() + j10;
            }
            if ("".equals(str2)) {
                return;
            }
            this.serial = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void postExecute() {
            Task taskTake;
            if (this.f19185id == null && this.serial == null) {
                return;
            }
            BackgroundExecutor.CURRENT_SERIAL.set(null);
            synchronized (BackgroundExecutor.class) {
                try {
                    BackgroundExecutor.TASKS.remove(this);
                    String str = this.serial;
                    if (str != null && (taskTake = BackgroundExecutor.take(str)) != null) {
                        if (taskTake.remainingDelay != 0) {
                            taskTake.remainingDelay = Math.max(0L, this.targetTimeMillis - System.currentTimeMillis());
                        }
                        BackgroundExecutor.execute(taskTake);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public abstract void execute();

        @Override // java.lang.Runnable
        public void run() {
            if (this.managed.getAndSet(true)) {
                return;
            }
            try {
                BackgroundExecutor.CURRENT_SERIAL.set(this.serial);
                execute();
            } finally {
                postExecute();
            }
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(Runtime.getRuntime().availableProcessors() * 2);
        DEFAULT_EXECUTOR = scheduledExecutorServiceNewScheduledThreadPool;
        executor = scheduledExecutorServiceNewScheduledThreadPool;
        TASKS = new ArrayList();
        CURRENT_SERIAL = new ThreadLocal<>();
    }

    private BackgroundExecutor() {
    }

    public static synchronized void cancelAll(String str, boolean z4) {
        try {
            for (int size = TASKS.size() - 1; size >= 0; size--) {
                List<Task> list = TASKS;
                Task task = list.get(size);
                if (str.equals(task.f19185id)) {
                    if (task.future != null) {
                        task.future.cancel(z4);
                        if (!task.managed.getAndSet(true)) {
                            task.postExecute();
                        }
                    } else if (task.executionAsked) {
                        Log.w(TAG, "A task with id " + task.f19185id + " cannot be cancelled (the executor set does not support it)");
                    } else {
                        list.remove(size);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static Future<?> directExecute(Runnable runnable, long j10) {
        if (j10 > 0) {
            Executor executor2 = executor;
            if (executor2 instanceof ScheduledExecutorService) {
                return ((ScheduledExecutorService) executor2).schedule(runnable, j10, TimeUnit.MILLISECONDS);
            }
            throw new IllegalArgumentException("The executor set does not support scheduling");
        }
        Executor executor3 = executor;
        if (executor3 instanceof ExecutorService) {
            return ((ExecutorService) executor3).submit(runnable);
        }
        executor3.execute(runnable);
        return null;
    }

    public static synchronized void execute(Task task) {
        Future<?> futureDirectExecute;
        try {
            if (task.serial == null || !hasSerialRunning(task.serial)) {
                task.executionAsked = true;
                futureDirectExecute = directExecute(task, task.remainingDelay);
            } else {
                futureDirectExecute = null;
            }
            if ((task.f19185id != null || task.serial != null) && !task.managed.get()) {
                task.future = futureDirectExecute;
                TASKS.add(task);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static boolean hasSerialRunning(String str) {
        for (Task task : TASKS) {
            if (task.executionAsked && str.equals(task.serial)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Task take(String str) {
        int size = TASKS.size();
        for (int i10 = 0; i10 < size; i10++) {
            List<Task> list = TASKS;
            if (str.equals(list.get(i10).serial)) {
                return list.remove(i10);
            }
        }
        return null;
    }
}
