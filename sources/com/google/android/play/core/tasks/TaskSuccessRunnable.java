package com.google.android.play.core.tasks;

/* JADX INFO: loaded from: classes3.dex */
final class TaskSuccessRunnable implements Runnable {
    private final InvokeSuccessListener mSuccessExecutor;
    private final Task mTask;

    public TaskSuccessRunnable(InvokeSuccessListener invokeSuccessListener, Task task) {
        this.mSuccessExecutor = invokeSuccessListener;
        this.mTask = task;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.mSuccessExecutor.lock) {
            try {
                OnSuccessListener<? super TResult> onSuccessListener = this.mSuccessExecutor.mListener;
                if (onSuccessListener != 0) {
                    onSuccessListener.onSuccess((Object) this.mTask.getResult());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
