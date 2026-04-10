package com.google.android.play.core.tasks;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public class Tasks {

    public static class AwaitTaskListener<TResult> implements OnFailureListener, OnSuccessListener<TResult> {
        private final CountDownLatch countDownLatch;

        public void await() throws InterruptedException {
            this.countDownLatch.await();
        }

        public boolean awaitTimeout(long j10, TimeUnit timeUnit) throws InterruptedException {
            return this.countDownLatch.await(j10, timeUnit);
        }

        @Override // com.google.android.play.core.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            this.countDownLatch.countDown();
        }

        @Override // com.google.android.play.core.tasks.OnSuccessListener
        public void onSuccess(TResult tresult) {
            this.countDownLatch.countDown();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private AwaitTaskListener() {
            this.countDownLatch = new CountDownLatch(1);
        }
    }

    private Tasks() {
    }

    private static void addTaskListener(Task<?> task, AwaitTaskListener awaitTaskListener) {
        Executor executor = TaskExecutors.sExecutor;
        task.addOnSuccessListener(executor, awaitTaskListener);
        task.addOnFailureListener(executor, awaitTaskListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static <TResult> TResult await(Task<TResult> task) throws ExecutionException, InterruptedException {
        if (task == null) {
            throw new NullPointerException("Task must not be null");
        }
        if (task.isComplete()) {
            return (TResult) getResult(task);
        }
        AwaitTaskListener awaitTaskListener = new AwaitTaskListener();
        addTaskListener(task, awaitTaskListener);
        awaitTaskListener.await();
        return (TResult) getResult(task);
    }

    public static <TResult> Task<TResult> createTaskAndSetResult(TResult tresult) {
        TaskImpl taskImpl = new TaskImpl();
        taskImpl.setResult(tresult);
        return taskImpl;
    }

    private static <TResult> TResult getResult(Task<TResult> task) throws ExecutionException {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        throw new ExecutionException(task.getException());
    }

    public static <TResult> TResult await(Task<TResult> task, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (task == null) {
            throw new NullPointerException("Task must not be null");
        }
        if (timeUnit != null) {
            if (task.isComplete()) {
                return (TResult) getResult(task);
            }
            AwaitTaskListener awaitTaskListener = new AwaitTaskListener();
            addTaskListener(task, awaitTaskListener);
            if (awaitTaskListener.awaitTimeout(j10, timeUnit)) {
                return (TResult) getResult(task);
            }
            throw new TimeoutException("Timed out waiting for Task");
        }
        throw new NullPointerException("TimeUnit must not be null");
    }
}
