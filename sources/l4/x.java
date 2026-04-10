package l4;

import A.W3;
import Eg.V;
import Ib.i;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import f8.C2346a;
import f8.C2347b;
import java.io.ByteArrayInputStream;
import java.util.LinkedHashMap;
import l4.AbstractC2874a;
import n9.C3012E;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AbstractC2874a {

    @JacocoForceIgnore
    public static class a extends AbstractC2874a.AbstractC0332a {
    }

    @Override // l4.t
    public final int getSize() {
        return this.f23496h;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long jLongValue;
        int iR;
        int iG;
        int i10;
        boolean z4;
        String strH;
        P9.o oVar;
        com.xiaomi.cam.watermark.b bVarA;
        C2347b c2347b;
        Uri uriA = this.f23493c;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.e);
        try {
            try {
                c2347b = new C2347b(byteArrayInputStream);
                jLongValue = c2347b.h().longValue();
            } catch (Exception e) {
                e = e;
                jLongValue = 0;
            }
            try {
                iR = c2347b.r();
                try {
                    this.f23499k = iR;
                    iG = c2347b.g(ExifInterface.TAG_IMAGE_WIDTH, 0);
                    try {
                        int iG2 = c2347b.g(ExifInterface.TAG_IMAGE_LENGTH, 0);
                        C2346a.a(byteArrayInputStream);
                        i10 = iG2;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("SimpleFileSaveRequest", "getExif error " + e.getMessage(), e);
                        C2346a.a(byteArrayInputStream);
                        i10 = 0;
                    }
                } catch (Exception e4) {
                    e = e4;
                    iG = 0;
                }
            } catch (Exception e7) {
                e = e7;
                iR = 0;
                iG = 0;
                Log.e("SimpleFileSaveRequest", "getExif error " + e.getMessage(), e);
                C2346a.a(byteArrayInputStream);
                i10 = 0;
                long j10 = jLongValue;
                int i11 = iR;
                int i12 = iG;
                if (this.e != null) {
                }
                Uri uri = uriA;
                C.g(this.f23492a);
                if (!this.f23494f) {
                }
                strH = null;
                if (this.f23493c == null) {
                }
                oVar = this.d;
                if (oVar != null) {
                    Ib.i iVarA = i.a.a("key_picture_save");
                    iVarA.a(this.d);
                    iVarA.d();
                    bVarA = C3012E.f26691a.a();
                    Ib.i iVarA2 = i.a.a("key_watermark_capture");
                    iVarA2.c(String.valueOf(this.d.e), "attr_time_stamp");
                    if (bVarA != null) {
                        strH = bVarA.f18248f.h();
                    }
                    iVarA2.c(strH, "attr_watermark_frame_color");
                    iVarA2.c(D4.l.e(bVarA), "attr_watermark_time");
                    iVarA2.c(D4.l.d(bVarA), "attr_watermark_location");
                    iVarA2.a(bVarA);
                    iVarA2.d();
                }
                LogK.i("SimpleFileSaveRequest", "image save onFinish");
                this.e = null;
                ((j) this.b).q(this.f23496h);
            }
            long j102 = jLongValue;
            int i112 = iR;
            int i122 = iG;
            if (this.e != null) {
                uriA = C.a(this.f23492a, this.f23484u, j102, null, i112, this.e, this.f23500l, i122, i10, false, this.f23486x, 0L, b(), r9.d.d());
                this.f23493c = uriA;
            }
            Uri uri2 = uriA;
            C.g(this.f23492a);
            if (!this.f23494f) {
                z4 = ((j) this.b).m(this.f23485w);
            }
            strH = null;
            if (this.f23493c == null) {
                if (z4) {
                    int iHighestOneBit = Integer.highestOneBit((int) Math.ceil(Math.max(this.f23497i, this.f23498j) / 1080.0d));
                    Log.d("SimpleFileSaveRequest", "image save try to create thumbnail " + this.f23499k, new Object[0]);
                    byte[] bArr = this.e;
                    W3 w3D = bArr == null ? null : W3.d(bArr, this.f23499k, iHighestOneBit, uri2);
                    if (w3D != null) {
                        w3D.o(this.e.length);
                        ((j) this.b).u(w3D, true);
                    } else {
                        ((j) this.b).t();
                    }
                    ((j) this.b).n(new n4.e());
                } else {
                    ((j) this.b).z(new com.android.camera2.compat.theme.custom.mm.cinemaster.l(3, this, uri2));
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((j) this.b).o(2, uri2, this.f23484u, this.f23500l, false);
                P9.o oVar2 = this.d;
                if (oVar2 != null) {
                    long j11 = oVar2.f7764f;
                    if (j11 != 0) {
                        String strValueOf = String.valueOf(V.n(jCurrentTimeMillis - j11));
                        Ib.i iVar = new Ib.i();
                        iVar.f3746a = "key_camera_performance";
                        Ib.g gVar = new Ib.g();
                        gVar.f3742a = new LinkedHashMap();
                        gVar.b = new LinkedHashMap();
                        gVar.e = new LinkedHashMap();
                        iVar.b = gVar;
                        iVar.c(strValueOf, "attr_cost_time");
                        iVar.b(new Jb.d());
                        iVar.d();
                    }
                }
                Log.d("SimpleFileSaveRequest", "image save finished", new Object[0]);
            } else if (C.t(this.f23484u)) {
                ((j) this.b).o(3, null, this.f23484u, this.f23500l, false);
            } else {
                Log.e("SimpleFileSaveRequest", "image save failed", new Object[0]);
                if (z4) {
                    ((j) this.b).t();
                } else {
                    Log.e("SimpleFileSaveRequest", "set mWaitingForUri is false", new Object[0]);
                    ((j) this.b).z(new w(this, 0));
                }
            }
            oVar = this.d;
            if (oVar != null && 9 != oVar.f7760c) {
                Ib.i iVarA3 = i.a.a("key_picture_save");
                iVarA3.a(this.d);
                iVarA3.d();
                bVarA = C3012E.f26691a.a();
                Ib.i iVarA22 = i.a.a("key_watermark_capture");
                iVarA22.c(String.valueOf(this.d.e), "attr_time_stamp");
                if (bVarA != null && !bVarA.l().q().isEmpty()) {
                    strH = bVarA.f18248f.h();
                }
                iVarA22.c(strH, "attr_watermark_frame_color");
                iVarA22.c(D4.l.e(bVarA), "attr_watermark_time");
                iVarA22.c(D4.l.d(bVarA), "attr_watermark_location");
                iVarA22.a(bVarA);
                iVarA22.d();
            }
            LogK.i("SimpleFileSaveRequest", "image save onFinish");
            this.e = null;
            ((j) this.b).q(this.f23496h);
        } catch (Throwable th2) {
            C2346a.a(byteArrayInputStream);
            throw th2;
        }
    }
}
