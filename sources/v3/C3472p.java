package v3;

import A.B2;
import P5.C0998h;
import android.util.Size;
import com.android.camera.log.Log;
import j6.C2796a;
import java.util.HashMap;
import java.util.Locale;
import v3.C3470n;
import w7.C3593b;

/* JADX INFO: renamed from: v3.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3472p extends C3470n {
    @Override // v3.C3470n
    public final void g() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.y0() || this.f28984G.f29016k == null) {
            m();
        } else {
            l();
        }
        if (c3593b.B1()) {
            C3470n.a aVar = this.f28984G;
            u(aVar.b || aVar.f29009a != 0);
        }
    }

    @Override // v3.C3470n
    public final void o() {
        if (this.f28984G.f29010c) {
            Size size = (Size) this.f28985H.get(C3470n.b.f29030a);
            boolean z4 = C3593b.f29847h;
            this.f28979B = f(size, (C3593b.C0436b.f29857a.y0() || this.f28984G.f29016k == null) ? false : true, this.f28981D);
            Locale locale = Locale.ENGLISH;
            String str = C2796a.c(this.f28981D) ? "HEIC" : "JPEG";
            Log.d("LoadStreamSizeMiVi2MTK", "updateSize: algoUp output size (" + str + "): " + this.f28979B, new Object[0]);
        }
    }

    @Override // v3.C3470n
    public final void p() {
        C3470n.a aVar = this.f28984G;
        if (aVar.d == 171 && C0998h.q2(aVar.f29021p)) {
            q();
        } else {
            super.p();
        }
    }

    @Override // v3.C3470n
    public final boolean s() {
        int iC = C0998h.C(this.f28984G.f29021p);
        int iG = C0998h.G(this.f28984G.f29021p);
        Log.d("LoadStreamSizeMiVi2MTK", B2.e(iC, iG, "updatePortraitOptimalSize1x: masterId = ", ", slaveId = "), new Object[0]);
        if (iC <= -1 || iG <= -1) {
            return false;
        }
        String strS = com.android.camera.data.data.j.s(this.f28984G.d);
        Size sizeD = C0998h.D(this.f28984G.f29021p, strS, 35);
        Size sizeH = C0998h.H(this.f28984G.f29021p, strS, 35);
        if (sizeD == null || sizeH == null) {
            Log.e("LoadStreamSizeMiVi2MTK", "updatePortraitOptimalSize1x: could not get master or slave capabilities", new Object[0]);
            return false;
        }
        HashMap map = this.f28985H;
        C3470n.b bVar = C3470n.b.f29030a;
        map.put(bVar, sizeD);
        this.f29004v = sizeH;
        Log.d("LoadStreamSizeMiVi2MTK", "updatePortraitOptimalSize1x: mainYuvSize = " + this.f28985H.get(bVar) + ", subYuvSize = " + this.f29004v, new Object[0]);
        return true;
    }

    @Override // v3.C3470n
    public final boolean t() {
        boolean z4;
        int iE = C0998h.E(this.f28984G.f29021p);
        int I10 = C0998h.I(this.f28984G.f29021p);
        Log.d("LoadStreamSizeMiVi2MTK", B2.e(iE, I10, "updatePortraitOptimalSize: masterId = ", ", slaveId = "), new Object[0]);
        String strS = com.android.camera.data.data.j.s(this.f28984G.d);
        C3470n.b bVar = C3470n.b.f29030a;
        boolean z7 = true;
        if (iE <= -1) {
            z4 = false;
        } else {
            Size sizeF = C0998h.F(this.f28984G.f29021p, strS, 35);
            if (sizeF != null) {
                this.f28985H.put(bVar, sizeF);
                z4 = true;
            } else {
                Log.e("LoadStreamSizeMiVi2MTK", "updatePortraitOptimalSize: could not get master capabilities", new Object[0]);
                z4 = false;
            }
        }
        if (I10 <= -1) {
            z7 = z4;
        } else {
            Size sizeJ = C0998h.J(this.f28984G.f29021p, strS, 35);
            if (sizeJ != null) {
                this.f29004v = sizeJ;
            } else {
                Log.e("LoadStreamSizeMiVi2MTK", "updatePortraitOptimalSize: could not get slave capabilities", new Object[0]);
                z7 = z4;
            }
        }
        Log.d("LoadStreamSizeMiVi2MTK", "updatePortraitOptimalSize: mainYuvSize = " + this.f28985H.get(bVar) + ", subYuvSize = " + this.f29004v, new Object[0]);
        return z7;
    }
}
