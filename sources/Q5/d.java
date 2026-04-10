package Q5;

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
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class d extends a {
    @Override // Q5.a
    @JacocoForceIgnore
    public boolean A() {
        Log.i(this.f7441a, "doAnchorFrame default burst: true", new Object[0]);
        return true;
    }

    @Override // Q5.a
    public a.b D() {
        return null;
    }

    @Override // Q5.a
    @JacocoForceIgnore
    public a.d E() {
        int i10;
        a.d dVarJ = J();
        a1 a1Var = this.f8000B;
        if (!a1Var.f6992g.f7021h && (i10 = a1Var.d) != 36865 && i10 != 36867) {
            Surface surface = this.b.f6868D.f6535n;
            Log.d(this.f7441a, String.format(Locale.ENGLISH, "add preview surface %s to capture request, size is: %s", surface, E.d(surface)), new Object[0]);
            dVarJ.f8012a.add(surface);
        }
        return dVarJ;
    }

    @Override // Q5.a
    public boolean F() {
        boolean z4 = this.f7453p && this.f8007I == this.f8000B.f6992g.f7018c;
        this.f7454q = z4;
        return z4;
    }

    @Override // Q5.a
    public final void G(P9.o oVar) {
        super.G(oVar);
        oVar.f7763e0 = v.D();
    }

    @Override // Q5.a
    public void H(a.c cVar) {
        Log.d(this.f7441a, "prepareAlgoParam: ", new Object[0]);
        CaptureRequest.Builder builder = cVar.f8010a;
        a1 a1Var = this.f8000B;
        boolean z4 = a1Var.f6992g.f7021h;
        Z z7 = this.b;
        if (!z4) {
            if (cVar.f8011c && a1Var.c()) {
                MiCameraCompat.instance().applySatFusionEnabled(builder, true);
                MiCameraCompat.instance().applySatFusionType(builder, a1Var.f6992g.f7019f.d());
            } else {
                MiCameraCompat.instance().applySatFusionEnabled(builder, false);
                MiCameraCompat.instance().applySatFusionType(builder, v9.d.b.d());
            }
            if (cVar.f8011c) {
                if (cVar.b) {
                    K.w0(z7.f6870E, builder, false);
                    K.p0(z7.f6870E, builder, false);
                }
                if (a1Var.f6992g.e) {
                    MiCameraCompat.instance().applyIspFrameCount(builder, a1Var.f6992g.f7018c);
                }
                if (C0998h.Q0(z7.F())) {
                    MiCameraCompat.instance().applyRemosaicEnabled(builder, a1Var.f6992g.e);
                }
            }
        }
        if (z7.f6871F.f6521a.f6666c3) {
            MiCameraCompat.instance().applyHighQualityQuickShot(builder, (byte) 1);
            if (z7.f6871F.f6521a.f6624S0) {
                MiCameraCompat.instance().applyLimitMfnrNumFrames(builder, (byte) 1);
            } else {
                MiCameraCompat.instance().applyLimitMfnrNumFrames(builder, (byte) 0);
            }
        }
        d6.K.b(builder, CaptureRequest.CONTROL_AE_MODE, 1, false);
        K.i(builder, 3, z7.f6871F.f6521a);
        d6.K.b(builder, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE, false);
    }

    @Override // Q5.a
    public void I() {
        Log.i(this.f7441a, "prepareShot algoType: " + this.f8000B.f6989a, new Object[0]);
    }

    @JacocoForceIgnore
    public final a.d J() {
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
            Size sizeD = E.d(surfaceN);
            this.f8004F = sizeD;
            Log.i(str, String.format(Locale.ENGLISH, "[QCFA] add surface %s to capture request, size is: %s", surfaceN, sizeD), new Object[0]);
            arrayList.add(surfaceN);
        } else {
            dVar.b = z7.q2();
            boolean z10 = dVar.b || z7.U();
            dVar.f8013c = z10;
            G0 g02 = z7.f6868D;
            if (z10) {
                int iG = z7.G();
                this.f7457t = iG;
                if (a1Var.f6992g.e) {
                    surfaceK = g02.h(iG, true);
                    this.f8004F = z7.d2();
                    int i10 = this.f7457t;
                    g02.getClass();
                    this.f8003E = G0.i(i10);
                } else {
                    surfaceK = g02.k(iG, true);
                    this.f8004F = E.d(surfaceK);
                    int i11 = this.f7457t;
                    g02.getClass();
                    this.f8003E = G0.l(i11);
                }
                this.f8001C = z7.H();
                Log.i(str, "add surface " + surfaceK + " size: " + this.f8004F, new Object[0]);
                arrayList.add(surfaceK);
                if (a1Var.c()) {
                    Surface surfaceN2 = g02.n(3);
                    Log.d(str, String.format(Locale.ENGLISH, "[SAT]add ultra tele surface %s to capture request, size is: %s", surfaceN2, E.d(surfaceN2)), new Object[0]);
                    this.f8002D = F3.f.T().s();
                    arrayList.add(surfaceN2);
                }
            } else {
                Log.d(str, "algoType = " + this.f8008J, new Object[0]);
                for (Surface surface : Y5.d.c(g02.m())) {
                    if (g02.n(15) != surface && g02.n(16) != surface && g02.n(17) != surface) {
                        Log.d(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, E.d(surface)), new Object[0]);
                        arrayList.add(surface);
                    }
                }
                this.f7486u = z7.f6871F.f6521a.f6688i;
            }
        }
        return dVar;
    }

    public boolean K() {
        return !(this instanceof g);
    }

    @Override // Q5.a
    public void y(a.c cVar) {
        a1 a1Var = this.f8000B;
        boolean z4 = a1Var.f6992g.f7021h;
        String str = this.f7441a;
        if (z4) {
            Log.i(str, "qcfa configParallelSession, lockedSize: " + ((Object) null) + " mainSize: " + this.f8004F, new Object[0]);
            if (17 != this.f8008J) {
                this.f7485A = p(this.f8004F);
                return;
            }
            return;
        }
        if (cVar.f8011c) {
            this.f8005G = 513;
            int i10 = this.f8003E;
            Z z7 = this.b;
            if (i10 == 0 || (z7.f6868D.n(11) != null && this.f8003E == 11)) {
                this.f8005G = 3;
            }
            if (a1Var.c()) {
                this.f8005G = 516;
            }
            if (K()) {
                C0996g c0996g = z7.f6870E;
                if (c0996g != null && C0998h.U0(c0996g) && C0998h.W1(c0996g)) {
                    if (z7.f6950a == F3.f.T().F() && !com.android.camera.data.data.o.N() && a1Var.f6992g.f7028o) {
                        Log.i(str, "default burst configParallelSession: 0xEF06, mainSize: " + this.f8004F + " comMode: " + this.f8005G, new Object[0]);
                        this.f7485A = o(61190, this.f8004F, 35, this.f8005G);
                        return;
                    }
                }
                Log.i(str, "default burst configParallelSession: mainSize: " + this.f8004F + " comMode: " + this.f8005G, new Object[0]);
                this.f7485A = q(this.f8004F, 35, this.f8005G);
            }
        }
    }
}
