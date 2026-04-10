package z5;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;

/* JADX INFO: renamed from: z5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class HandlerThreadC3739a extends HandlerThread {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f30557c = u5.a.f28738a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f30558a;
    public final Object b;

    /* JADX INFO: renamed from: z5.a$a, reason: collision with other inner class name */
    public class RunnableC0458a implements Runnable {
        public RunnableC0458a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (HandlerThreadC3739a.this.b) {
                HandlerThreadC3739a.this.b.notifyAll();
            }
        }
    }

    public HandlerThreadC3739a(String str) {
        super(str);
        this.b = new Object();
    }

    public final void a(Runnable runnable) {
        boolean zPost = this.f30558a.post(runnable);
        if (f30557c) {
            Log.v("a", "post, successfullyAddedToQueue " + zPost);
        }
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        if (f30557c) {
            Log.v("a", "onLooperPrepared " + this);
        }
        Handler handler = new Handler();
        this.f30558a = handler;
        handler.post(new RunnableC0458a());
    }
}
