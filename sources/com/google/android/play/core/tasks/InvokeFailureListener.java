package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
class InvokeFailureListener<TResult> implements InvocationListener<TResult> {
    final Object lock = new Object();
    private final Executor mExecutor;
    final OnFailureListener mListener;

    public InvokeFailureListener(Executor executor, OnFailureListener onFailureListener) {
        this.mExecutor = executor;
        this.mListener = onFailureListener;
    }

    @Override // com.google.android.play.core.tasks.InvocationListener
    public void invoke(Task<TResult> task) {
        if (task.isSuccessful()) {
            return;
        }
        synchronized (this.lock) {
            try {
                if (this.mListener == null) {
                    return;
                }
                this.mExecutor.execute(new TaskFailureRunnable(this, task));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
