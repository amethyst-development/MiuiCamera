package D4;

import A.RunnableC0648x2;
import We.s;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Scheduler;
import java.util.LinkedHashMap;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f1850a = new LinkedHashMap();
    public static int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f1851c;
    public static int d;
    public static long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f1852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f1853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f1854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f1855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f1856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f1857k;

    public static void a(InterfaceC2906a interfaceC2906a) {
        Scheduler sCameraWorkScheduler = CameraSchedulers.sCameraWorkScheduler;
        kotlin.jvm.internal.l.e(sCameraWorkScheduler, "sCameraWorkScheduler");
        Bg.l.u(sCameraWorkScheduler, new RunnableC0648x2(interfaceC2906a, 2));
    }

    public static final void b(final String str) {
        LinkedHashMap linkedHashMap = f1850a;
        Long l8 = (Long) linkedHashMap.get(str);
        if (l8 != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - l8.longValue();
            linkedHashMap.remove(str);
            a(new InterfaceC2906a() { // from class: D4.b
                @Override // lf.InterfaceC2906a
                public final Object invoke() {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_camera_performance";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.a(new a(str, Long.valueOf(jCurrentTimeMillis)));
                    iVar.d();
                    return s.f9920a;
                }
            });
        }
    }
}
