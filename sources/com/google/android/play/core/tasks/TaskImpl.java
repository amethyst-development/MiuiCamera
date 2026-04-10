package com.google.android.play.core.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
class TaskImpl<TResult> extends Task<TResult> {
    private boolean isComplete;
    private Exception mException;
    private TResult mResult;
    private final Object lock = new Object();
    private InvocationListenerManager<TResult> mListenerManager = new InvocationListenerManager<>();

    private void assertComplete() {
        if (!this.isComplete) {
            throw new RuntimeException("Task is not yet complete");
        }
    }

    private void invokeListeners() {
        synchronized (this.lock) {
            try {
                if (this.isComplete) {
                    this.mListenerManager.invokeListener(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.play.core.tasks.Task
    public Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> onCompleteListener) {
        return addOnCompleteListener(TaskExecutors.MAIN_THREAD, onCompleteListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.play.core.tasks.Task
    public Task<TResult> addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        this.mListenerManager.addInvocationListener(new InvokeFailureListener(executor, onFailureListener));
        invokeListeners();
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.play.core.tasks.Task
    public Task<TResult> addOnSuccessListener(Executor executor, OnSuccessListener<? super TResult> onSuccessListener) {
        this.mListenerManager.addInvocationListener(new InvokeSuccessListener(executor, onSuccessListener));
        invokeListeners();
        return this;
    }

    @Override // com.google.android.play.core.tasks.Task
    public Exception getException() {
        Exception exc;
        synchronized (this.lock) {
            exc = this.mException;
        }
        return exc;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.play.core.tasks.Task
    public <X extends Throwable> TResult getResult(Class<X> cls) throws Throwable {
        return null;
    }

    @Override // com.google.android.play.core.tasks.Task
    public boolean isComplete() {
        boolean z4;
        synchronized (this.lock) {
            z4 = this.isComplete;
        }
        return z4;
    }

    @Override // com.google.android.play.core.tasks.Task
    public boolean isSuccessful() {
        boolean z4;
        synchronized (this.lock) {
            try {
                z4 = this.isComplete && this.mException == null;
            } finally {
            }
        }
        return z4;
    }

    public boolean setException(@NonNull Exception exc) {
        synchronized (this.lock) {
            try {
                if (this.isComplete) {
                    return false;
                }
                this.isComplete = true;
                this.mException = exc;
                this.mListenerManager.invokeListener(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean setResult(TResult tresult) {
        synchronized (this.lock) {
            try {
                if (this.isComplete) {
                    return false;
                }
                this.isComplete = true;
                this.mResult = tresult;
                this.mListenerManager.invokeListener(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void setResultCheck(TResult tresult) {
        synchronized (this.lock) {
            if (this.isComplete) {
                throw new RuntimeException("Task is already complete");
            }
            this.isComplete = true;
            this.mResult = tresult;
        }
        this.mListenerManager.invokeListener(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.google.android.play.core.tasks.Task
    public Task<TResult> addOnCompleteListener(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.mListenerManager.addInvocationListener(new InvokeCompleteListener(executor, onCompleteListener));
        invokeListeners();
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.google.android.play.core.tasks.Task
    public TResult getResult() {
        TResult tresult;
        synchronized (this.lock) {
            try {
                assertComplete();
                if (this.mException != null) {
                    throw new RuntimeExecutionException(this.mException);
                }
                tresult = this.mResult;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // com.google.android.play.core.tasks.Task
    public Task<TResult> addOnFailureListener(OnFailureListener onFailureListener) {
        return addOnFailureListener(TaskExecutors.MAIN_THREAD, onFailureListener);
    }

    @Override // com.google.android.play.core.tasks.Task
    public Task<TResult> addOnSuccessListener(OnSuccessListener<? super TResult> onSuccessListener) {
        return addOnSuccessListener(TaskExecutors.MAIN_THREAD, onSuccessListener);
    }
}
