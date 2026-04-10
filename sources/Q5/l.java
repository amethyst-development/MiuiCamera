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
import android.util.Size;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import d6.K;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends d {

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
            fVar.f29198E = l.this.f8000B.f6992g.f7030q;
        }
    }

    @Override // Q5.d, Q5.a
    public final boolean A() {
        C0996g c0996g = this.b.f6870E;
        if (c0996g == null) {
            return false;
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
        a.d dVar = new a.d();
        ArrayList arrayList = new ArrayList();
        dVar.f8012a = arrayList;
        Z z4 = this.b;
        this.f7457t = z4.G();
        this.f8001C = z4.H();
        Object[] objArr = {Integer.valueOf(this.f7457t), Integer.valueOf(this.f8001C)};
        String str = this.f7441a;
        Log.i(str, "satCameraId=%d, physicalCameraId=%d", objArr);
        int i10 = this.f7457t;
        G0 g02 = z4.f6868D;
        Surface surfaceO = g02.o(i10);
        int i11 = this.f7457t;
        g02.getClass();
        this.f8003E = G0.p(i11);
        arrayList.add(surfaceO);
        Size sizeD = E.d(g02.k(this.f7457t, true));
        this.f8004F = sizeD;
        Log.i(str, String.format(Locale.ENGLISH, "add raw surface %s to capture request, size is: %s", surfaceO, sizeD), new Object[0]);
        return dVar;
    }

    @Override // Q5.d
    public final boolean K() {
        return false;
    }

    @Override // Q5.a
    public final void x(CaptureRequest.Builder builder, int i10) {
        a1 a1Var = this.f8000B;
        if (i10 > a1Var.f6992g.f7018c) {
            throw new RuntimeException(C0644w3.i("wrong request index ", i10));
        }
        MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
        MiCameraCompat.instance().applyMultiFrameCount(builder, a1Var.f6992g.f7018c);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, a1Var.f6992g.f7018c);
        MiCameraCompat.instance().applyHdrParameter(builder, Integer.valueOf(a1Var.f6992g.f7031r), Integer.valueOf(a1Var.f6992g.f7032s));
        MiCameraCompat.instance().applyMfnrEnable(builder, false);
        MiCameraCompat.instance().applyMiHDRSR(builder, false);
        MiCameraCompat.instance().applyHDR(builder, false);
        MiCameraCompat.instance().applyRawHDR(builder, true);
        MiCameraCompat.instance().applyZslHdrEnabled(builder, a1Var.f6992g.f7033t);
        int[] iArr = a1Var.f6992g.f7030q;
        K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(iArr != null ? iArr[i10] : 0), false);
        if (C0998h.N2(this.b.f6870E)) {
            MiCameraCompat.instance().applySnapshotReqInfo(builder, a1Var.f6992g.f6994A);
        }
    }

    @Override // Q5.d, Q5.a
    public final void y(a.c cVar) {
        this.f8005G = 513;
        if (1 == this.f7457t) {
            this.f8005G = 3;
        }
        Log.i(this.f7441a, "combinationMode: " + this.f8005G, new Object[0]);
        this.f7485A = q(this.f8004F, 35, this.f8005G);
    }
}
