package m7;

import android.os.Process;
import android.os.SystemClock;
import com.hannto.laser.HanntoError;
import java.util.concurrent.PriorityBlockingQueue;
import m7.C2961a;

/* JADX INFO: renamed from: m7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2962b extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PriorityBlockingQueue f24106a;
    public final Ue.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2961a f24107c;
    public volatile boolean d = false;

    public C2962b(PriorityBlockingQueue priorityBlockingQueue, Ue.a aVar, C2961a c2961a) {
        this.f24106a = priorityBlockingQueue;
        this.b = aVar;
        this.f24107c = c2961a;
    }

    public final void a() {
        AbstractC2963c abstractC2963c = (AbstractC2963c) this.f24106a.take();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            synchronized (abstractC2963c.b) {
            }
            C2965e c2965eA = abstractC2963c.a(this.b.c(abstractC2963c));
            synchronized (abstractC2963c.b) {
            }
            C2961a c2961a = this.f24107c;
            c2961a.getClass();
            synchronized (abstractC2963c.b) {
            }
            c2961a.f24103a.execute(new C2961a.b(abstractC2963c, c2965eA));
            synchronized (abstractC2963c.b) {
            }
        } catch (HanntoError e) {
            e.f18055a = SystemClock.elapsedRealtime() - jElapsedRealtime;
            abstractC2963c.getClass();
            C2961a c2961a2 = this.f24107c;
            c2961a2.getClass();
            c2961a2.f24103a.execute(new C2961a.b(abstractC2963c, new C2965e(e)));
            synchronized (abstractC2963c.b) {
            }
        } catch (Exception e2) {
            HanntoError hanntoError = new HanntoError(e2);
            hanntoError.f18055a = SystemClock.elapsedRealtime() - jElapsedRealtime;
            C2961a c2961a3 = this.f24107c;
            c2961a3.getClass();
            c2961a3.f24103a.execute(new C2961a.b(abstractC2963c, new C2965e(hanntoError)));
            synchronized (abstractC2963c.b) {
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.d) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }
}
