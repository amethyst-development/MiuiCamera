package C3;

import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import androidx.core.view.InputDeviceCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.Camera2Module;
import e6.C2261e;
import e6.i;
import e6.l;
import java.lang.ref.WeakReference;
import v3.C3452D;
import v3.C3479w;

/* JADX INFO: loaded from: classes2.dex */
public final class r0 extends B3.j<Camera2Module> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WeakReference<fb.c> f1569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C2261e f1572j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1573k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public B3.c<byte[]> f1574l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public B3.c<Integer> f1575m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public B3.c<byte[]> f1576n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public B3.c<byte[]> f1577o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public B3.c<byte[]> f1578p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public B3.c<Integer> f1579q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public B3.c<String> f1580r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public B3.c<Integer> f1581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public B3.c<Integer> f1582t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public B3.c<byte[]> f1583u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1584v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1585w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1586x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1587y;

    public r0(C3452D c3452d) {
        this.f1569g = new WeakReference<>(c3452d);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        Camera2Module camera2Module;
        boolean z4;
        e6.f fVarB;
        fb.c cVar = this.f1569g.get();
        if (cVar == null) {
            return;
        }
        if (cVar.d() && (camera2Module = (Camera2Module) this.f1067a) != null) {
            boolean z7 = true;
            if (!this.f1587y) {
                AbstractC0984a abstractC0984aR = camera2Module.getCameraManager().r();
                int i10 = camera2Module.getCameraManager().N().f6521a.f6684h0;
                if (1 != i10 && 2 != i10) {
                    if (3 == i10) {
                        Integer num = this.f1582t.f1065a;
                        if ((abstractC0984aR == null || !abstractC0984aR.V(i10, this.f1581s.f1065a)) && (num == null || num.intValue() != 3)) {
                            if (Wb.f.c(com.xiaomi.onetrack.h.d.a.f20299h, false)) {
                                Log.d("SuperNightMultipleASD", "isSuperNightSeEnable: disabled by property", new Object[0]);
                            } else if (!this.f1586x || com.android.camera.data.data.v.e0() || (fVarB = e6.f.b(this.f1583u.f1065a)) == null || !fVarB.a() || !com.android.camera.data.data.h.l0()) {
                                i.a[] aVarArrB = e6.i.b(this.f1576n.f1065a);
                                if (aVarArrB == null || aVarArrB.length <= 0) {
                                    this.f1570h = false;
                                    t();
                                    cVar.a(false);
                                    if (this.f1585w) {
                                        cVar.c(0, false);
                                    }
                                    LogC.v("SuperNightMultipleASD", "(" + d6.I.f20852v0.b() + ") asd scene result null!", new Object[0]);
                                    return;
                                }
                                boolean z10 = false;
                                for (i.a aVar : aVarArrB) {
                                    LogC.v("SuperNightMultipleASD", "(NoneSemantics)-->" + aVar.toString(), new Object[0]);
                                    int i11 = aVar.f21620a;
                                    int i12 = aVar.b;
                                    if (i11 != 3) {
                                        z4 = false;
                                    } else {
                                        l.a aVarT = t();
                                        int i13 = i12 & InputDeviceCompat.SOURCE_ANY;
                                        aVarT.f21626f = i13;
                                        boolean z11 = i13 != 0 || Wb.f.c(com.xiaomi.onetrack.h.d.a.f20299h, false);
                                        LogC.v("SuperNightMultipleASD", A.O.b("Algo reporting super night se enable:", z11), new Object[0]);
                                        boolean z12 = this.f1570h != z11;
                                        this.f1570h = z11;
                                        if (this.f1584v || !cVar.b()) {
                                            cVar.a(this.f1570h && !com.android.camera.data.data.o.f0());
                                        } else {
                                            cVar.a(false);
                                        }
                                        u(cVar, z12, i12 >> 8);
                                        z4 = this.f1570h;
                                    }
                                    if (z4) {
                                        z10 = true;
                                    }
                                }
                                if (z10) {
                                    return;
                                }
                                cVar.a(false);
                                Integer num2 = this.f1579q.f1065a;
                                boolean z13 = num2 != null && num2.intValue() == 1;
                                boolean z14 = this.f1571i != z13;
                                boolean z15 = this.f1570h != z10;
                                this.f1571i = z13;
                                this.f1570h = false;
                                if (z13 || z14 || z15) {
                                    if (!z14 && !z15) {
                                        z7 = false;
                                    }
                                    u(cVar, z7, 0);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
        this.f1570h = false;
        t();
        cVar.a(false);
        if (this.f1585w) {
            cVar.c(0, false);
        }
    }

    @Override // B3.d
    @JacocoForceIgnore
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return ((Camera2Module) this.f1067a).getCameraManager().D() != 3;
    }

    @Override // B3.d
    public final int d() {
        return 100;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "SuperNightMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        C0996g c0996g;
        int moduleIndex = ((Camera2Module) this.f1067a).getModuleIndex();
        boolean zB0 = com.android.camera.data.data.j.b0(moduleIndex, this.b);
        if (C3479w.j(moduleIndex) || zB0 || moduleIndex == 171) {
            this.f1584v = C0998h.n1(com.android.camera.data.data.o.v(moduleIndex, this.b), this.b);
        }
        if (!C0998h.P0(this.b) && ((C3479w.j(((Camera2Module) this.f1067a).getModuleIndex()) && !C0998h.Z0(this.b)) || (((Camera2Module) this.f1067a).getModuleIndex() == 171 && ((c0996g = this.b) == null || (c0996g.B() & 4096) == 0)))) {
            return false;
        }
        this.f1587y = C0998h.j2(this.b);
        this.f1585w = C3479w.j(moduleIndex) && C0998h.b1(this.b);
        this.f1586x = moduleIndex == 163 && C0998h.K1(this.b) && com.android.camera.data.data.o.H();
        return (com.android.camera.data.data.o.N() && com.android.camera.data.data.o.C()) || zB0;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.j
    public final void q() {
        this.f1574l = m(d6.I.f20730L0.a());
        this.f1575m = m(d6.I.f20733M0.a());
        this.f1576n = m(d6.I.f20852v0.a());
        this.f1577o = m(d6.I.t1.a());
        this.f1578p = m(d6.I.f20842s1.a());
        this.f1579q = m(d6.I.f20739O0.a());
        this.f1580r = m(d6.I.f20736N0.a());
        this.f1581s = m(CaptureResult.CONTROL_AE_STATE);
        this.f1582t = m(CaptureResult.FLASH_STATE);
        this.f1583u = m(d6.I.f20812k2.a());
    }

    @Override // B3.j
    public final void s() {
    }

    public final l.a t() {
        byte[] bArr = new byte[0];
        byte[] bArr2 = this.f1574l.f1065a;
        if (bArr2 != null) {
            bArr = bArr2;
        }
        l.a aVarA = e6.l.a(bArr);
        if (this.f1575m.f1065a != null) {
            aVarA.f21626f = r1.intValue() << 8;
        }
        String str = this.f1580r.f1065a;
        if (str != null) {
            aVarA.f21628h = str;
        }
        return aVarA;
    }

    public final void u(fb.c cVar, boolean z4, int i10) {
        C2261e c2261e;
        if (this.f1585w) {
            C2261e c2261e2 = null;
            int iA = 0;
            if (!cVar.d()) {
                this.f1572j = null;
                cVar.c(0, false);
                return;
            }
            if (!z4 && System.currentTimeMillis() > this.f1573k + 1000) {
                z4 = true;
            }
            B3.c<byte[]> cVar2 = this.f1577o;
            if (!cVar2.f1066c) {
                cVar2 = this.f1578p;
            }
            byte[] bArr = cVar2.f1065a;
            if (bArr != null && bArr.length != 0) {
                c2261e2 = new C2261e(bArr);
            }
            if (!z4 && this.f1570h && (((c2261e = this.f1572j) == null || c2261e.a() < 1000) && c2261e2 != null && c2261e2.a() > 1000)) {
                z4 = true;
            }
            if (z4) {
                this.f1572j = c2261e2;
                boolean z7 = (this.f1570h || this.f1571i) ? false : true;
                if (this.f1584v || !cVar.b()) {
                    C2261e c2261e3 = this.f1572j;
                    if (c2261e3 != null && !z7) {
                        c2261e3.f21612c = i10;
                        iA = c2261e3.a();
                    }
                    cVar.c(iA, this.f1570h);
                } else {
                    C2261e c2261e4 = this.f1572j;
                    cVar.c((c2261e4 == null || z7) ? 0 : c2261e4.b(), false);
                }
                this.f1573k = System.currentTimeMillis();
            }
        }
    }
}
