package com.google.android.play.core.tasks;

/* JADX INFO: loaded from: classes3.dex */
final class TaskCompleteRunnable implements Runnable {
    private final InvokeCompleteListener mCompleteExecutor;
    private final Task mTask;

    public TaskCompleteRunnable(InvokeCompleteListener invokeCompleteListener, Task task) {
        this.mCompleteExecutor = invokeCompleteListener;
        this.mTask = task;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.mCompleteExecutor.lock) {
            try {
                OnCompleteListener<? super TResult> onCompleteListener = this.mCompleteExecutor.mListener;
                if (onCompleteListener != 0) {
                    onCompleteListener.onComplete((Task<? super TResult>) this.mTask);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
