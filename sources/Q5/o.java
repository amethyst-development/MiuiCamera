package Q5;

import A.B2;
import A.C0644w3;
import A.O;
import P5.C0996g;
import P5.C0998h;
import P5.G0;
import P5.K;
import P5.Z;
import P5.a1;
import Q5.a;
import Xb.E;
import android.hardware.camera2.CaptureRequest;
import android.util.Size;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import d6.s;
import f0.t0;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends d {
    @Override // Q5.d, Q5.a
    public final boolean A() {
        C0996g c0996g = this.b.f6870E;
        if (c0996g == null) {
            return false;
        }
        int i10 = c0996g.i();
        String str = this.f7441a;
        if (i10 == 0) {
            Log.i(str, "doAnchorFrame legacy false", new Object[0]);
            return false;
        }
        boolean zA0 = C0998h.A0(!Z.a.f().I() ? 1 : 0, this.f8000B.f6992g.f6997D ? 11 : 6, c0996g);
        Log.i(str, O.b("doAnchorFrame: ", zA0), new Object[0]);
        return zA0;
    }

    @Override // Q5.d, Q5.a
    public final a.d E() {
        Surface surface;
        Surface surfaceK;
        ArrayList arrayList = new ArrayList();
        a.d dVar = new a.d();
        dVar.f8012a = arrayList;
        a1 a1Var = this.f8000B;
        boolean z4 = a1Var.f6992g.f7021h;
        Z z7 = this.b;
        String str = this.f7441a;
        if (z4) {
            Surface surfaceN = z7.f6868D.n(5);
            this.f8004F = E.d(surfaceN);
            Log.i(str, "add qcfa surface" + surfaceN + " size: " + this.f8004F, new Object[0]);
            arrayList.add(surfaceN);
        } else {
            dVar.b = z7.q2();
            boolean z10 = dVar.b || z7.U();
            dVar.f8013c = z10;
            G0 g02 = z7.f6868D;
            if (z10) {
                int iG = z7.G();
                this.f7457t = iG;
                if (16 == a1Var.e) {
                    Surface surfaceO = g02.o(iG);
                    this.f8004F = E.d(surfaceO);
                    Size sizeD = E.d(g02.k(this.f7457t, true));
                    if (sizeD != null && (sizeD.getWidth() != this.f8004F.getWidth() || sizeD.getHeight() != this.f8004F.getHeight())) {
                        this.f8004F = new Size(sizeD.getWidth(), sizeD.getHeight());
                        Log.d(str, C0644w3.j("[SAT]override output size to ", sizeD), new Object[0]);
                    }
                    this.f8001C = z7.H();
                    int i10 = this.f7457t;
                    g02.getClass();
                    this.f8003E = G0.p(i10);
                    Log.i(str, "add surface raw " + surfaceO, new Object[0]);
                    arrayList.add(surfaceO);
                } else {
                    if (a1Var.f6992g.e) {
                        surfaceK = g02.h(iG, true);
                        this.f8004F = z7.d2();
                        int i11 = this.f7457t;
                        g02.getClass();
                        this.f8003E = G0.i(i11);
                    } else {
                        surfaceK = g02.k(iG, true);
                        int i12 = this.f7457t;
                        g02.getClass();
                        this.f8003E = G0.l(i12);
                        this.f8004F = E.d(surfaceK);
                    }
                    this.f8001C = z7.H();
                    Log.d(str, "add surface " + surfaceK + " size: " + this.f8004F, new Object[0]);
                    arrayList.add(surfaceK);
                    if (a1Var.f6992g.f7019f.d() == 3 || a1Var.f6992g.f7019f.d() == 2) {
                        Surface surfaceN2 = g02.n(3);
                        Log.d(str, String.format(Locale.ENGLISH, "[SAT]add ultra tele surface %s to capture request, size is: %s", surfaceN2, E.d(surfaceN2)), new Object[0]);
                        this.f8002D = F3.f.T().s();
                        arrayList.add(surfaceN2);
                    }
                }
            } else {
                for (Surface surface2 : Y5.d.c(g02.m())) {
                    if (16 == a1Var.e) {
                        if (surface2 == g02.n(15)) {
                            Log.d(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface2, E.d(surface2)), new Object[0]);
                            arrayList.add(surface2);
                        }
                    } else if (g02.n(15) != surface2 && g02.n(16) != surface2 && g02.n(17) != surface2) {
                        Log.d(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface2, E.d(surface2)), new Object[0]);
                        arrayList.add(surface2);
                    }
                }
                this.f7486u = z7.f6871F.f6521a.f6688i;
            }
            int i13 = a1Var.d;
            if (i13 != 36865 && i13 != 36867) {
                Surface surface3 = g02.f6535n;
                Log.d(str, String.format(Locale.ENGLISH, "add preview surface %s to capture request, size is: %s", surface3, E.d(surface3)), new Object[0]);
                arrayList.add(surface3);
            }
            t0 t0Var = (t0) Z.a.i().v(t0.class);
            if (((t0Var != null && t0Var.f21970m) || a1Var.f6992g.f6997D) && (surface = g02.f6535n) != null) {
                arrayList.remove(surface);
                Log.d(str, "Remove preview surface required for night capture", new Object[0]);
            }
        }
        return dVar;
    }

    @Override // Q5.d, Q5.a
    public final boolean F() {
        if (this.f8000B.f6992g.f6997D) {
            return false;
        }
        return super.F();
    }

    @Override // Q5.d, Q5.a
    public final void H(a.c cVar) {
        CaptureRequest.Builder builder = cVar.f8010a;
        if (!cVar.f8011c) {
            super.H(cVar);
            return;
        }
        if (16 != this.f8000B.e) {
            super.H(cVar);
            return;
        }
        Z z4 = this.b;
        if (z4.f6871F.f6521a.f6666c3) {
            MiCameraCompat.instance().applyHighQualityQuickShot(builder, (byte) 1);
            if (z4.f6871F.f6521a.f6624S0) {
                MiCameraCompat.instance().applyLimitMfnrNumFrames(builder, (byte) 1);
            } else {
                MiCameraCompat.instance().applyLimitMfnrNumFrames(builder, (byte) 0);
            }
        }
        if (cVar.b) {
            C0996g c0996g = z4.f6870E;
            K.w0(c0996g, builder, false);
            K.p0(c0996g, builder, false);
        }
        d6.K.b(builder, CaptureRequest.CONTROL_AE_MODE, 1, false);
        K.i(builder, 3, z4.f6871F.f6521a);
        d6.K.b(builder, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE, false);
        MiCameraCompat.instance().applySatFusionEnabled(builder, false);
        MiCameraCompat.instance().applySatFusionType(builder, v9.d.b.d());
    }

    @Override // Q5.d
    public final boolean K() {
        return false;
    }

    @Override // Q5.a
    public final void x(CaptureRequest.Builder builder, int i10) {
        a1 a1Var = this.f8000B;
        a1.a aVar = a1Var.f6992g;
        if (i10 > aVar.f7018c) {
            throw new RuntimeException(C0644w3.i("wrong request index ", i10));
        }
        Locale locale = Locale.ENGLISH;
        String str = this.f7441a;
        Log.d(str, B2.e(i10, aVar.f7004K.b[i10], "applySuperNightParameter: request[", "].ev = "), new Object[0]);
        if (Z.a.f().K()) {
            MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) 1);
        }
        d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(a1Var.f6992g.f7004K.b[i10]), false);
        if (16 == a1Var.e) {
            Integer num = (Integer) d6.K.h(builder, s.f21289S0, 47806);
            if (a1Var.f6992g.f6997D) {
                MiCameraCompat.instance().applyMiviNightMotionMode(builder, a1Var.f6992g.f6998E);
                MiCameraCompat.instance().applyMiviSuperNightMode(builder, 0);
            } else if (num != null && (num.intValue() == 0 || 10 == num.intValue())) {
                Log.w(str, "force set mivi super night mode from " + num + " to 1", new Object[0]);
                MiCameraCompat.instance().applyMiviSuperNightMode(builder, 1);
            }
        }
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, a1Var.f6992g.d);
        MiCameraCompat.instance().applySwMfnrEnable(builder, false);
        MiCameraCompat.instance().applyMfnrEnable(builder, false);
        MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
        MiCameraCompat.instance().applyMultiFrameCount(builder, a1Var.f6992g.f7018c);
    }

    @Override // Q5.d, Q5.a
    public final void y(a.c cVar) {
        super.y(cVar);
        a1 a1Var = this.f8000B;
        if (!a1Var.f6992g.f7021h && cVar.f8011c) {
            if (16 == a1Var.e && 1 == this.f7457t) {
                this.f8005G = 3;
            }
            this.f7485A = q(this.f8004F, 35, this.f8005G);
        }
    }
}
