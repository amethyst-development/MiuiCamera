package Q5;

import A.C0644w3;
import A.O;
import P5.C0996g;
import P5.C0998h;
import P5.G0;
import P5.H;
import P5.K;
import P5.Z;
import P5.a1;
import Q5.a;
import Xb.E;
import android.hardware.camera2.CaptureRequest;
import android.util.Size;
import android.view.Surface;
import com.android.camera.b;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.ArrayList;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class e extends a {
    @Override // Q5.a
    public boolean A() {
        Z z4 = this.b;
        C0996g c0996g = z4.f6870E;
        if (c0996g == null || z4.f6871F.f6521a.f6734r1) {
            return false;
        }
        int i10 = c0996g.i();
        String str = this.f7441a;
        if (i10 == 0) {
            Log.i(str, "doAnchorFrame legacy: true", new Object[0]);
            return true;
        }
        boolean zI = Z.a.f().I();
        int i11 = !zI ? 1 : 0;
        a1 a1Var = this.f8000B;
        if (a1Var.f6992g.f7021h) {
            if (zI) {
                boolean zA0 = C0998h.A0(i11, 3, c0996g);
                Log.d(str, O.b("upscale anchor frame ", zA0), new Object[0]);
                return zA0;
            }
            if (z4.f6871F.f6521a.f6668d1) {
                boolean zA02 = C0998h.A0(i11, 101, c0996g);
                Log.d(str, O.b("front qcfa portrait anchor frame ", zA02), new Object[0]);
                return zA02;
            }
            boolean zA03 = C0998h.A0(i11, 100, c0996g);
            Log.d(str, O.b("front qcfa normal anchor frame ", zA03), new Object[0]);
            return zA03;
        }
        if (Z.a.f().K()) {
            if (z4.f6871F.f6521a.f6668d1) {
                boolean zA04 = C0998h.A0(i11, 101, c0996g);
                Log.d(str, O.b("front portrait anchor frame ", zA04), new Object[0]);
                return zA04;
            }
            boolean zA05 = C0998h.A0(i11, 100, c0996g);
            Log.d(str, O.b("front normal anchor frame ", zA05), new Object[0]);
            return zA05;
        }
        if (!Z.a.f().I()) {
            Log.d(str, "default anchor frame true", new Object[0]);
            return true;
        }
        if (a1Var.d == 36864) {
            boolean zA06 = C0998h.A0(i11, 7, c0996g);
            Log.d(str, O.b("back portrait anchor frame ", zA06), new Object[0]);
            return zA06;
        }
        boolean zA07 = C0998h.A0(i11, 1, c0996g);
        Log.d(str, O.b("back normal anchor frame ", zA07), new Object[0]);
        return zA07;
    }

    @Override // Q5.a
    public final a.b D() {
        return null;
    }

    @Override // Q5.a
    public a.d E() {
        Surface surfaceK;
        Size sizeD;
        ArrayList arrayList = new ArrayList();
        a.d dVar = new a.d();
        dVar.f8012a = arrayList;
        a1 a1Var = this.f8000B;
        boolean z4 = a1Var.f6992g.f7021h;
        Z z7 = this.b;
        String str = this.f7441a;
        if (z4) {
            boolean z10 = C3593b.f29847h;
            Surface surfaceN = C3593b.C0436b.f29857a.R() ? z7.f6868D.n(1) : z7.f6868D.n(5);
            Size sizeD2 = E.d(surfaceN);
            this.f8004F = sizeD2;
            Log.d(str, String.format(Locale.ENGLISH, "[QCFA]add surface %s to capture request, size is: %s", surfaceN, sizeD2), new Object[0]);
            arrayList.add(surfaceN);
        } else {
            boolean zQ2 = z7.q2();
            boolean zU = z7.U();
            dVar.b = zQ2;
            boolean z11 = zQ2 || zU;
            dVar.f8013c = z11;
            G0 g02 = z7.f6868D;
            if (z11) {
                int iG = z7.G();
                this.f7457t = iG;
                if (a1Var.f6992g.e) {
                    surfaceK = g02.h(iG, true);
                    sizeD = z7.d2();
                    int i10 = this.f7457t;
                    g02.getClass();
                    this.f8003E = G0.i(i10);
                } else {
                    surfaceK = g02.k(iG, true);
                    sizeD = E.d(surfaceK);
                    int i11 = this.f7457t;
                    g02.getClass();
                    this.f8003E = G0.l(i11);
                }
                this.f8001C = z7.H();
                this.f8004F = sizeD;
                Log.i(str, "add surface " + surfaceK + " size: " + this.f8004F, new Object[0]);
                arrayList.add(surfaceK);
                if (a1Var.f6992g.f7019f.d() == 1) {
                    Surface surfaceN2 = g02.n(1);
                    Log.d(str, String.format(Locale.ENGLISH, "[SAT]add wide surface %s to capture request, size is: %s", surfaceN2, E.d(surfaceN2)), new Object[0]);
                    this.f8002D = F3.f.T().x();
                    arrayList.add(surfaceN2);
                }
            } else {
                for (Surface surface : Y5.d.c(g02.m())) {
                    if (surface != g02.n(15) && surface != g02.n(16) && surface != g02.n(17) && surface != g02.n(32) && surface != g02.n(33)) {
                        Log.d(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, E.d(surface)), new Object[0]);
                        arrayList.add(surface);
                    }
                }
                this.f7486u = z7.f6871F.f6521a.f6688i;
            }
            if (a1Var.d == 36864) {
                this.f8001C = z7.e2(z7.f6871F.f6521a.c());
                this.f8002D = z7.f2(z7.f6871F.f6521a.c());
            }
            int i12 = a1Var.d;
            if (i12 != 36865 && i12 != 36867 && ((!z7.R() || a1Var.d != 36869) && !Z.a.f().R())) {
                Surface surface2 = g02.f6535n;
                Log.d(str, String.format(Locale.ENGLISH, "add preview surface %s to capture request, size is: %s", surface2, E.d(surface2)), new Object[0]);
                arrayList.add(surface2);
            }
        }
        return dVar;
    }

    @Override // Q5.a
    public final boolean F() {
        return this.f7453p;
    }

    @Override // Q5.a
    public final void H(a.c cVar) {
        Log.d(this.f7441a, "prepareAlgoParam: ", new Object[0]);
        CaptureRequest.Builder builder = cVar.f8010a;
        a1.a aVar = this.f8000B.f6992g;
        if (aVar.f7021h) {
            Log.d(this.f7441a, "apply remosaic capture request: " + this.f8000B.f6992g.f7022i, new Object[0]);
            Log.d(this.f7441a, "apply remosaic Mode: " + this.f8000B.f6992g.f7023j, new Object[0]);
            MiCameraCompat.instance().applyRemosaicEnabled(builder, this.f8000B.f6992g.f7022i);
            MiCameraCompat.instance().applyRemosaicMode(builder, this.f8000B.f6992g.f7023j);
            if (this.f8000B.f6992g.f7022i && C0998h.G2(this.b.f6870E)) {
                MiCameraCompat.instance().applyNoiseReduction(builder, false);
            }
        } else if (cVar.f8011c && aVar.f7019f.d() == 1) {
            MiCameraCompat.instance().applySatFusionEnabled(builder, true);
            MiCameraCompat.instance().applySatFusionType(builder, this.f8000B.f6992g.f7019f.d());
        } else {
            MiCameraCompat.instance().applySatFusionEnabled(builder, false);
            MiCameraCompat.instance().applySatFusionType(builder, v9.d.b.d());
        }
        K.h(builder, ((Integer) this.b.f6862A.get(CaptureRequest.CONTROL_AF_MODE)).intValue());
        if (this.f8000B.f6992g.f7022i && Z.a.f().K()) {
            MiCameraCompat.instance().applyMfnrEnable(builder, false);
        } else if (Z.a.f().K() && Z.a.i().f21932B) {
            MiCameraCompat.instance().applyMfnrEnable(builder, true);
        }
        Z z4 = this.b;
        H h10 = z4.f6871F.f6521a;
        boolean z7 = h10.e2;
        boolean z10 = h10.f6666c3;
        boolean z11 = h10.f6670d3;
        boolean z12 = h10.f6673e3;
        int iX = z4.x();
        boolean z13 = this.f8008J == 8;
        Log.d(this.f7441a, "generateRequestBuilder.isAiShutterExistMotion: " + z7 + ", isHQQuickShot:" + z10 + ", isMixedQuickShotEnabled:" + z12 + ", numOfHQQuickShots:" + iX + ", isLLSEnabled:" + z13, new Object[0]);
        if (!z7 && this.b.f6959m) {
            boolean z14 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.f2() && b.c.f12763a.a().h() && ((z11 && !z10) || (!z13 && z12 && z10 && iX > this.b.f6895e0))) {
                Log.d(this.f7441a, C0644w3.i("isHQQuickShot Do not apply hwmfnr. numOfHQQuickShots:", iX), new Object[0]);
                this.f7447j = false;
                MiCameraCompat.instance().applyMfnrEnable(builder, false);
                MiCameraCompat.instance().applyMultiFrameInputNum(builder, 1);
            }
        }
        if (z10) {
            MiCameraCompat.instance().applyHighQualityQuickShot(builder, (byte) 1);
            if (this.b.f6871F.f6521a.f6624S0) {
                MiCameraCompat.instance().applyLimitMfnrNumFrames(builder, (byte) 1);
            } else {
                MiCameraCompat.instance().applyLimitMfnrNumFrames(builder, (byte) 0);
            }
        }
        K.i(builder, 3, this.b.f6871F.f6521a);
        MiCameraCompat.instance().applySwMfnrEnable(builder, false);
        MiCameraCompat.instance().applyHDR(builder, false);
        MiCameraCompat.instance().applySuperResolution(builder, false);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, 1);
        if (cVar.b) {
            K.w0(this.b.f6870E, builder, false);
        }
    }

    @Override // Q5.a
    public final void I() {
        Log.i(this.f7441a, "prepareShot algoType: " + this.f8000B.f6989a, new Object[0]);
    }

    @Override // Q5.a
    public final void x(CaptureRequest.Builder builder, int i10) {
        a1 a1Var = this.f8000B;
        a1.a.C0087a c0087a = a1Var.f6992g.f7012T;
        if (c0087a != null) {
            int i11 = c0087a.f7040a;
            if (i11 == 21 || i11 == 3 || i11 == 10 || i11 == 1) {
                MiCameraCompat.instance().applyMfnrEnable(builder, a1Var.f6992g.f7012T.b);
            }
            if (a1Var.f6992g.f7012T.f7040a == 10) {
                MiCameraCompat.instance().applySuperNightScene(builder, false);
                MiCameraCompat.instance().applyMiviSuperNightMode(builder, 10);
            }
        }
    }

    @Override // Q5.a
    public void y(a.c cVar) {
        String str = this.f7441a;
        Log.d(str, "beforeCapture: ", new Object[0]);
        a1.a aVar = this.f8000B.f6992g;
        if (aVar.f7021h) {
            Log.i(str, "qcfa configParallelSession, lockedSize: " + ((Object) null) + " mainSize: " + this.f8004F, new Object[0]);
            this.f7485A = p(this.f8004F);
            return;
        }
        if (!cVar.f8011c) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.H();
            return;
        }
        if (this.f8003E == 0) {
            this.f8005G = 3;
        }
        if (aVar.f7019f.d() == 1) {
            this.f8005G = 514;
        }
        Log.d(str, "[SAT]configParallelSession: surface size: " + this.f8004F + " comMode:" + this.f8005G, new Object[0]);
        this.f7485A = q(this.f8004F, 35, this.f8005G);
    }
}
