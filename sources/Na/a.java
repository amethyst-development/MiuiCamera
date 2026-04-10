package Na;

import Ka.b;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f5730a;
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: Na.a$a, reason: collision with other inner class name */
    public class RunnableC0078a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b.a f5731a;

        public RunnableC0078a(b.a aVar) {
            this.f5731a = aVar;
        }

        @Override // java.lang.Runnable
        @JacocoForceIgnore
        public final void run() throws Throwable {
            synchronized (a.this.b) {
                try {
                    if (!a.this.b.remove(this)) {
                        Log.d("BackgroundTaskScheduler", "This task does not exist in task list.", new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f5731a.run();
        }
    }

    public static abstract class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f5732a = new AtomicBoolean();

        public final boolean a() {
            return this.f5732a.get();
        }
    }

    public a(ExecutorService executorService) {
        this.f5730a = executorService;
    }

    @JacocoForceIgnore
    public final void a() {
        synchronized (this.b) {
            try {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((RunnableC0078a) it.next()).f5731a.f5732a.set(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
