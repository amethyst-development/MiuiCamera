package com.google.android.play.core.tasks;

/* JADX INFO: loaded from: classes3.dex */
final class TaskFailureRunnable implements Runnable {
    private final InvokeFailureListener mFailureExecutor;
    private final Task mTask;

    public TaskFailureRunnable(InvokeFailureListener invokeFailureListener, Task task) {
        this.mFailureExecutor = invokeFailureListener;
        this.mTask = task;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.mFailureExecutor.lock) {
            try {
                OnFailureListener onFailureListener = this.mFailureExecutor.mListener;
                if (onFailureListener != null) {
                    onFailureListener.onFailure(this.mTask.getException());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
