package A;

import android.graphics.Rect;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import o5.C3086b;
import s0.C3294f;
import s0.C3299k;

/* JADX INFO: loaded from: classes.dex */
public final class J2 implements InterfaceC0545c3 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Rect f56A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public volatile boolean f57B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C3086b f58C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public ArrayList f59D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public volatile int f60E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public AtomicBoolean f61F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f63c;
    public int d;
    public Rect e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f64f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f65g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f66h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f67i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f69k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f70l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f71m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f72n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f73o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f74p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f75q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f76r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f77s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f78t;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile S2 f83y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f84z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f68j = new Rect();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f79u = 1.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f80v = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f81w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Object f82x = new Object();

    @Override // A.InterfaceC0545c3
    public final int a() {
        return this.f78t;
    }

    @Override // A.InterfaceC0545c3
    public final int b() {
        return this.f77s;
    }

    public final void c(Be.n nVar) {
        synchronized (this.f82x) {
            if (nVar != null) {
                try {
                    if (!this.f59D.contains(nVar)) {
                        this.f59D.add(nVar);
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Log.w("CameraScreenNail", "param is null or already exists, returning.", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22 = this.f66h;
        int i23 = this.f67i;
        if (i22 < i23) {
            i11 = i22;
            i10 = i23;
        } else {
            i10 = i22;
            i11 = i23;
        }
        if (!(Math.abs((((double) i10) / ((double) i11)) - 1.7777777777777777d) < 0.02d) && !C3294f.q(i22, i23) && i22 != i23) {
            if (Math.abs((((double) this.f63c) / ((double) this.d)) - (((double) this.f66h) / ((double) this.f67i))) < 0.02d) {
                int i24 = this.f63c;
                if (i24 != 0 && (i14 = this.d) != 0 && (i15 = this.f66h) != 0 && (i16 = this.f67i) != 0) {
                    if (i15 * i14 == i16 * i24 || (C3299k.g() && C3294f.z())) {
                        this.f79u = 1.0f;
                        this.f80v = 1.0f;
                        this.f62a = this.f63c;
                        this.b = this.d;
                    } else {
                        int i25 = this.f66h;
                        if (i25 != 0 && (i17 = this.f67i) != 0 && (i19 = i25 * (i18 = this.d)) != (i21 = i17 * (i20 = this.f63c))) {
                            if (i21 > i19) {
                                this.b = i18;
                                int i26 = i19 / i17;
                                this.f62a = i26;
                                this.f79u = i26 / i20;
                                this.f80v = 1.0f;
                            } else {
                                this.f62a = i20;
                                int i27 = i21 / i25;
                                this.b = i27;
                                this.f79u = 1.0f;
                                this.f80v = i27 / i18;
                            }
                        }
                    }
                    int i28 = C3294f.f28101g;
                    if (this.f66h == 0 || i28 == 0) {
                        return;
                    }
                }
            } else {
                int i29 = this.f63c;
                int i30 = this.d;
                int i31 = this.f81w;
                if (i31 != 0) {
                    if (i31 == 1) {
                        if (i29 < i30) {
                            i13 = i29;
                            i12 = i30;
                        } else {
                            i12 = i29;
                            i13 = i30;
                        }
                        if (Math.abs((((double) i12) / ((double) i13)) - 1.7777777777777777d) < 0.02d) {
                            this.f79u = 1.0f;
                            this.f80v = 1.0f;
                        } else if (i29 * 16 > i30 * 9) {
                            int i32 = (int) ((i30 * 9.0f) / 16.0f);
                            this.f79u = i32 / i29;
                            i29 = i32;
                        } else {
                            int i33 = (int) ((i29 * 16.0f) / 9.0f);
                            this.f80v = i33 / i30;
                            i30 = i33;
                        }
                    } else if (i31 == 4) {
                        if (i29 != i30) {
                            this.f79u = 1.0f;
                            this.f80v = i29 / i30;
                            i30 = i29;
                        } else {
                            this.f79u = 1.0f;
                            this.f80v = 1.0f;
                        }
                    }
                } else if (C3294f.q(i29, i30)) {
                    this.f79u = 1.0f;
                    this.f80v = 1.0f;
                } else {
                    int iMin = C3294f.z() ? Math.min(i29, i30) : i29;
                    int iMax = C3294f.z() ? Math.max(i29, i30) : i30;
                    if (iMin * 4 > iMax * 3) {
                        this.f79u = ((int) (iMax * 0.75f)) / iMin;
                    } else {
                        this.f80v = ((int) ((iMin * 4.0f) / 3.0f)) / iMax;
                    }
                }
                this.f62a = i29;
                this.b = i30;
            }
        }
        if (4 != this.f81w) {
            this.f77s = (int) (this.f66h / this.f79u);
            this.f78t = (int) (this.f67i / this.f80v);
        } else {
            float f10 = this.f66h;
            this.f77s = (int) (f10 / this.f79u);
            this.f78t = (int) (f10 / this.f80v);
        }
        h();
    }

    public final void e() {
        AtomicBoolean atomicBoolean = this.f61F;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        this.f58C.f27114a.q().T(2);
    }

    public final void f() {
        if (this.f57B) {
            return;
        }
        this.f57B = true;
        this.f58C.f27114a.q().n();
    }

    public final void g(int i10, int i11) {
        f0.u0 u0Var;
        if (!(C3294f.w() && (u0Var = (f0.u0) Z.a.i().v(f0.u0.class)) != null && u0Var.b() == 3) ? !(i10 <= i11 || C3294f.f28108n) : i10 < i11) {
            this.f63c = i10;
            this.d = i11;
        } else {
            this.f63c = i11;
            this.d = i10;
        }
        this.f81w = C3294f.c(i10, i11, com.android.camera.data.data.j.W(F3.f.T().P()));
        d();
    }

    public final void h() {
        int i10;
        int i11;
        int i12;
        int i13 = this.f81w;
        Rect rect = this.f68j;
        if (i13 == 4) {
            int i14 = this.f66h;
            this.f71m = i14 == 0 ? 0 : (this.f64f * this.f69k) / i14;
            int i15 = this.f70l;
            int i16 = this.f69k;
            int i17 = (i15 - i16) / 2;
            int i18 = this.f67i;
            this.f72n = i17 + (i18 == 0 ? 0 : (this.f65g * i15) / i18);
            this.f73o = i16;
            this.f74p = i16;
            int i19 = this.f64f;
            int i20 = this.f65g;
            rect.set(i19, ((i18 - i14) / 2) + i20, i14 + i19, ((i18 - i14) / 2) + i20 + i14);
        } else {
            int i21 = this.f66h;
            this.f71m = i21 == 0 ? 0 : (this.f64f * this.f69k) / i21;
            int i22 = this.f67i;
            this.f72n = i22 == 0 ? 0 : (this.f65g * this.f70l) / i22;
            this.f73o = this.f69k;
            this.f74p = this.f70l;
            rect.set(0, 0, i21, i22);
        }
        if (C3299k.g() && C3294f.f28108n) {
            int i23 = this.f71m;
            this.f71m = this.f72n;
            this.f72n = i23;
            int i24 = this.f73o;
            this.f73o = this.f74p;
            this.f74p = i24;
        }
        int i25 = this.f73o;
        if (i25 <= 0 || (i10 = this.f74p) <= 0 || (i11 = this.f62a) <= 0 || (i12 = this.b) <= 0) {
            return;
        }
        int i26 = (i12 * 720) / i11;
        int i27 = i25 * i26;
        int i28 = i10 * 720;
        if (i27 > i28) {
            this.f75q = 720;
            this.f76r = i28 / i25;
        } else {
            this.f75q = i27 / i10;
            this.f76r = i26;
        }
        Locale locale = Locale.ENGLISH;
        LogC.v("STScreenNail", B2.e(this.f75q, this.f76r, "updateReadPixelsSize: ", "x"), new Object[0]);
    }
}
