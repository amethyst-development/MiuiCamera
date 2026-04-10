package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
class InvokeCompleteListener<TResult> implements InvocationListener<TResult> {
    final Object lock = new Object();
    private final Executor mExecutor;
    final OnCompleteListener<? super TResult> mListener;

    public InvokeCompleteListener(Executor executor, OnCompleteListener<? super TResult> onCompleteListener) {
        this.mExecutor = executor;
        this.mListener = onCompleteListener;
    }

    @Override // com.google.android.play.core.tasks.InvocationListener
    public void invoke(Task<TResult> task) {
        synchronized (this.lock) {
            try {
                if (this.mListener == null) {
                    return;
                }
                this.mExecutor.execute(new TaskCompleteRunnable(this, task));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
