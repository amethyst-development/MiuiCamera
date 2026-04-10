package Q5;

import A.B2;
import A.O;
import P5.C0996g;
import P5.C0998h;
import P5.G0;
import P5.H;
import P5.Z;
import P5.a1;
import P9.p;
import Q5.a;
import Xb.E;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import com.android.camera2.compat.MiCameraCompatBaseImpl;
import d6.K;
import defpackage.C0491;
import e6.C2260d;
import java.util.ArrayList;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends d {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Surface f8017K;
    public Surface L;

    public class a extends a.b {
        public a() {
        }

        @Override // Q5.a.b
        public final void b(P9.o oVar) {
            p pVar = oVar.f7788r;
            if (pVar == null || !oVar.f7745O) {
                return;
            }
            a1.a aVar = n.this.f8000B.f6992g;
            oVar.f7775k0 = aVar.f7035v;
            v9.f fVar = pVar.f7815M;
            if (fVar != null) {
                fVar.f29199F = true;
                fVar.f29198E = aVar.f7030q;
            }
        }
    }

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
        boolean zA0 = C0998h.A0(!Z.a.f().I() ? 1 : 0, 2, c0996g);
        Log.i(str, O.b("doAnchorFrame: ", zA0), new Object[0]);
        return zA0;
    }

    @Override // Q5.d, Q5.a
    public final a.b D() {
        return new a();
    }

    @Override // Q5.d, Q5.a
    public final a.d E() {
        Surface surfaceN;
        Surface surfaceK;
        ArrayList arrayList = new ArrayList();
        a.d dVar = new a.d();
        dVar.f8012a = arrayList;
        a1 a1Var = this.f8000B;
        boolean z4 = a1Var.f6992g.f7021h;
        Z z7 = this.b;
        String str = this.f7441a;
        if (z4) {
            Surface surfaceN2 = z7.f6868D.n(5);
            this.f8004F = E.d(surfaceN2);
            Log.i(str, "add qcfa surface" + surfaceN2 + " size: " + this.f8004F, new Object[0]);
            arrayList.add(surfaceN2);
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
                    H h10 = z7.f6871F.f6521a;
                    C2260d c2260d = h10.f6760x;
                    if (c2260d == null || !c2260d.f21609a || 2 != iG || h10.f6658b0 < 2.0f) {
                        surfaceN = null;
                    } else {
                        Log.d(str, "[SAT] add binning sr surface ", new Object[0]);
                        surfaceN = g02.n(31);
                        this.f8003E = 31;
                    }
                    if (surfaceN == null) {
                        surfaceK = g02.k(this.f7457t, true);
                        int i11 = this.f7457t;
                        g02.getClass();
                        this.f8003E = G0.l(i11);
                    } else {
                        surfaceK = surfaceN;
                    }
                    this.f8004F = E.d(surfaceK);
                }
                this.f8001C = z7.H();
                Log.i(str, "add surface " + surfaceK + " size: " + this.f8004F, new Object[0]);
                this.f8017K = surfaceK;
                arrayList.add(surfaceK);
                if (a1Var.a()) {
                    Surface surfaceN3 = g02.n(3);
                    Log.d(str, String.format(Locale.ENGLISH, "[SAT]add ultra tele surface %s to capture request, size is: %s", surfaceN3, E.d(surfaceN3)), new Object[0]);
                    this.f8002D = F3.f.T().s();
                    this.L = surfaceN3;
                    arrayList.add(surfaceN3);
                }
            } else {
                for (Surface surface : Y5.d.c(g02.m())) {
                    if (g02.n(15) != surface && g02.n(16) != surface && g02.n(17) != surface) {
                        Log.d(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, E.d(surface)), new Object[0]);
                        arrayList.add(surface);
                    }
                }
                this.f7486u = z7.f6871F.f6521a.f6688i;
            }
            int i12 = a1Var.d;
            if (i12 != 36865 && i12 != 36867) {
                Surface surface2 = g02.f6535n;
                Log.d(str, String.format(Locale.ENGLISH, "add preview surface %s to capture request, size is: %s", surface2, E.d(surface2)), new Object[0]);
                arrayList.add(surface2);
            }
        }
        if (this.f7450m) {
            ImageReader imageReader = z7.f6868D.f6527f;
            Log.d(str, "add preview callback " + z7.f6873H, new Object[0]);
            if ((z7.f6873H & 16) != 0 && imageReader != null && (!a1Var.a() || a1Var.f6992g.f7019f.a() == 1)) {
                Log.d(str, "add preview target", new Object[0]);
                arrayList.add(imageReader.getSurface());
            }
        }
        return dVar;
    }

    @Override // Q5.d, Q5.a
    public final void H(a.c cVar) {
        super.H(cVar);
        K.b(cVar.f8010a, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.valueOf(this.f8000B.f6990c), false);
    }

    @Override // Q5.a
    public final void x(CaptureRequest.Builder builder, int i10) {
        Surface surface;
        MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
        MiCameraCompatBaseImpl miCameraCompatBaseImplInstance = MiCameraCompat.instance();
        a1 a1Var = this.f8000B;
        miCameraCompatBaseImplInstance.applyMultiFrameCount(builder, a1Var.f6992g.f7018c);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, a1Var.f6992g.d);
        MiCameraCompat.instance().applyMfnrEnable(builder, false);
        MiCameraCompat.instance().applyHDR(builder, false);
        MiCameraCompat.instance().applySuperResolution(builder, true);
        MiCameraCompat.instance().applyLiveShot(builder, a1Var.f6992g.f7025l ? 1 : 0);
        Boolean bool = (Boolean) builder.get(CaptureRequest.CONTROL_ENABLE_ZSL);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.l5() || Boolean.FALSE.equals(bool)) {
            P5.K.a(builder, true);
            P5.K.f(builder, true);
        }
        if (a1Var.f6992g.f7019f.d() == 2 && a1Var.f6992g.f7019f.a() == 3 && this.f8017K != null && this.L != null) {
            if (i10 < a1Var.f6992g.f7019f.b()) {
                builder.removeTarget(this.L);
                builder.addTarget(this.f8017K);
                MiCameraCompat.instance().applyMultiFrameCount(builder, a1Var.f6992g.f7019f.b());
                MiCameraCompat.instance().applyMultiFrameInputNum(builder, a1Var.f6992g.f7019f.b());
                MiCameraCompat.instance().applyMfnrEnable(builder, false);
                MiCameraCompat.instance().applySuperResolution(builder, true);
            } else {
                builder.removeTarget(this.f8017K);
                builder.addTarget(this.L);
                MiCameraCompat.instance().applyMultiFrameCount(builder, a1Var.f6992g.f7019f.c());
                MiCameraCompat.instance().applyMultiFrameInputNum(builder, a1Var.f6992g.f7019f.c());
                MiCameraCompat.instance().applyMfnrEnable(builder, true);
                MiCameraCompat.instance().applySuperResolution(builder, false);
            }
        }
        a1.a aVar = a1Var.f6992g;
        int[] iArr = aVar.f7030q;
        C0491 c0491 = c3593b.e;
        if (iArr == null || !aVar.f7028o) {
            MiCameraCompat.instance().applyMiHDRSR(builder, false);
        } else {
            MiCameraCompat.instance().applyMiHDRSR(builder, true);
            MiCameraCompat.instance().applyHDR(builder, false);
            a1.a aVar2 = a1Var.f6992g;
            if (aVar2.f7030q[i10] == aVar2.f7035v) {
                c0491.getClass();
                MiCameraCompatBaseImpl miCameraCompatBaseImplInstance2 = MiCameraCompat.instance();
                a1.a aVar3 = a1Var.f6992g;
                miCameraCompatBaseImplInstance2.applyMultiFrameInputNum(builder, aVar3.f7018c - aVar3.f7036w);
                MiCameraCompat.instance().applySuperResolution(builder, true);
            } else {
                c0491.getClass();
                MiCameraCompat.instance().applyMultiFrameInputNum(builder, a1Var.f6992g.f7036w);
                MiCameraCompat.instance().applySuperResolution(builder, false);
            }
            MiCameraCompat.instance().applySuperResolutionHdsrEvArray(builder, a1Var.f6992g.f7030q);
            K.b(builder, CaptureRequest.CONTROL_AE_LOCK, Boolean.TRUE, false);
            Locale locale = Locale.ENGLISH;
            Log.i(this.f7441a, B2.e(i10, a1Var.f6992g.f7030q[i10], "HdrSrEv[", "]="), new Object[0]);
            K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(a1Var.f6992g.f7030q[i10]), false);
            MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) 1);
        }
        if (c0491.l5() && a1Var.f6990c) {
            Z z7 = this.b;
            C0996g c0996g = z7.f6870E;
            if (C0998h.c(c0996g)) {
                G0 g02 = z7.f6868D;
                ImageReader imageReader = g02.f6527f;
                if (imageReader != null) {
                    builder.removeTarget(imageReader.getSurface());
                }
                if ((i10 == 0 && C0998h.b(c0996g)) || (surface = g02.f6535n) == null) {
                    return;
                }
                builder.removeTarget(surface);
            }
        }
    }
}
