package u5;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f28760a;
    public final Condition b;

    public d() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f28760a = reentrantLock;
        this.b = reentrantLock.newCondition();
    }

    public final void a() throws InterruptedException {
        this.f28760a.lockInterruptibly();
    }

    public final void b() {
        this.f28760a.unlock();
    }
}
