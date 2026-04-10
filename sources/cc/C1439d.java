package cc;

import A.O;
import cc.C1439d;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import j6.C2797b;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: cc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1439d implements InterfaceC1436a {
    public static volatile C1439d e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f11763a;
    public Ti.a b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11764c;
    public InterfaceC1436a d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: cc.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11765a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ a[] f11766c;

        static {
            a aVar = new a("OPTICALZOOM", 0);
            f11765a = aVar;
            a aVar2 = new a("LOWPOWERANDLOWTEMP", 1);
            b = aVar2;
            f11766c = new a[]{aVar, aVar2};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f11766c.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: cc.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11767a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f11768c;
        public static final b d;
        public static final b e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f11769f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f11770g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f11771h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f11772i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f11773j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final b f11774k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f11775l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final b f11776m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final b f11777n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final b f11778o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f11779p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f11780q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f11781r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final /* synthetic */ b[] f11782s;

        static {
            b bVar = new b("SNAPCLICK", 0);
            f11767a = bVar;
            b bVar2 = new b("DELAYSNAPCLICK", 1);
            b = bVar2;
            b bVar3 = new b("ZOOMNORMAL", 2);
            f11768c = bVar3;
            b bVar4 = new b("ZOOMPANELPOP", 3);
            d = bVar4;
            b bVar5 = new b("MODESWITCH", 4);
            e = bVar5;
            b bVar6 = new b("EDITMODELIST", 5);
            f11769f = bVar6;
            b bVar7 = new b("EVCHANGE", 6);
            f11770g = bVar7;
            b bVar8 = new b("BURSTCAPTURE", 7);
            f11771h = bVar8;
            b bVar9 = new b("BOKEHADJUST", 8);
            f11772i = bVar9;
            b bVar10 = new b("SWITCHCAMERA", 9);
            f11773j = bVar10;
            b bVar11 = new b("IMAGEPRINT", 10);
            f11774k = bVar11;
            b bVar12 = new b("SWITCHFILTER", 11);
            f11775l = bVar12;
            b bVar13 = new b("ZOOMLIGHTMM", 12);
            f11776m = bVar13;
            b bVar14 = new b("ZOOMNORMALMM", 13);
            f11777n = bVar14;
            b bVar15 = new b("SCALELIGHTMM", 14);
            f11778o = bVar15;
            b bVar16 = new b("SCALENORMALMM", 15);
            f11779p = bVar16;
            b bVar17 = new b("COLOR_PICKER", 16);
            f11780q = bVar17;
            b bVar18 = new b("TOP_EDITOR_LONG_CLICK_ENTER", 17);
            f11781r = bVar18;
            f11782s = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, bVar15, bVar16, bVar17, bVar18};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f11782s.clone();
        }
    }

    public C1439d() {
        String str = C2797b.f22980X;
        if (str == null || str.isEmpty()) {
            return;
        }
        String[] strArrSplit = str.trim().split("\\s*,\\s*");
        this.f11763a = new float[3];
        for (int i10 = 0; i10 < Math.min(3, strArrSplit.length); i10++) {
            try {
                this.f11763a[i10] = Float.parseFloat(strArrSplit[i10]);
            } catch (NumberFormatException e2) {
                this.f11763a = new float[3];
                Log.e("VibratorContext", "parseStrengthForDebug: ", e2);
                return;
            }
        }
        Log.d("VibratorContext", O.d(new StringBuilder("parseStrengthForDebug: "), this.f11763a), new Object[0]);
    }

    public static C1439d f() {
        if (e == null) {
            synchronized (C1439d.class) {
                try {
                    if (e == null) {
                        e = new C1439d();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    @Override // cc.InterfaceC1436a
    public final void a() {
        Log.d("VibratorContext", "performModeSwitch", new Object[0]);
        if (g()) {
            o(b.e);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void b() {
        if (g()) {
            o(b.f11772i);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void c() {
        Log.d("VibratorContext", "performEditModeList", new Object[0]);
        if (g()) {
            o(b.f11769f);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void d() {
        Log.d("VibratorContext", "performSelectZoomLightMM", new Object[0]);
        if (g()) {
            o(b.f11776m);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void e() {
        if (g()) {
            o(b.f11781r);
        }
    }

    public final boolean g() {
        return this.d != null;
    }

    @Override // cc.InterfaceC1436a
    public final void h() {
        if (g()) {
            o(b.f11778o);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void i() {
        if (g()) {
            o(b.f11780q);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void j() {
        if (g()) {
            o(b.f11770g);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void k() {
        if (g()) {
            o(b.f11768c);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void l() {
        Log.d("VibratorContext", "performSwitchFilter", new Object[0]);
        if (g()) {
            o(b.f11775l);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void m() {
        if (g()) {
            o(b.f11771h);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void n() {
        Log.d("VibratorContext", "performSelectZoomNormalMM", new Object[0]);
        if (g()) {
            o(b.f11777n);
        }
    }

    public final void o(final b bVar) {
        Log.d("VibratorContext", "processVibratorAction " + bVar, new Object[0]);
        Observable.just(bVar).delay(bVar == b.b ? 75 : 0, TimeUnit.MILLISECONDS).subscribeOn(CameraSchedulers.sCameraWorkScheduler).subscribe(new Consumer() { // from class: cc.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C1439d.b bVar2 = (C1439d.b) obj;
                C1439d c1439d = this.f11762a;
                c1439d.getClass();
                Log.d("VibratorContext", "handle action type: " + bVar2, new Object[0]);
                switch (bVar2.ordinal()) {
                    case 0:
                    case 1:
                        c1439d.d.r();
                        break;
                    case 2:
                        c1439d.d.k();
                        break;
                    case 3:
                        c1439d.d.s();
                        break;
                    case 4:
                        c1439d.d.a();
                        break;
                    case 5:
                        c1439d.d.c();
                        break;
                    case 6:
                        c1439d.d.j();
                        break;
                    case 7:
                        c1439d.d.m();
                        break;
                    case 8:
                        c1439d.d.b();
                        break;
                    case 9:
                        c1439d.d.p();
                        break;
                    case 10:
                        c1439d.d.v();
                        break;
                    case 11:
                        c1439d.d.l();
                        break;
                    case 12:
                        c1439d.d.d();
                        break;
                    case 13:
                        c1439d.d.n();
                        break;
                    case 14:
                        c1439d.d.h();
                        break;
                    case 15:
                        c1439d.d.w();
                        break;
                    case 16:
                        c1439d.d.i();
                        break;
                    case 17:
                        c1439d.d.e();
                        break;
                    default:
                        Log.e("VibratorContext", "has no this vibrator type" + bVar, new Object[0]);
                        break;
                }
            }
        });
    }

    @Override // cc.InterfaceC1436a
    public final void p() {
        Log.d("VibratorContext", "performSwitchCamera", new Object[0]);
        if (g()) {
            o(b.f11773j);
        }
    }

    @Override // cc.InterfaceC1436a
    @JacocoIgnore(ignore = false, key = "supportSnapClickHapticFeedback", type = 0)
    public final void r() {
        Log.d("VibratorContext", "performSnapClick", new Object[0]);
        if (this.f11764c && g()) {
            o(b.f11767a);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void s() {
        if (g()) {
            o(b.d);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void v() {
        Log.d("VibratorContext", "performImagePrint", new Object[0]);
        if (g()) {
            o(b.f11774k);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void w() {
        if (g()) {
            o(b.f11779p);
        }
    }
}
