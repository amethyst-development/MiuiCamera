package Eg;

import af.InterfaceC1191h;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: Eg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0829d<T> extends AbstractC0823a<T> {
    public final Thread d;
    public final AbstractC0830d0 e;

    public C0829d(InterfaceC1191h interfaceC1191h, Thread thread, AbstractC0830d0 abstractC0830d0) {
        super(interfaceC1191h, true);
        this.d = thread;
        this.e = abstractC0830d0;
    }

    @Override // Eg.u0
    public final void B(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.d;
        if (kotlin.jvm.internal.l.a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
