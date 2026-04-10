package Na;

import A.ThreadFactoryC0575i3;
import android.os.Looper;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5733a = new Object();
    public volatile boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f5734c;
    public Looper d;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f5735a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(String str) {
            this.f5735a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Thread.currentThread().setName(this.f5735a);
            Looper.prepare();
            b.this.d = Looper.myLooper();
            synchronized (b.this.f5733a) {
                b.this.b = true;
                b.this.f5733a.notifyAll();
            }
            Looper.loop();
            synchronized (b.this.f5733a) {
                b.this.b = false;
            }
        }
    }

    public b(String str) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0575i3("BackgroundWorker", 5));
        this.f5734c = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.execute(new a(str));
    }

    @JacocoForceIgnore
    public final void a() {
        synchronized (this.f5733a) {
            while (!this.b) {
                try {
                    this.f5733a.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
    }
}
