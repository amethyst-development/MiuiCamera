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
import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.ArrayList;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends d {
    @Override // Q5.d, Q5.a
    public final boolean A() {
        C0996g c0996g = this.b.f6870E;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.i() == 0) {
            return true;
        }
        boolean zA0 = C0998h.A0(!Z.a.f().I() ? 1 : 0, 100, c0996g);
        Log.i(this.f7441a, O.b("doAnchorFrame: ", zA0), new Object[0]);
        return zA0;
    }

    @Override // Q5.d, Q5.a
    public final a.d E() {
        ArrayList arrayList = new ArrayList();
        a.d dVar = new a.d();
        dVar.f8012a = arrayList;
        a1 a1Var = this.f8000B;
        boolean z4 = a1Var.f6992g.f7021h;
        Z z7 = this.b;
        String str = this.f7441a;
        if (z4) {
            Surface surfaceN = z7.f6868D.n(15);
            this.f7486u = z7.f6871F.f6521a.f6703l;
            Size sizeD = E.d(surfaceN);
            this.f8004F = sizeD;
            Log.i(str, String.format(Locale.ENGLISH, "[QCFA] add surface %s to capture request, size is: %s", surfaceN, sizeD), new Object[0]);
            arrayList.add(surfaceN);
        } else {
            dVar.b = z7.q2();
            boolean z10 = dVar.b || z7.U();
            dVar.f8013c = z10;
            G0 g02 = z7.f6868D;
            if (!z10) {
                StringBuilder sb2 = new StringBuilder("algoType = ");
                int i10 = this.f8008J;
                sb2.append(i10);
                Log.d(str, sb2.toString(), new Object[0]);
                for (Surface surface : Y5.d.c(g02.m())) {
                    if (17 == i10 && 16 == a1Var.e) {
                        if (surface == g02.n(15)) {
                            Log.i(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, E.d(surface)), new Object[0]);
                            arrayList.add(surface);
                        }
                    } else if (g02.n(15) != surface && g02.n(16) != surface && g02.n(17) != surface) {
                        Log.i(str, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, E.d(surface)), new Object[0]);
                        arrayList.add(surface);
                    }
                }
                this.f7486u = z7.f6871F.f6521a.f6688i;
            }
            int i11 = a1Var.d;
            if (i11 != 36865 && i11 != 36867) {
                Surface surface2 = g02.f6535n;
                Log.d(str, String.format(Locale.ENGLISH, "add preview surface %s to capture request, size is: %s", surface2, E.d(surface2)), new Object[0]);
                arrayList.add(surface2);
            }
        }
        if (this.f7450m) {
            ImageReader imageReader = z7.f6868D.f6527f;
            Log.d(str, "add preview callback " + z7.f6873H, new Object[0]);
            if ((z7.f6873H & 16) != 0 && imageReader != null) {
                Log.d(str, "add preview target", new Object[0]);
                arrayList.add(imageReader.getSurface());
            }
        }
        return dVar;
    }

    @Override // Q5.d, Q5.a
    public final boolean F() {
        return false;
    }

    @Override // Q5.a
    public final void x(CaptureRequest.Builder builder, int i10) {
        a1 a1Var = this.f8000B;
        if (i10 > a1Var.f6992g.f7018c) {
            throw new IllegalArgumentException(C0644w3.i("wrong request index ", i10));
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        int[] iArr = {0};
        Locale locale = Locale.ENGLISH;
        Log.d(this.f7441a, B2.e(i10, iArr[i10], "applyFrontCupParameter: request[", "].ev = "), new Object[0]);
        K.a(builder, true);
        d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(iArr[i10]), false);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, a1Var.f6992g.d);
        MiCameraCompat.instance().applySwMfnrEnable(builder, false);
        MiCameraCompat.instance().applyMfnrEnable(builder, false);
        MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) 1);
    }
}
