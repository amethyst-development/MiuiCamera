package rc;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: renamed from: rc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC3235a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f27951a;
    public boolean b;

    public RunnableC3235a(Runnable runnable) {
        this.f27951a = runnable;
    }

    public final boolean a(Handler handler, long j10) {
        if (handler.getLooper() == Looper.myLooper()) {
            this.f27951a.run();
            return true;
        }
        if (!handler.post(this)) {
            return false;
        }
        synchronized (this) {
            if (j10 <= 0) {
                while (!this.b) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                return true;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() + j10;
            while (!this.b) {
                long jUptimeMillis2 = jUptimeMillis - SystemClock.uptimeMillis();
                if (jUptimeMillis2 <= 0) {
                    return false;
                }
                try {
                    wait(jUptimeMillis2);
                } catch (InterruptedException unused2) {
                }
            }
            return true;
        }
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f27951a.run();
            synchronized (this) {
                this.b = true;
                notifyAll();
            }
        } catch (Throwable th2) {
            synchronized (this) {
                this.b = true;
                notifyAll();
                throw th2;
            }
        }
    }
}
