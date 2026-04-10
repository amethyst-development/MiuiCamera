package u5;

import A3.C0671c2;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static final boolean e = u5.a.f28738a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f28739a = new ConcurrentLinkedQueue();
    public final d b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Thread f28740c;
    public x5.c d;

    public class a implements Runnable {
        public a() {
        }

        /* JADX DEBUG: Another duplicated slice has different insns count: {[SGET, IGET, INVOKE]}, finally: {[SGET, IGET, INVOKE, INVOKE, IF] complete} */
        @Override // java.lang.Runnable
        public final void run() {
            ConcurrentLinkedQueue concurrentLinkedQueue;
            d dVar;
            b bVar = b.this;
            boolean z4 = b.e;
            C0671c2.g("b", "start worker thread");
            do {
                try {
                    d dVar2 = bVar.b;
                    boolean z7 = b.e;
                    dVar2.a();
                    while (true) {
                        concurrentLinkedQueue = bVar.f28739a;
                        boolean zIsEmpty = concurrentLinkedQueue.isEmpty();
                        dVar = bVar.b;
                        if (!zIsEmpty) {
                            break;
                        }
                        if (b.e) {
                            C0671c2.G("b", "queue is empty, wait for new messages");
                        }
                        dVar.b.await();
                    }
                    x5.c cVar = (x5.c) concurrentLinkedQueue.poll();
                    bVar.d = cVar;
                    if (cVar == null) {
                        boolean z10 = b.e;
                        if (dVar.f28760a.isHeldByCurrentThread()) {
                            dVar.b();
                        }
                    } else {
                        cVar.b();
                        boolean z11 = b.e;
                        if (z11) {
                            C0671c2.G("b", "poll mLastMessage " + bVar.d);
                        }
                        if (dVar.f28760a.isHeldByCurrentThread()) {
                            dVar.b();
                        }
                        if (z11) {
                            C0671c2.G("b", "run, mLastMessage " + bVar.d);
                        }
                        try {
                            bVar.d.a();
                            dVar.a();
                            bVar.d.c();
                            if (dVar.f28760a.isHeldByCurrentThread()) {
                                dVar.b();
                            }
                        } catch (InterruptedException unused) {
                            boolean z12 = b.e;
                            if (dVar.f28760a.isHeldByCurrentThread()) {
                                dVar.b();
                            }
                        } catch (Throwable th2) {
                            boolean z13 = b.e;
                            if (dVar.f28760a.isHeldByCurrentThread()) {
                                dVar.b();
                            }
                            throw th2;
                        }
                    }
                } catch (InterruptedException unused2) {
                    d dVar3 = bVar.b;
                    boolean z14 = b.e;
                    if (dVar3.f28760a.isHeldByCurrentThread()) {
                        bVar.b.b();
                    }
                } catch (Throwable th3) {
                    d dVar4 = bVar.b;
                    boolean z15 = b.e;
                    if (dVar4.f28760a.isHeldByCurrentThread()) {
                        bVar.b.b();
                    }
                    throw th3;
                }
            } while (!Thread.currentThread().isInterrupted());
            C0671c2.g("b", "end worker thread");
        }
    }

    public b() {
        Thread thread = new Thread(new a(), "b");
        this.f28740c = thread;
        thread.start();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE, IF, IGET, INVOKE, CONSTRUCTOR, INVOKE, INVOKE, INVOKE, IGET, INVOKE] complete} */
    public final void a(x5.d dVar) {
        d dVar2 = this.b;
        boolean z4 = e;
        if (z4) {
            C0671c2.G("b", ">> addMessage, lock " + dVar);
        }
        try {
            try {
                dVar2.a();
                this.f28739a.add(dVar);
                dVar2.b.signal();
                if (z4) {
                    C0671c2.G("b", "<< addMessage, unlock " + dVar);
                }
                if (!dVar2.f28760a.isHeldByCurrentThread()) {
                    return;
                }
            } catch (InterruptedException unused) {
                C0671c2.g("b", "Interrupted when addMessage.");
                if (z4) {
                    C0671c2.G("b", "<< addMessage, unlock " + dVar);
                }
                if (!dVar2.f28760a.isHeldByCurrentThread()) {
                    return;
                }
            }
            dVar2.b();
        } catch (Throwable th2) {
            if (z4) {
                C0671c2.G("b", "<< addMessage, unlock " + dVar);
            }
            if (dVar2.f28760a.isHeldByCurrentThread()) {
                dVar2.b();
            }
            throw th2;
        }
    }

    public final void b() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f28739a;
        boolean z4 = e;
        if (z4) {
            C0671c2.G("b", ">> clearAllPendingMessages, mPlayerMessagesQueue " + concurrentLinkedQueue);
        }
        if (!this.b.f28760a.isHeldByCurrentThread()) {
            throw new RuntimeException("cannot perform action, you are not holding a lock");
        }
        concurrentLinkedQueue.clear();
        if (z4) {
            C0671c2.G("b", "<< clearAllPendingMessages, mPlayerMessagesQueue " + concurrentLinkedQueue);
        }
    }

    public final void c() {
        boolean z4 = e;
        d dVar = this.b;
        if (z4) {
            C0671c2.G("b", "pauseQueueProcessing, lock " + dVar);
        }
        try {
            dVar.a();
        } catch (InterruptedException unused) {
            C0671c2.g("b", "Interrupted when pauseQueueProcessing.");
        }
    }

    public final void d() {
        boolean z4 = e;
        d dVar = this.b;
        if (z4) {
            C0671c2.G("b", "resumeQueueProcessing, unlock " + dVar);
        }
        if (dVar.f28760a.isHeldByCurrentThread()) {
            dVar.b();
        }
    }
}
