package W7;

import We.n;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f9845a = TimeUnit.SECONDS.toMillis(20);
    public static final n b = Ag.a.w(a.f9847a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f9846c = Ag.a.w(C0128b.f9848a);

    public static final class a extends Lambda implements InterfaceC2906a<ThreadPoolExecutor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9847a = new a(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final ThreadPoolExecutor invoke() {
            int iMin = Math.min(4, Runtime.getRuntime().availableProcessors());
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iMin, iMin, b.f9845a, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new W7.a());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return threadPoolExecutor;
        }
    }

    /* JADX INFO: renamed from: W7.b$b, reason: collision with other inner class name */
    public static final class C0128b extends Lambda implements InterfaceC2906a<ScheduledExecutorService> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0128b f9848a = new C0128b(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final ScheduledExecutorService invoke() {
            return Executors.newScheduledThreadPool(0, new c());
        }
    }
}
