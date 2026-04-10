package f0;

import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CaptureResult;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import e6.C2261e;
import e6.i;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f21960q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f21961a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2261e f21962c;
    public final e6.t d;
    public final C0996g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f21966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f21967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f21968k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f21969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f21970m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f21971n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f21972o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f21973p;

    static {
        boolean z4 = C3593b.f29847h;
        f21960q = C3593b.C0436b.f29857a.e.M();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t0(CaptureResult captureResult, boolean z4, boolean z7, int i10, C0996g c0996g) {
        this.f21973p = false;
        boolean zK = Z.a.f().K();
        this.f21961a = zK;
        this.b = P5.M.j(captureResult);
        this.f21963f = i10;
        this.f21964g = z7;
        this.e = c0996g;
        int iIntValue = 1;
        this.f21971n = (z7 || i10 == 173) && C0998h.m3(c0996g);
        if (c0996g != null) {
            this.f21973p = C0998h.n1(com.android.camera.data.data.o.v(i10, c0996g), c0996g);
            if (!zK) {
                C0998h.S0(c0996g);
                if (i10 == 163) {
                    this.f21970m = ((c0996g.B() & 1) == 0 || ((c0996g.B() >> 16) & 1) == 0) ? false : true;
                } else if (i10 == 171) {
                    this.f21970m = ((c0996g.B() & 4) == 0 || ((c0996g.B() >> 16) & 4) == 0) ? false : true;
                } else if (i10 == 173) {
                    this.f21970m = ((c0996g.B() & 2) == 0 || ((c0996g.B() >> 16) & 2) == 0) ? false : true;
                } else if (i10 != 228) {
                    this.f21970m = false;
                }
            }
            if ((c0996g.B() & 65536) != 0) {
                this.f21972o = (c0996g.B() >> 24) * 10;
            }
        }
        C2261e c2261e = null;
        if (i10 == 173) {
            Integer num = (Integer) d6.K.j(captureResult, d6.I.f20733M0, 57005);
            if (num != null && num.intValue() != 0) {
                iIntValue = num.intValue();
            }
            this.f21965h = iIntValue;
            byte[] bArr = C0998h.D0(c0996g) ? (byte[]) d6.K.j(captureResult, d6.I.t1, 47806) : (byte[]) d6.K.j(captureResult, d6.I.f20842s1, 47806);
            if (bArr != null && bArr.length != 0) {
                c2261e = new C2261e(bArr);
            }
            this.f21962c = c2261e;
            if (c2261e != null) {
                if (z4) {
                    c2261e.f21612c = this.f21965h;
                } else if (c2261e != null) {
                    this.f21965h = 0;
                    c2261e.f21612c = 0;
                }
            }
        } else {
            byte[] bArr2 = C0998h.D0(c0996g) ? (byte[]) d6.K.j(captureResult, d6.I.t1, 47806) : (byte[]) d6.K.j(captureResult, d6.I.f20842s1, 47806);
            if (bArr2 != null && bArr2.length != 0) {
                c2261e = new C2261e(bArr2);
                i.a[] aVarArrA = e6.i.a(captureResult);
                if (aVarArrA != null) {
                    for (i.a aVar : aVarArrA) {
                        if (aVar.f21620a == 3) {
                            c2261e.f21612c = aVar.b >> 8;
                        }
                    }
                }
            }
            this.f21962c = c2261e;
            if (c2261e != null) {
                if (z4) {
                    this.f21965h = c2261e.f21612c;
                } else if (c2261e != null) {
                    this.f21965h = 0;
                    c2261e.f21612c = 0;
                }
            }
        }
        Log.i("MiviSuperNightData", "MiviSuperNightData : mCaptureExpTimes = " + this.f21962c, new Object[0]);
        byte[] bArrI = P5.M.i(captureResult);
        String strA = Wb.f.a("camera.debug.superlowlight");
        if (bArrI == null) {
            Log.w("MiviSuperNightData", "MiviSuperNightData : halSuperNightValues is null !", new Object[0]);
        }
        this.d = e6.t.a(bArrI, strA, C3593b.C0436b.f29857a.e.P0(this.f21961a));
    }

    public final boolean a() {
        if (this.f21962c == null) {
            return false;
        }
        boolean z4 = this.f21961a;
        C0996g c0996g = this.e;
        int i10 = this.f21963f;
        if (i10 == 171) {
            return z4 ? (c0996g == null || (c0996g.B() & 4096) == 0) ? false : true : this.b || C0998h.X0(c0996g);
        }
        if (i10 == 167) {
            return C0998h.W2(c0996g);
        }
        boolean z7 = this.f21964g;
        return z4 ? z7 && C0998h.Z0(c0996g) : z7;
    }

    @JacocoForceIgnore
    public final int b() {
        C2261e c2261e = this.f21962c;
        if (c2261e == null) {
            return 0;
        }
        return (this.f21963f != 173 || d()) ? c2261e.a() : Math.max(c2261e.a(), f21960q);
    }

    @JacocoForceIgnore
    public final boolean c() {
        int i10 = this.f21963f;
        int i11 = f21960q;
        if (i10 == 173 && !d()) {
            return b() >= i11;
        }
        if (this.f21962c == null) {
            return false;
        }
        int iB = b();
        if (!f() && !this.f21971n) {
            i11 = 400;
        }
        return iB >= i11;
    }

    public final boolean d() {
        return C0998h.a1(this.e) || Z.a.f().Q();
    }

    @JacocoForceIgnore
    public final boolean e() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.R0(this.f21961a)) {
            return (f() || this.f21971n) && this.f21962c != null && b() > f21960q;
        }
        return false;
    }

    public final boolean f() {
        int i10;
        boolean z4 = this.f21964g;
        C0996g c0996g = this.e;
        return (z4 && C0998h.c1(c0996g)) || ((i10 = this.f21963f) == 171 && C0998h.X0(c0996g)) || ((i10 == 173 && C0998h.a1(c0996g)) || com.android.camera.data.data.j.b0(i10, c0996g));
    }

    @JacocoForceIgnore
    public final boolean g() {
        int i10 = this.f21963f;
        int i11 = f21960q;
        if (i10 == 173 && !d()) {
            int iB = b();
            return iB != 0 && iB < i11;
        }
        if (this.f21962c == null) {
            return false;
        }
        int iB2 = b();
        if (iB2 >= 0) {
            if (!f() && !this.f21971n) {
                i11 = 400;
            }
            if (iB2 < i11) {
                return true;
            }
        }
        return false;
    }
}
