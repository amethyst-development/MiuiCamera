package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class InvokeSuccessListener<TResult> implements InvocationListener<TResult> {
    final Object lock = new Object();
    private final Executor mExecutor;
    final OnSuccessListener<? super TResult> mListener;

    public InvokeSuccessListener(Executor executor, OnSuccessListener<? super TResult> onSuccessListener) {
        this.mExecutor = executor;
        this.mListener = onSuccessListener;
    }

    @Override // com.google.android.play.core.tasks.InvocationListener
    public void invoke(Task<TResult> task) {
        if (task.isSuccessful()) {
            synchronized (this.lock) {
                try {
                    if (this.mListener == null) {
                        return;
                    }
                    this.mExecutor.execute(new TaskSuccessRunnable(this, task));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
