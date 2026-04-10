package v3;

import A.C0644w3;
import A.C0649x3;
import A.S;
import P5.C0996g;
import P5.C0998h;
import android.graphics.SurfaceTexture;
import android.util.Size;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import d6.C2215h;
import d6.K;
import f0.b0;
import j6.C2796a;
import java.util.List;
import java.util.Locale;
import v3.C3470n;
import w7.C3593b;

/* JADX INFO: renamed from: v3.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3471o extends C3470n {
    @Override // v3.C3470n
    public final void g() {
        m();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.B1()) {
            C3470n.a aVar = this.f28984G;
            u(aVar.b || aVar.f29009a != 0);
        }
    }

    @Override // v3.C3470n
    public final void o() {
        if (this.f28984G.f29010c) {
            this.f28979B = f((Size) this.f28985H.get(C3470n.b.f29030a), false, this.f28981D);
            Locale locale = Locale.ENGLISH;
            String str = C2796a.c(this.f28981D) ? "HEIC" : "JPEG";
            Log.d("LoadStreamSizeMiVi2", "updateSize: algoUp output size (" + str + "): " + this.f28979B, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0147  */
    @Override // v3.C3470n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        Size sizeE;
        Size size;
        C3470n.a aVar = this.f28984G;
        C0996g c0996g = aVar.f29021p;
        boolean z4 = aVar.f29010c;
        int i10 = z4 ? 35 : 256;
        boolean zA = C3464h.a(c0996g, z4, aVar.f29014i);
        List<Size> listB0 = c0996g.b0(i10, c0996g.b);
        if (com.android.camera.data.data.j.X() || zA) {
            C3470n.a aVar2 = this.f28984G;
            sizeE = C0649x3.e(listB0, aVar2.d, aVar2.f29017l, aVar2.f29021p);
        } else {
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.Y0()) {
                int iN1 = c3593b.e.n1();
                C3470n.a aVar3 = this.f28984G;
                C0649x3.g(listB0, 1, iN1, aVar3.d, aVar3.f29017l, aVar3.f29021p);
                sizeE = C0649x3.c(this.f28984G.d, C0649x3.f426a);
                Log.d("LoadStreamSizeMiVi2", C0644w3.j("updateSize: isLimitMaxWidth pictureSize: ", sizeE), new Object[0]);
            }
        }
        List listC0 = c0996g.c0(c0996g.b, SurfaceTexture.class);
        float fI = com.android.camera.data.data.h.I(sizeE.getWidth(), sizeE.getHeight(), c0996g);
        Size size2 = null;
        Size sizeM = C0998h.F2(c0996g) ? C0998h.M(c0996g, fI, this.f28984G.d) : null;
        if ((this.f28984G.d != 191 || com.android.camera.data.data.j.U(((b0.H) Z.a.a().v(b0.H.class)).i(this.f28984G.d))) && !C0998h.a2(c0996g)) {
            int i11 = this.f28984G.d;
            if (i11 == 171) {
                if (C0998h.w1(c0996g)) {
                    sizeE = ((b0) Z.a.i().v(b0.class)).g(com.android.camera.data.data.j.s(171), com.android.camera.data.data.h.J(171), com.android.camera.data.data.h.Q0(this.f28984G.d) && !C0998h.z1());
                } else {
                    sizeE = sizeM == null ? C0998h.g(fI, c0996g) : sizeM;
                }
            } else if (i11 != 191 || com.android.camera.data.data.j.U(((b0.H) Z.a.a().v(b0.H.class)).i(this.f28984G.d))) {
            }
        } else {
            if (com.android.camera.data.data.j.X()) {
                float height = 3072.0f / sizeE.getHeight();
                Log.d("LoadStreamSizeMiVi2", S.e(height, "updateSize:scale="), new Object[0]);
                sizeE = new Size((int) (sizeE.getWidth() * height), (int) (sizeE.getHeight() * height));
            }
            Log.d("LoadStreamSizeMiVi2", C0644w3.j("updateSize:previewSize=", sizeE), new Object[0]);
        }
        if (sizeE == null) {
            C3470n.a aVar4 = this.f28984G;
            sizeE = C3470n.d(aVar4.d, aVar4.f29017l, listC0, fI, null, false);
        }
        boolean z10 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.x0() && com.android.camera.data.data.j.L()) {
            double d = fI;
            int size3 = listC0.size() - 1;
            while (true) {
                if (size3 < 0) {
                    size = null;
                    break;
                }
                size = (Size) listC0.get(size3);
                if (Math.abs((((double) size.getWidth()) / ((double) size.getHeight())) - d) <= 0.02d && size.getHeight() >= 1440) {
                    break;
                } else {
                    size3--;
                }
            }
            if (size != null) {
                Log.d("getOptimalLivePhotoSize:", "target size =" + size.getHeight() + CloudFilterItem.FILTER_TYPE_ALL + size.getWidth(), new Object[0]);
            }
            C3470n.a aVar5 = this.f28984G;
            if (size == null) {
                Log.e("LoadStreamSizeMiVi2", "getLivePhotoVideoSize: fail", new Object[0]);
            } else {
                C0996g c0996g2 = aVar5.f29021p;
                if (c0996g2 != null) {
                    if (c0996g2.f7168O6 == null) {
                        Float f10 = (Float) K.g(c0996g2.d, C2215h.f21113t4, 57005);
                        c0996g2.f7168O6 = Float.valueOf(f10 != null ? f10.floatValue() : 1.0f);
                    }
                    fFloatValue = c0996g2.f7168O6.floatValue();
                }
                size2 = com.android.camera.data.data.h.z0(aVar5.d) ? size : new Size((int) (size.getWidth() * fFloatValue), (int) (size.getHeight() * fFloatValue));
                Log.d("LoadStreamSizeMiVi2", "getLivePhotoVideoSize: livephotoRatio:" + fFloatValue + " videoSize:" + size2, new Object[0]);
            }
            if (size2 != null) {
                this.f28985H.put(C3470n.b.f29031a0, size2);
            }
            if (!C0998h.a2(c0996g)) {
                sizeE = size;
            }
        }
        this.f28985H.put(C3470n.b.f29030a, sizeE);
    }
}
