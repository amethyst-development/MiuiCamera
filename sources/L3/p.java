package L3;

import A.RunnableC0621s0;
import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f4753a;
    public a b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4754c = new Object();
    public int d = 3000;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RunnableC0621s0 f4755f = new RunnableC0621s0(this, 7);

    public interface a {
        void a();

        boolean b();

        boolean c();

        void reset();
    }

    public p(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        this.f4753a = new Handler(handlerThread.getLooper());
    }

    public final void a(int i10) {
        this.d = i10;
        synchronized (this.f4754c) {
            this.e = false;
            this.f4753a.removeCallbacks(this.f4755f);
            this.f4753a.postDelayed(this.f4755f, this.d);
        }
    }

    public final void b() {
        synchronized (this.f4754c) {
            this.e = true;
            this.f4753a.removeCallbacks(this.f4755f);
            this.b.reset();
        }
    }
}
