package C3;

import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CaptureResult;
import android.util.Log;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;
import com.android.camera.module.LongExposureModule;
import defpackage.C0491;
import java.lang.ref.WeakReference;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class I extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static boolean f1348A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static boolean f1349B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final boolean f1350s = Log.isLoggable("FunctionParseAsdScene", 3);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1351t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f1352u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f1353v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f1354w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f1355x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f1356y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f1357z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f1359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Float f1360i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1361j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1362k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1363l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0996g f1364m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1365n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1366o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1367p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1368q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final WeakReference<com.android.camera.module.F> f1369r;

    static {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        int iE = Wb.f.e("aec_lux_last_light", 0);
        C0491 c0491 = c3593b.e;
        if (iE == 0) {
            iE = c0491.w();
        }
        f1351t = iE;
        int iE2 = Wb.f.e("aec_lux_height_light", 0);
        if (iE2 == 0) {
            iE2 = c0491.v();
        }
        f1352u = iE2;
        int iE3 = Wb.f.e("aec_lux_halo_light", 0);
        if (iE3 == 0) {
            iE3 = c0491.u();
        }
        f1353v = iE3;
        int iE4 = Wb.f.e("aec_lux_last_light", 0);
        if (iE4 == 0) {
            c0491.getClass();
            iE4 = 350;
        }
        f1354w = iE4;
        int iE5 = Wb.f.e("aec_lux_height_light", 0);
        if (iE5 == 0) {
            c0491.getClass();
            iE5 = 300;
        }
        f1355x = iE5;
        int iE6 = Wb.f.e("aec_lux_halo_light", 0);
        if (iE6 == 0) {
            c0491.getClass();
            iE6 = CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        }
        f1356y = iE6;
        if (!c0491.p3()) {
            iE = -2000;
        } else if (C3290b.Y()) {
            iE = iE4;
        }
        f1357z = iE;
    }

    public I(com.android.camera.module.F f10) {
        this.f1369r = new WeakReference<>(f10);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x025e  */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean zV;
        float fL0;
        int iT;
        int i10;
        int i11;
        int i12;
        BaseModule baseModule = this.f1067a;
        AbstractC0984a abstractC0984aR = baseModule != null ? baseModule.getCameraManager().r() : null;
        int i13 = 0;
        if (abstractC0984aR != null) {
            zV = abstractC0984aR.V(this.f1067a.getCameraManager().N().f6521a.f6684h0, Integer.valueOf(this.f1358g));
        } else {
            this.f1365n = false;
            zV = false;
        }
        int i14 = -3;
        if ((this.f1067a.getModuleIndex() == 171 && !this.f1366o) || this.f1067a.getModuleIndex() == 184 || this.f1067a.getModuleIndex() == 203 || this.f1365n) {
            boolean z4 = this.f1365n;
            if (C0998h.E2(this.f1364m)) {
                fL0 = -1800.0f;
            } else {
                int i15 = com.android.camera.module.L.f15593a;
                fL0 = (i15 == 184 || i15 == 203) ? C3593b.C0436b.f29857a.e.l0() : 450.0f;
            }
            this.f1362k = fL0;
            boolean z7 = f1350s;
            if (z4) {
                float f10 = this.f1361j;
                float fFloatValue = this.f1360i.floatValue();
                boolean zE2 = C0998h.E2(this.f1364m);
                int i16 = f1353v;
                int i17 = f1356y;
                int i18 = f1352u;
                int i19 = f1355x;
                if (zE2) {
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.e.p3()) {
                        if (C3290b.Y()) {
                            i18 = i19;
                        }
                        this.f1362k = i18;
                    }
                    int i20 = f1357z;
                    if (z7) {
                        com.android.camera.log.Log.d("FunctionParseAsdScene", "<front facing>realBV:" + f10 + ",REAL_BV_LAST_LIGHT:" + i20 + ",low_light_value:" + this.f1362k + ",mIsFlashRetain:" + f1348A, new Object[0]);
                    }
                    iT = (!f1348A || f10 >= this.f1362k) ? 0 : t();
                    if (f10 < i20) {
                        f1348A = true;
                        iT |= t();
                    }
                    boolean z10 = f1349B;
                    if (z10 && f10 < this.f1362k) {
                        iT |= 2;
                    }
                    if (!z10 && c3593b.e.p3()) {
                        if (C3290b.Y()) {
                            i16 = i17;
                        }
                        if (f10 < i16) {
                            f1349B = true;
                            this.f1363l = 1;
                            iT |= 2;
                        }
                    }
                    i10 = this.f1363l;
                    if (i10 < 12) {
                        this.f1363l = i10 + 1;
                    }
                    if ((iT & 2) != 0 || (i12 = this.f1363l) <= 1 || i12 >= 4) {
                        if (iT == 0 && 4 < (i11 = this.f1363l) && i11 < 12) {
                            iT |= 2;
                        }
                        if (iT == 1) {
                            i14 = 9;
                        } else if (iT == 2) {
                            i14 = 10;
                        } else if (iT == 3) {
                            i14 = 11;
                        } else if (iT != 4) {
                            this.f1363l = 0;
                            f1348A = false;
                            f1349B = false;
                            i14 = -1;
                        }
                    }
                    i13 = i14;
                } else {
                    if (C3290b.Y()) {
                        i18 = i19;
                    }
                    this.f1362k = i18;
                    int i21 = f1351t;
                    if (z7) {
                        com.android.camera.log.Log.d("FunctionParseAsdScene", "<front facing>aecLux:" + fFloatValue + ",AEC_LUX_LAST_LIGHT:" + i21 + ",low_light_value:" + this.f1362k + ",mIsFlashRetain:" + f1348A, new Object[0]);
                    }
                    iT = (!f1348A || fFloatValue <= this.f1362k) ? 0 : t();
                    if (f1349B && fFloatValue > this.f1362k) {
                        iT |= 2;
                    }
                    if (C3290b.Y()) {
                        i21 = f1354w;
                    }
                    if (fFloatValue > i21) {
                        f1348A = true;
                        iT = t() | iT;
                    }
                    if (!f1349B && C3593b.C0436b.f29857a.e.p3()) {
                        if (C3290b.Y()) {
                            i16 = i17;
                        }
                        if (fFloatValue > i16) {
                            f1349B = true;
                            this.f1363l = 1;
                            iT |= 2;
                        }
                    }
                    i10 = this.f1363l;
                    if (i10 < 12) {
                    }
                    if ((iT & 2) != 0) {
                        if (iT == 0) {
                            iT |= 2;
                        }
                        if (iT == 1) {
                        }
                    }
                }
            } else {
                f1348A = false;
                f1349B = false;
                if (z7) {
                    com.android.camera.log.Log.d("FunctionParseAsdScene", "<back facing>aecLux:" + this.f1360i + ",low_light_value:" + this.f1362k, new Object[0]);
                }
                i13 = 6;
                if (!C0998h.E2(this.f1364m) ? this.f1360i.floatValue() <= this.f1362k : this.f1361j >= this.f1362k) {
                    Float f11 = this.f1359h;
                    if (f11 == null) {
                        i13 = -1;
                    } else if (f11.floatValue() >= 2.5f) {
                        i13 = 4;
                    } else {
                        i13 = this.f1359h.floatValue() <= 0.5f ? 5 : 7;
                    }
                }
            }
        } else if (!zV) {
            i13 = i14;
        }
        this.f1367p = i13;
    }

    @Override // B3.d
    public final void b() {
        com.android.camera.module.F f10 = this.f1369r.get();
        if (f10 != null) {
            f10.consumeFlashAsdResult(this.f1367p);
        }
    }

    @Override // B3.d
    public final boolean c() {
        return this.f1067a.getCameraManager().D() != 3;
    }

    @Override // B3.d
    public final int d() {
        return LongExposureModule.NEXT_UPDATE_DELAY;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "FunctionParseAsdScene";
    }

    @Override // B3.d
    public final boolean g() {
        this.f1364m = this.b;
        this.f1368q = com.android.camera.data.data.h.o0();
        this.f1365n = this.f1067a.getCameraManager().x0() || this.f1368q;
        if (this.f1067a.getModuleIndex() == 171) {
            this.f1366o = C0998h.g1(this.f1364m);
        }
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(CaptureResult.CONTROL_AE_STATE);
        n(d6.I.L.a());
        n(CaptureResult.LENS_FOCUS_DISTANCE);
        n(d6.I.f20732M.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1358g = ((Integer) r(0, 0)).intValue();
        this.f1360i = (Float) r(1, Float.valueOf(0.0f));
        this.f1359h = (Float) r(2, null);
        this.f1361j = ((Integer) r(3, 0)).intValue();
    }

    public final int t() {
        if (!C0998h.R0(this.f1364m) || this.f1368q) {
            return C3593b.C0436b.f29857a.e.p3() ? 2 : 4;
        }
        return 1;
    }
}
