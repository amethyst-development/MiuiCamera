package com.google.android.play.core.tasks;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
final class InvocationListenerManager<TResult> {
    private boolean invoked;
    private final Object lock = new Object();
    private Queue<InvocationListener<TResult>> mInvocationListenerQueue;

    public void addInvocationListener(InvocationListener<TResult> invocationListener) {
        synchronized (this.lock) {
            try {
                if (this.mInvocationListenerQueue == null) {
                    this.mInvocationListenerQueue = new ArrayDeque();
                }
                this.mInvocationListenerQueue.add(invocationListener);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void invokeListener(Task<TResult> task) {
        InvocationListener<TResult> invocationListenerPoll;
        synchronized (this.lock) {
            if (this.mInvocationListenerQueue != null && !this.invoked) {
                this.invoked = true;
                while (true) {
                    synchronized (this.lock) {
                        try {
                            invocationListenerPoll = this.mInvocationListenerQueue.poll();
                            if (invocationListenerPoll == null) {
                                this.invoked = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    invocationListenerPoll.invoke(task);
                }
            }
        }
    }
}
