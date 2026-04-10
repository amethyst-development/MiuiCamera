package com.xiaomi.idm.task;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes4.dex */
public class TaskFuture<T> implements Future<T> {
    private static final int EXC = 3;
    private static final int ING = 1;
    private static final int NEW = 0;
    private static final int NOR = 2;
    private Object result;
    private volatile int state = 0;
    private volatile WaitNode waiters;

    public static final class WaitNode {
        volatile WaitNode next;
        volatile Thread thread = Thread.currentThread();
    }

    private void finishSet() {
        WaitNode waitNode = this.waiters;
        if (waitNode == null) {
            return;
        }
        this.waiters = null;
        while (true) {
            Thread thread = waitNode.thread;
            if (thread != null) {
                waitNode.thread = null;
                LockSupport.unpark(thread);
            }
            WaitNode waitNode2 = waitNode.next;
            if (waitNode2 == null) {
                return;
            }
            waitNode.next = null;
            waitNode = waitNode2;
        }
    }

    private void removeWaiter(WaitNode waitNode) {
        if (waitNode != null) {
            waitNode.thread = null;
            while (true) {
                WaitNode waitNode2 = this.waiters;
                WaitNode waitNode3 = null;
                while (waitNode2 != null) {
                    WaitNode waitNode4 = waitNode2.next;
                    if (waitNode2.thread != null) {
                        waitNode3 = waitNode2;
                    } else if (waitNode3 != null) {
                        waitNode3.next = waitNode4;
                        if (waitNode3.thread == null) {
                            break;
                        }
                    } else {
                        synchronized (this) {
                            try {
                                if (this.waiters == waitNode2) {
                                    this.waiters = waitNode4;
                                }
                            } finally {
                            }
                        }
                    }
                    waitNode2 = waitNode4;
                }
                return;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    private T returnGet(int i10) throws ExecutionException, InterruptedException {
        T t10 = (T) this.result;
        if (i10 == 2) {
            return t10;
        }
        Throwable th2 = (Throwable) t10;
        throw new ExecutionException(th2.getMessage(), th2);
    }

    private int waitGet(boolean z4, long j10) throws InterruptedException {
        long j11;
        boolean z7 = false;
        long jNanoTime = 0;
        WaitNode waitNode = null;
        while (true) {
            int i10 = this.state;
            if (i10 > 1) {
                if (waitNode != null) {
                    waitNode.thread = null;
                }
                return i10;
            }
            if (i10 == 1) {
                Thread.yield();
            } else {
                if (Thread.interrupted()) {
                    removeWaiter(waitNode);
                    throw new InterruptedException();
                }
                if (waitNode == null) {
                    if (z4 && j10 <= 0) {
                        return i10;
                    }
                    waitNode = new WaitNode();
                } else if (!z7) {
                    synchronized (this) {
                        waitNode.next = this.waiters;
                        this.waiters = waitNode;
                    }
                    z7 = true;
                } else if (z4) {
                    if (jNanoTime == 0) {
                        jNanoTime = System.nanoTime();
                        if (jNanoTime == 0) {
                            jNanoTime = 1;
                        }
                        j11 = j10;
                    } else {
                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                        if (jNanoTime2 >= j10) {
                            removeWaiter(waitNode);
                            return this.state;
                        }
                        j11 = j10 - jNanoTime2;
                    }
                    if (this.state < 1) {
                        LockSupport.parkNanos(this, j11);
                    }
                } else {
                    LockSupport.park(this);
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z4) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        int iWaitGet = this.state;
        if (iWaitGet <= 1) {
            iWaitGet = waitGet(false, 0L);
        }
        return returnGet(iWaitGet);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.result != null && this.state > 1;
    }

    public void obtrudeException(Throwable th2, boolean z4) {
        th2.getClass();
        synchronized (this) {
            try {
                if (this.state == 0) {
                    this.result = th2;
                    this.state = 1;
                }
                if (this.state == 1) {
                    this.state = 3;
                }
                if (z4) {
                    this.result = th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        finishSet();
    }

    public void obtrudeValue(T t10, boolean z4) {
        synchronized (this) {
            try {
                if (this.state == 0) {
                    this.state = 1;
                    this.result = t10;
                }
                if (this.state == 1) {
                    this.state = 2;
                }
                if (z4) {
                    this.result = t10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        finishSet();
    }

    @Override // java.util.concurrent.Future
    public T get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        timeUnit.getClass();
        int iWaitGet = this.state;
        if (iWaitGet <= 1 && (iWaitGet = waitGet(true, timeUnit.toNanos(j10))) <= 1) {
            throw new TimeoutException();
        }
        return returnGet(iWaitGet);
    }
}
