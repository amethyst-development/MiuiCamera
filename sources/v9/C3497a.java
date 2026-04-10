package v9;

import Bg.l;
import com.android.camera.log.Log;
import io.reactivex.Scheduler;
import java.util.LinkedList;

/* JADX INFO: renamed from: v9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3497a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29146a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f29147c = 0;
    public volatile int b = 0;
    public final LinkedList d = new LinkedList();

    /* JADX INFO: renamed from: v9.a$a, reason: collision with other inner class name */
    public static class C0416a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Runnable f29148a;
        public Runnable b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Scheduler f29149c;
    }

    public C3497a(long j10) {
        this.f29146a = j10;
    }

    public final synchronized void a(Runnable runnable, Runnable runnable2, Scheduler scheduler) {
        try {
            if (this.b == 1) {
                if (scheduler != null) {
                    l.u(scheduler, runnable);
                } else {
                    runnable.run();
                }
            } else if (this.b != 2) {
                LinkedList linkedList = this.d;
                C0416a c0416a = new C0416a();
                c0416a.f29148a = runnable;
                c0416a.b = runnable2;
                c0416a.f29149c = scheduler;
                linkedList.add(c0416a);
            } else if (runnable2 != null) {
                if (scheduler != null) {
                    l.u(scheduler, runnable2);
                } else {
                    runnable2.run();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized int b() {
        return this.f29147c;
    }

    public final synchronized void c(long j10) {
        try {
            if (j10 != this.f29146a) {
                Log.e("ButtonStatus", "!!!error notifyButtonCancel: up time does not match down time", new Object[0]);
            }
            Log.d("ButtonStatus", "notifyButtonCancel: E", new Object[0]);
            this.b = 2;
            for (C0416a c0416a : this.d) {
                Scheduler scheduler = c0416a.f29149c;
                if (scheduler != null) {
                    Runnable runnable = c0416a.b;
                    if (runnable != null) {
                        l.u(scheduler, runnable);
                    }
                } else {
                    Runnable runnable2 = c0416a.b;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }
            this.d.clear();
            Log.d("ButtonStatus", "notifyButtonCancel: X", new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void d(long j10) {
        try {
            if (j10 != this.f29146a) {
                Log.e("ButtonStatus", "!!!error notifyButtonUp: up time does not match down time", new Object[0]);
            }
            Log.d("ButtonStatus", "notifyButtonUp: E", new Object[0]);
            this.b = 1;
            for (C0416a c0416a : this.d) {
                Scheduler scheduler = c0416a.f29149c;
                if (scheduler != null) {
                    Runnable runnable = c0416a.f29148a;
                    if (runnable != null) {
                        l.u(scheduler, runnable);
                    }
                } else {
                    Runnable runnable2 = c0416a.f29148a;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }
            this.d.clear();
            Log.d("ButtonStatus", "notifyButtonUp: X", new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
