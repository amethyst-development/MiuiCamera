package z9;

import A.RunnableC0532a0;
import D7.b;
import G7.g;
import H9.c;
import P9.B;
import We.n;
import We.s;
import android.app.Application;
import android.content.Context;
import com.android.camera.log.Log;
import com.miui.camerainfra.debug.DebugProvider;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3766a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3766a f30664a;
    public static final AtomicBoolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CopyOnWriteArraySet<V7.a> f30665c;
    public static final n d;
    public static final n e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0461a f30666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f30667g;

    /* JADX INFO: renamed from: z9.a$a, reason: collision with other inner class name */
    public static final class C0461a implements S7.a {
        @Override // S7.a
        public final void a(String msg, int i10, Throwable th2) {
            l.f(msg, "msg");
            Log.d("CameraCloudConfig", msg, th2);
        }

        @Override // S7.a
        public final void b(int i10, String msg) {
            l.f(msg, "msg");
            Log.d("CameraCloudConfig", msg, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: z9.a$b */
    public static final class b implements V7.a {
        @Override // V7.a
        public final void a(String moduleKey, String str) {
            l.f(moduleKey, "moduleKey");
            Log.i("CameraCloudConfig", "CloudConfigInfo: ".concat(str), new Object[0]);
            Iterator<V7.a> it = C3766a.f30665c.iterator();
            while (it.hasNext()) {
                it.next().a(moduleKey, str);
            }
        }
    }

    static {
        Ec.a.l("\uf483\uf4a1\uf4ad\uf4a5\uf4b2\uf4a1\uf483\uf4ac\uf4af\uf4b5\uf4a4\uf483\uf4af\uf4ae\uf4a6\uf4a9\uf4a7");
        f30664a = new C3766a();
        b = new AtomicBoolean(false);
        f30665c = new CopyOnWriteArraySet<>();
        d = Ag.a.w(new F9.a(5));
        e = Ag.a.w(new c(6));
        f30666f = new C0461a();
        f30667g = new b();
    }

    public static final void a(Context context) {
        l.f(context, B.g(-1898253120, "\uf4a3\uf4af\uf4ae\uf4b4\uf4a5\uf4b8\uf4b4"));
        if (!com.xiaomi.camera.cta.requester.c.c()) {
            Log.w(B.g(-1898253120, "\uf483\uf4a1\uf4ad\uf4a5\uf4b2\uf4a1\uf483\uf4ac\uf4af\uf4b5\uf4a4\uf483\uf4af\uf4ae\uf4a6\uf4a9\uf4a7"), B.g(-1898253120, "\uf494\uf4a8\uf4a5\uf4e0\uf483\uf4ac\uf4af\uf4b5\uf4a4\uf483\uf4af\uf4ae\uf4a6\uf4a9\uf4a7\uf4e0\uf4a9\uf4ae\uf4a9\uf4b4\uf4a9\uf4a1\uf4ac\uf4a9\uf4ba\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf4e0\uf4a4\uf4a5\uf4b0\uf4a5\uf4ae\uf4a4\uf4b3\uf4e0\uf4af\uf4ae\uf4e0\uf483\uf494\uf481\uf4e0\uf4a1\uf4b5\uf4b4\uf4a8\uf4af\uf4b2\uf4a9\uf4ba\uf4a1\uf4b4\uf4a9\uf4af\uf4ae\uf4ee"), new Object[0]);
            return;
        }
        if (b.getAndSet(true)) {
            return;
        }
        b.C0019b.a aVar = new b.C0019b.a();
        f30664a.getClass();
        aVar.b = b();
        String packageName = context.getPackageName();
        l.e(packageName, B.g(-1898253120, "\uf4a7\uf4a5\uf4b4\uf490\uf4a1\uf4a3\uf4ab\uf4a1\uf4a7\uf4a5\uf48e\uf4a1\uf4ad\uf4a5\uf4e8\uf4ee\uf4ee\uf4ee\uf4e9"));
        aVar.f1885a = packageName;
        C0461a logger = f30666f;
        l.f(logger, "logger");
        aVar.f1886c = logger;
        String str = aVar.f1885a;
        l.c(str);
        boolean z4 = aVar.b;
        C0461a c0461a = aVar.f1886c;
        b.C0019b c0019b = new b.C0019b(str, z4, c0461a);
        b bVar = f30667g;
        Ti.b bVar2 = D7.b.f1877a;
        if (bVar != null) {
            D7.b.f1879f = bVar;
        }
        AtomicBoolean atomicBoolean = D7.b.d;
        boolean z7 = atomicBoolean.get();
        Ti.b bVar3 = D7.b.f1877a;
        if (!z7) {
            Context applicationContext = context.getApplicationContext();
            l.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            D7.b.f1880g = new b.a((Application) applicationContext, str, z4);
            S7.a aVar2 = c0461a;
            if (c0461a == null) {
                aVar2 = bVar3;
            }
            D7.b.f1878c = aVar2;
            D7.c.b = context;
            LinkedHashMap linkedHashMap = DebugProvider.f18081a;
            R7.a aVar3 = new R7.a();
            aVar3.attachInterface(aVar3, "com.miui.camerainfra.debug.sdk.IDebugCloudConfigInterface");
            DebugProvider.f18081a.put("cloudConfigService", aVar3);
            S7.a aVar4 = g.f3076a;
            D7.g gVar = new D7.g();
            D7.b.e = gVar;
            Object value = W7.b.f9846c.getValue();
            l.e(value, "<get-scheduledExecutor>(...)");
            ((ScheduledExecutorService) value).schedule(new RunnableC0532a0(gVar, c0019b, context), 500L, TimeUnit.MILLISECONDS);
            atomicBoolean.compareAndSet(false, true);
        } else if (c0461a == null) {
            bVar3.b(3, "CloudConfig already been initialized");
            s sVar = s.f9920a;
        }
        Log.w(B.g(-1898253120, "\uf483\uf4a1\uf4ad\uf4a5\uf4b2\uf4a1\uf483\uf4ac\uf4af\uf4b5\uf4a4\uf483\uf4af\uf4ae\uf4a6\uf4a9\uf4a7"), B.g(-1898253120, "\uf4a3\uf4ac\uf4af\uf4b5\uf4a4\uf483\uf4af\uf4ae\uf4a6\uf4a9\uf4a7\uf4e0\uf4a9\uf4ae\uf4a9\uf4b4\uf4a9\uf4a1\uf4ac\uf4a9\uf4ba\uf4a5\uf4a4\uf4ee"), new Object[0]);
    }

    public static boolean b() {
        return ((Boolean) d.getValue()).booleanValue();
    }
}
