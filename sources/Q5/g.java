package Q5;

import A.C0644w3;
import A.O;
import P5.C0996g;
import P5.C0998h;
import P5.G0;
import P5.Z;
import P5.a1;
import P9.p;
import Q5.a;
import Xb.E;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import d6.K;
import java.util.ArrayList;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends d {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f8014K;

    public class a extends a.b {
        public a() {
        }

        @Override // Q5.a.b
        public final void b(P9.o oVar) {
            v9.f fVar;
            p pVar = oVar.f7788r;
            if (pVar == null || (fVar = pVar.f7815M) == null) {
                return;
            }
            fVar.f29199F = true;
            fVar.f29198E = g.this.f8000B.f6992g.f7030q;
        }
    }

    @Override // Q5.d, Q5.a
    public final boolean A() {
        C0996g c0996g = this.b.f6870E;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.i() == 0) {
            return true;
        }
        boolean zI = Z.a.f().I();
        int i10 = !zI ? 1 : 0;
        boolean zA0 = zI ? C0998h.A0(i10, 5, c0996g) : C0998h.A0(i10, 102, c0996g);
        Log.i(this.f7441a, O.b("doAnchorFrame: ", zA0), new Object[0]);
        return zA0;
    }

    @Override // Q5.d, Q5.a
    public final a.b D() {
        return new a();
    }

    @Override // Q5.d, Q5.a
    public final a.d E() {
        Surface surfaceK;
        boolean z4;
        C0996g c0996g;
        int i10;
        ArrayList arrayList = new ArrayList();
        a.d dVar = new a.d();
        dVar.f8012a = arrayList;
        a1 a1Var = this.f8000B;
        boolean z7 = a1Var.f6992g.f7021h;
        Z z10 = this.b;
        String str = this.f7441a;
        if (z7) {
            Surface surfaceN = z10.f6868D.n(5);
            this.f8004F = E.d(surfaceN);
            Log.i(str, "add qcfa surface" + surfaceN + " size: " + this.f8004F, new Object[0]);
            arrayList.add(surfaceN);
        } else {
            dVar.b = z10.q2();
            boolean z11 = dVar.b || z10.U();
            dVar.f8013c = z11;
            G0 g02 = z10.f6868D;
            if (z11) {
                int iG = z10.G();
                this.f7457t = iG;
                a1.a aVar = a1Var.f6992g;
                if (aVar.e) {
                    surfaceK = g02.h(iG, true);
                    this.f8004F = z10.d2();
                    int i11 = this.f7457t;
                    g02.getClass();
                    this.f8003E = G0.i(i11);
                } else {
                    if (aVar.f7028o || !com.android.camera.data.data.o.N() || (c0996g = z10.f6870E) == null || 3 != C0998h.c0(c0996g)) {
                        surfaceK = null;
                        z4 = false;
                    } else {
                        surfaceK = g02.q(this.f7457t, true);
                        int i12 = this.f7457t;
                        g02.getClass();
                        Log.d("MiCameraSurfaceManager", "getTiledMainCaptureSurface: satMasterCameraId = " + i12, new Object[0]);
                        if (i12 == 1) {
                            i10 = 11;
                        } else if (i12 == 2) {
                            i10 = 12;
                        } else if (i12 == 3) {
                            i10 = 13;
                        } else if (i12 != 4) {
                            Log.e("MiCameraSurfaceManager", C0644w3.i("getTiledMainCaptureSurface: invalid satMasterCameraId ", i12), new Object[0]);
                            i10 = -1;
                        } else {
                            i10 = 14;
                        }
                        this.f8003E = i10;
                        z4 = true;
                    }
                    if (surfaceK == null) {
                        surfaceK = g02.k(this.f7457t, true);
                        int i13 = this.f7457t;
                        g02.getClass();
                        this.f8003E = G0.l(i13);
                    }
                    this.f8004F = E.d(surfaceK);
                    if (z4) {
                        Size size = new Size(this.f8004F.getWidth() / 4, this.f8004F.getHeight());
                        this.f8004F = size;
                        Locale locale = Locale.ENGLISH;
                        Log.d(str, C0644w3.j("[SAT]hdr fusion mode, size is: ", size), new Object[0]);
                    }
                }
                this.f8001C = z10.H();
                Log.i(str, "add surface" + surfaceK + " size: " + this.f8004F, new Object[0]);
                arrayList.add(surfaceK);
                if (a1Var.f6992g.f7019f.d() == 3 || a1Var.f6992g.f7019f.d() == 2) {
                    Surface surfaceN2 = g02.n(3);
                    Log.i(str, String.format(Locale.ENGLISH, "[SAT]add ultra tele surface %s to capture request, size is: %s", surfaceN2, E.d(surfaceN2)), new Object[0]);
                    this.f8002D = F3.f.T().s();
                    arrayList.add(surfaceN2);
                }
            } else {
                for (Surface surface : Y5.d.c(g02.m())) {
                    if (g02.n(15) != surface && g02.n(16) != surface && g02.n(17) != surface && (!a1Var.f6992g.f7027n || (surface != g02.n(32) && surface != g02.n(33)))) {
                        Log.i(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, E.d(surface)), new Object[0]);
                        arrayList.add(surface);
                    }
                }
                this.f7486u = z10.f6871F.f6521a.f6688i;
            }
            int i14 = a1Var.d;
            if (i14 != 36865 && i14 != 36867) {
                Surface surface2 = g02.f6535n;
                Log.d(str, String.format(Locale.ENGLISH, "add preview surface %s to capture request, size is: %s", surface2, E.d(surface2)), new Object[0]);
                arrayList.add(surface2);
                this.f8014K = true;
            }
        }
        return dVar;
    }

    @Override // Q5.d, Q5.a
    public final void H(a.c cVar) {
        super.H(cVar);
        CaptureRequest.Builder builder = cVar.f8010a;
        boolean z4 = this.f8000B.f6992g.f7027n;
        String str = this.f7441a;
        if (z4) {
            Log.d(str, "enable ZSL for HDR", new Object[0]);
            K.b(builder, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE, false);
        } else {
            Log.d(str, "disable ZSL for HDR", new Object[0]);
            K.b(builder, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE, false);
        }
    }

    @Override // Q5.d, Q5.a
    public final void I() {
        super.I();
        this.f8014K = false;
    }

    @Override // Q5.a
    public final void x(CaptureRequest.Builder builder, int i10) {
        int[] iArr;
        boolean zU3;
        int[] iArr2;
        if (i10 > this.f8000B.f6992g.f7018c) {
            throw new RuntimeException(C0644w3.i("wrong request index ", i10));
        }
        MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
        MiCameraCompat.instance().applyMultiFrameCount(builder, this.f8000B.f6992g.f7018c);
        a1.a aVar = this.f8000B.f6992g;
        int[] iArr3 = aVar.f7030q;
        int i11 = iArr3 != null ? iArr3[i10] : 0;
        if (aVar.f7027n) {
            MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) (i11 < 0 ? 1 : 0));
        } else {
            MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) 1);
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f8000B.f6992g.f7018c);
        K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(i11), false);
        MiCameraCompat.instance().applyHdrParameter(builder, Integer.valueOf(this.f8000B.f6992g.f7031r), Integer.valueOf(this.f8000B.f6992g.f7032s));
        MiCameraCompat.instance().applyMiHDRSR(builder, false);
        MiCameraCompat.instance().applyZslHdrEnabled(builder, this.f8000B.f6992g.f7033t);
        if (C0998h.N2(this.b.f6870E)) {
            MiCameraCompat.instance().applySnapshotReqInfo(builder, this.f8000B.f6992g.f6994A);
        }
        boolean z7 = !c3593b.e.w5() ? !c3593b.e.U3() || ((iArr = this.f8000B.f6992g.f7034u) != null ? iArr[i10] != 1 : i11 != 0) : (iArr2 = this.f8000B.f6992g.f7034u) != null ? iArr2[i10] != 1 : i11 != 0;
        int i12 = this.f7457t;
        if (i12 == 1 || i12 == 2) {
            zU3 = true;
        } else if (i12 == 3) {
            zU3 = c3593b.e.f5();
        } else {
            if (i12 == 4) {
                c3593b.e.getClass();
            } else if (i12 == -1 && (C0998h.i(this.b.f6870E) == F3.f.T().x() || C0998h.i(this.b.f6870E) == F3.f.T().A())) {
                zU3 = c3593b.e.U3();
            }
            zU3 = false;
        }
        boolean zL1 = C0998h.i(this.b.f6870E) == F3.f.T().m() ? c3593b.e.L1() : false;
        if (z7 && this.b.f6959m && c3593b.e.x6() && this.b.f6871F.f6521a.f6686h2) {
            Log.d(this.f7441a, "Mfhdr quickshot enabled，disable mfnr", new Object[0]);
            z7 = false;
        }
        if (this.f8000B.f6992g.f6995B || !((z7 && zU3 && this.b.q2() && this.f8000B.f6992g.f7018c < 4) || ((z7 && zL1 && this.f8000B.f6992g.f7018c <= 4) || this.f8000B.f6992g.f7037x || ((z7 && zU3 && c3593b.e.U3()) || (z7 && this.f8000B.f6992g.f7027n))))) {
            Log.d(this.f7441a, C0644w3.i("applyHdrParameter disable mfnr EV = ", i11), new Object[0]);
            MiCameraCompat.instance().applyMfnrEnable(builder, false);
        } else {
            Log.d(this.f7441a, C0644w3.i("applyHdrParameter enable mfnr EV = ", i11), new Object[0]);
            MiCameraCompat.instance().applyMfnrEnable(builder, true);
        }
        if (C0998h.V1(this.b.f6870E)) {
            MiCameraCompat.instance().applyHdrBokeh(builder, this.f8000B.f6992g.f7027n);
        }
        int i13 = this.b.f6871F.f6521a.f6680g0;
        c3593b.e.getClass();
        if (c3593b.e.p1() > 0 && this.b.f6960n) {
            Log.d(this.f7441a, "prepareHDR: if isHdrDegradeMFNREnabled needed set HDR false ", new Object[0]);
            MiCameraCompat.instance().applyHDR(builder, false);
            MiCameraCompat.instance().applyIspTuningHint(builder, 0);
        }
        String str = this.f7441a;
        Z z10 = this.b;
        C0996g c0996g = z10.f6870E;
        if (!C0998h.J0(c0996g)) {
            Log.d(str, "disableRtStreamTargetForHDRIfNeed: checkNeedDisableRtStreamForHDR false", new Object[0]);
            return;
        }
        ImageReader imageReader = z10.f6868D.f6527f;
        if (imageReader != null) {
            Log.d(str, "disableRtStreamTargetForHDRIfNeed: disable QR stream", new Object[0]);
            builder.removeTarget(imageReader.getSurface());
        }
        if (C0998h.H0(c0996g)) {
            Surface surface = z10.f6868D.f6535n;
            if (surface != null) {
                Log.e(str, C0644w3.i("disableRtStreamTargetForHDRIfNeed: disable realtime stream,requestIndex:", i10), new Object[0]);
                builder.removeTarget(surface);
                return;
            }
            return;
        }
        a1 a1Var = this.f8000B;
        int[] iArr4 = a1Var.f6992g.f7030q;
        if (iArr4 == null || iArr4.length <= i10) {
            Log.d(str, "disableRtStreamTargetForHDRIfNeed: mHdrCheckerEvValue exception!", new Object[0]);
            return;
        }
        if (C0998h.I0(c0996g)) {
            int i14 = a1Var.f6992g.f7030q[i10];
            if (i14 != 0) {
                Log.e(str, C0644w3.i("disableRtStreamTargetForHDRIfNeed: EV not 0 : ", i14), new Object[0]);
                if (this.f8014K) {
                    builder.addTarget(z10.f6868D.f6535n);
                    return;
                }
                return;
            }
            Surface surface2 = z10.f6868D.f6535n;
            if (!this.f8014K || surface2 == null) {
                return;
            }
            Log.e(str, C0644w3.i("disableRtStreamTargetForHDRIfNeed: disable realtime stream, ev : ", i14), new Object[0]);
            builder.removeTarget(surface2);
        }
    }

    @Override // Q5.d, Q5.a
    public final void y(a.c cVar) {
        super.y(cVar);
        if (!this.f8000B.f6992g.f7021h && cVar.f8011c) {
            Z z4 = this.b;
            C0996g c0996g = z4.f6870E;
            String str = this.f7441a;
            if (c0996g != null && C0998h.U0(c0996g) && C0998h.W1(c0996g)) {
                if (z4.f6950a == F3.f.T().F() && !com.android.camera.data.data.o.N()) {
                    Log.i(str, "configParallelSession: 0xEF06, surface size: " + this.f8004F + " comMode: " + this.f8005G, new Object[0]);
                    this.f7485A = o(61190, this.f8004F, 35, this.f8005G);
                    return;
                }
            }
            Log.i(str, "configParallelSession: surface size: " + this.f8004F + " comMode: " + this.f8005G, new Object[0]);
            this.f7485A = q(this.f8004F, 35, this.f8005G);
        }
    }
}
