package m7;

import android.os.Handler;
import com.hannto.laser.HanntoError;
import java.util.Iterator;
import java.util.concurrent.Executor;
import m7.C2964d;
import m7.C2965e;

/* JADX INFO: renamed from: m7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2961a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorC0338a f24103a;

    /* JADX INFO: renamed from: m7.a$a, reason: collision with other inner class name */
    public class ExecutorC0338a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Handler f24104a;

        public ExecutorC0338a(Handler handler) {
            this.f24104a = handler;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f24104a.post(runnable);
        }
    }

    /* JADX INFO: renamed from: m7.a$b */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2963c f24105a;
        public final C2965e b;

        public b(AbstractC2963c abstractC2963c, C2965e c2965e) {
            this.f24105a = abstractC2963c;
            this.b = c2965e;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C2965e.a aVar;
            synchronized (this.f24105a.b) {
            }
            C2965e c2965e = this.b;
            HanntoError hanntoError = c2965e.b;
            if (hanntoError == null) {
                this.f24105a.b(c2965e.f24116a);
            } else {
                AbstractC2963c abstractC2963c = this.f24105a;
                synchronized (abstractC2963c.b) {
                    aVar = abstractC2963c.f24109c;
                }
                aVar.a(hanntoError);
            }
            this.b.getClass();
            AbstractC2963c abstractC2963c2 = this.f24105a;
            C2964d c2964d = abstractC2963c2.e;
            if (c2964d != null) {
                synchronized (c2964d.b) {
                    c2964d.b.remove(abstractC2963c2);
                }
                synchronized (c2964d.f24115g) {
                    try {
                        Iterator it = c2964d.f24115g.iterator();
                        while (it.hasNext()) {
                            ((C2964d.a) it.next()).a();
                        }
                    } finally {
                    }
                }
            }
        }
    }

    public C2961a(Handler handler) {
        this.f24103a = new ExecutorC0338a(handler);
    }
}
