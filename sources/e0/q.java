package e0;

import A.C0644w3;
import A.O;
import P5.C0996g;
import Q1.d;
import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.mlkit.common.MlKitException;
import d6.C2215h;
import d6.J;
import d6.K;
import defpackage.C0491;
import e6.x;
import i0.C2742b;
import j6.C2797b;
import java.util.HashMap;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class q extends T9.b<q, Integer> {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f21562y = new a(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f21564i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f21565j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21566k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap<String, Boolean> f21567l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f21568m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Float f21569n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f21570o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f21571p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f21572q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f21573r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f21574s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f21575t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public x f21576u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f21577v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f21578w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f21579x;

    public class a extends A5.a {
        /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
        @Override // A5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c() {
            C0996g c0996gO;
            int iX = F3.f.T().x();
            if (iX != -1 && (c0996gO = F3.f.T().O(iX)) != null) {
                if (c0996gO.f7382s3 == null) {
                    J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21060k2;
                    if (c0996gO.B0(j10.b())) {
                        Byte b = (Byte) K.g(c0996gO.d, j10, 47806);
                        if (b != null) {
                            boolean z4 = b.byteValue() == 1;
                            c0996gO.f7382s3 = Boolean.valueOf(z4);
                        }
                    } else {
                        c0996gO.f7382s3 = Boolean.FALSE;
                    }
                }
                return Boolean.valueOf(c0996gO.f7382s3.booleanValue());
            }
            return Boolean.FALSE;
        }
    }

    public q(C2742b c2742b) {
        super(c2742b);
        this.f21563h = false;
        this.f21566k = -1;
        this.f21569n = null;
        this.f21570o = "5";
        this.f21571p = true;
        this.f21573r = 0;
        this.f21574s = -1;
        this.f21575t = null;
        this.f21567l = new HashMap<>(4);
        this.f21564i = new i(this);
        this.f21565j = new g(this);
    }

    public static int D(int i10) {
        return (i10 == 2 || i10 == 6) ? 162 : 163;
    }

    public static int E() {
        if (C2797b.f22963F > 0) {
            return 0;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3594c.f29859c ? 0 : 1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v24, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Object[] */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0136 A[FALL_THROUGH, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A(int i10) {
        int iA;
        Q1.e.c().f7980a.getClass();
        if ((C3594c.c() && ((iA = d.c.a()) == 6 || iA == 0 || iA == 1)) == false && !C3294f.w() && i10 != 164) {
            if (i10 == 169) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.w3()) {
                    return Integer.parseInt(l("pref_camera_id_key", String.valueOf(0)));
                }
            } else if (i10 != 180 && i10 != 182) {
                if (i10 != 184) {
                    if (i10 != 191 && i10 != 214 && i10 != 229 && i10 != 166 && i10 != 167) {
                        if (i10 == 175) {
                            boolean z7 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.e.getClass();
                            return 0;
                        }
                        if (i10 != 176) {
                            switch (i10) {
                                case 171:
                                    boolean z10 = C3593b.f29847h;
                                    C0491 c0491 = C3593b.C0436b.f29857a.e;
                                    c0491.getClass();
                                    if (c0491.U4()) {
                                        return Integer.parseInt(l("pref_camera_id_key", String.valueOf(0)));
                                    }
                                    return 0;
                                case 172:
                                    boolean z11 = C3593b.f29847h;
                                    if (C3593b.C0436b.f29857a.e.T() != 0) {
                                        return Integer.parseInt(l("pref_camera_id_key", String.valueOf(0)));
                                    }
                                    return 0;
                                case 173:
                                    boolean z12 = C3593b.f29847h;
                                    C3593b c3593b = C3593b.C0436b.f29857a;
                                    if (c3593b.e.g6() || c3593b.e.h6()) {
                                        return Integer.parseInt(l("pref_camera_id_key", String.valueOf(0)));
                                    }
                                    return 0;
                                default:
                                    switch (i10) {
                                        default:
                                            switch (i10) {
                                                case 203:
                                                    break;
                                                case 204:
                                                    break;
                                                case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                                    boolean z13 = C3593b.f29847h;
                                                    C3593b.C0436b.f29857a.H();
                                                    return Integer.parseInt(l("pref_camera_id_key", String.valueOf(0)));
                                                default:
                                                    switch (i10) {
                                                        default:
                                                            switch (i10) {
                                                                case 224:
                                                                    break;
                                                                case 225:
                                                                case 226:
                                                                    break;
                                                                case 227:
                                                                    boolean z14 = C3593b.f29847h;
                                                                    C3593b.C0436b.f29857a.e.getClass();
                                                                    return 0;
                                                                default:
                                                                    return Integer.parseInt(l("pref_camera_id_key", String.valueOf(0)));
                                                            }
                                                        case 209:
                                                        case 210:
                                                        case 211:
                                                            return 0;
                                                    }
                                                    break;
                                            }
                                        case 186:
                                        case 187:
                                        case 188:
                                            break;
                                    }
                                    break;
                            }
                        }
                        return 1;
                    }
                }
                boolean z15 = Z.a.g().f20615r;
                boolean z16 = C3593b.f29847h;
                return (C3593b.C0436b.f29857a.E0() && z15) ? this.f21571p ? 1 : 0 : Integer.parseInt(l("pref_camera_id_key", String.valueOf(0)));
            }
        }
        return 0;
    }

    @JacocoForceIgnore
    public final int B(int i10) {
        int i11 = i(C0644w3.i("pref_camera_mode_key_intent_", i10), D(i10));
        if (i11 == 165) {
            f();
            o(163, "pref_camera_mode_key_intent_" + i10);
            b();
            return 163;
        }
        if (i11 != 164) {
            return i11;
        }
        f();
        o(180, "pref_camera_mode_key_intent_" + i10);
        b();
        return 180;
    }

    @JacocoForceIgnore
    public final int C(int i10, int i11, int i12, boolean z4) {
        if (i10 != 185) {
            if (i10 == 169) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.h1();
            }
            if (i10 == 172) {
                boolean z10 = C3593b.f29847h;
                C3593b.C0436b.f29857a.b1(i12);
            }
        } else {
            i10 = i11;
        }
        int i13 = i10 | ((this.f21573r + 2) << 8) | (i12 << 12);
        if (this.f21572q) {
            i13 |= 65536;
        }
        return z4 ? i13 | 16384 : i13;
    }

    public final int F() {
        if (this.f21566k == Integer.MIN_VALUE) {
            this.f21566k = z();
        }
        return this.f21566k;
    }

    @NonNull
    public final String G() {
        int i10 = this.f21573r;
        if (i10 != 0) {
            i10 = 1;
        }
        return C0644w3.i("pref_camera_open_time_", i10);
    }

    public final boolean H() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return jCurrentTimeMillis - j(G(), jCurrentTimeMillis) > 30000 || this.f21567l.get(G()) == null;
    }

    public final boolean I() {
        return z() == 0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFacePossEnable", type = 2)
    public final boolean J() {
        return g("face_beauty_anim_played", false);
    }

    public final boolean K() {
        return z() == 1;
    }

    public final boolean L() {
        return this.f21573r == 9;
    }

    public final boolean M() {
        return !O();
    }

    public final boolean N() {
        return this.f21573r == 5;
    }

    public final boolean O() {
        int i10 = this.f21573r;
        return i10 == 0 || i10 == 6 || i10 == 7 || i10 == 8;
    }

    @JacocoIgnore(ignore = false, key = "supportFrontOrBackSuperNightAlgoUp", type = 0)
    public final boolean P() {
        if (K()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
        }
        if (Q()) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.I1()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    @JacocoIgnore(ignore = false, key = "supportFrontOrBackSuperNightAlgoUp", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q() {
        if (B(this.f21573r) != 173) {
            return false;
        }
        int iZ = z();
        if (iZ == 1) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.h6()) {
                if (iZ != 0) {
                    return false;
                }
                boolean z7 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.V5()) {
                    return false;
                }
            }
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "supportBackSuperNightHalfAlgoUp", type = 0)
    public final boolean R() {
        if (B(this.f21573r) != 173 || z() != 0) {
            return false;
        }
        if (((Boolean) f21562y.d()).booleanValue()) {
            return true;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return false;
    }

    public final boolean S() {
        Boolean bool = this.f21567l.get(G());
        return bool == null || bool.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public final boolean T() {
        return this.f21573r == 6;
    }

    public final boolean U() {
        return this.f21573r == 8;
    }

    public final void V() {
        if (j("open_camera_fail_key", 0L) > 0) {
            return;
        }
        this.f21567l.put(G(), Boolean.FALSE);
        f();
        p(System.currentTimeMillis(), G());
        b();
    }

    public final void W(int i10) {
        this.f21566k = A(B(this.f21573r));
        f();
        q("pref_camera_id_key", String.valueOf(i10));
        b();
        Log.d("DataItemGlobal", O.c(new StringBuilder("setCameraId: mLastCameraId = "), this.f21566k, i10, ", cameraId = "), new Object[0]);
    }

    public final void X(int i10) {
        this.f21566k = A(B(this.f21573r));
        q("pref_camera_id_key", String.valueOf(i10));
        Log.d("DataItemGlobal", O.c(new StringBuilder("setCameraIdTransient: mLastCameraId = "), this.f21566k, i10, ", cameraId = "), new Object[0]);
    }

    public final void Y(int i10) {
        if (i10 == 255) {
            Log.d("DataItemGlobal", "skip setCurrentMode, mode is edit.", new Object[0]);
            return;
        }
        f();
        o(i10, "pref_camera_mode_key_intent_" + this.f21573r);
        b();
    }

    public final void Z(boolean z4) {
        f();
        m("live_master_remind_record", z4);
        b();
    }

    @Override // W9.a.b
    public final String a() {
        return "camera_settings_global";
    }

    @Override // W9.a.b
    public final boolean isTransient() {
        return false;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // T9.b
    public final q u() {
        return this;
    }

    public final int z() {
        return A(B(this.f21573r));
    }
}
