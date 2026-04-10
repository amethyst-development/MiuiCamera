package l4;

import A.C0550d3;
import A.N2;
import A.P;
import A.W3;
import A3.C0681f0;
import Eg.V;
import Ib.i;
import V0.c;
import Xb.H;
import android.content.ContentUris;
import android.net.Uri;
import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.AidlBGServiceClient;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import d6.I;
import d6.K;
import java.io.File;
import java.util.LinkedHashMap;
import l0.C2862b;
import l4.AbstractC2874a;
import l4.C2877d;
import l4.j;
import m0.C2939a;
import m0.C2940b;
import n9.C3012E;
import o0.C3073a;
import o0.C3074b;
import q0.C3170a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends AbstractC2874a {

    @JacocoForceIgnore
    public static class a extends AbstractC2874a.AbstractC0332a {
    }

    @Override // l4.t
    public final int getSize() {
        return this.f23496h;
    }

    @JacocoForceIgnore
    public final void i(int i10, String str, Uri uri, byte[] bArr) {
        int iHighestOneBit = Integer.highestOneBit((int) Math.ceil(Math.max(this.f23497i, this.f23498j) / 512.0d));
        Log.d("ParallelSaveRequest", N2.d(uri, "Uri changed, so must try to create thumbnail: "), new Object[0]);
        W3 w3D = bArr == null ? null : W3.d(bArr, i10, iHighestOneBit, uri);
        if (w3D != null) {
            w3D.o(bArr.length);
            ((j) this.b).u(w3D, false);
        }
        ((j) this.b).o(2, uri, str, this.f23500l, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03dc A[Catch: all -> 0x00e9, TryCatch #0 {all -> 0x00e9, blocks: (B:12:0x0070, B:14:0x0082, B:16:0x0093, B:18:0x0099, B:22:0x010f, B:21:0x00ec, B:23:0x0124, B:27:0x0143, B:29:0x0147, B:32:0x015b, B:35:0x0163, B:37:0x01ef, B:39:0x01f3, B:41:0x01f7, B:45:0x01ff, B:44:0x01fd, B:46:0x022a, B:48:0x0261, B:50:0x0267, B:52:0x0282, B:54:0x029a, B:56:0x02bc, B:58:0x02c2, B:60:0x02e0, B:114:0x0487, B:116:0x048b, B:118:0x0491, B:120:0x04bc, B:122:0x04ca, B:124:0x04d2, B:125:0x04ed, B:126:0x0518, B:51:0x026d, B:61:0x02e5, B:63:0x0308, B:65:0x030c, B:67:0x0310, B:71:0x0318, B:70:0x0316, B:72:0x0343, B:79:0x0360, B:81:0x037e, B:83:0x0384, B:85:0x0388, B:87:0x03a6, B:91:0x03af, B:95:0x03c5, B:97:0x03dc, B:99:0x040d, B:101:0x0414, B:103:0x0431, B:107:0x043a, B:106:0x0438, B:108:0x0444, B:110:0x044a, B:90:0x03ad, B:92:0x03bb, B:111:0x046c, B:113:0x0472, B:30:0x0153), top: B:154:0x0070 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i10;
        boolean z4;
        D5.c.c(this.d);
        g(c.a.f8872a.a());
        j.a aVar = ((j) this.b).f23566a.get();
        if (aVar != null) {
            aVar.onProcessorJpegFinish();
        }
        if (this.e == null || TextUtils.isEmpty(this.f23482W)) {
            String str = TextUtils.isEmpty(this.f23482W) ? this.d.f7786q : this.f23482W;
            StringBuilder sb2 = new StringBuilder("save, mData: ");
            sb2.append(this.e);
            sb2.append(", mSavePath: ");
            Log.w("ParallelSaveRequest", P.f(sb2, this.f23482W, ", savePath: ", str), new Object[0]);
            if (!TextUtils.isEmpty(str)) {
                C2862b.b().getClass();
                C2940b c2940bG = C3074b.G(str);
                Log.w("ParallelSaveRequest", "save, saveTask: " + c2940bG, new Object[0]);
                if (c2940bG != null) {
                    C3170a.c(this.f23492a, c2940bG);
                }
            }
        } else {
            Log.i("ParallelSaveRequest", "save: " + this.f23482W + " | " + this.f23481V + " | " + this.f23483Y.hashCode(), new Object[0]);
            synchronized (this.f23482W.intern()) {
                try {
                    C3074b c3074bB = C2862b.b();
                    String str2 = this.f23482W;
                    c3074bB.getClass();
                    C2940b c2940bG2 = C3074b.G(str2);
                    if (c2940bG2 == null && !C.t(Xb.t.g(new File(this.f23482W)))) {
                        if (r9.d.b() < 3) {
                            C2940b c2940b = (C2940b) C2862b.b().E(System.currentTimeMillis());
                            c2940b.d = this.f23482W;
                            Log.d("SaveTask", "setStartTime:" + ((Object) (-1L)), new Object[0]);
                            c2940b.b = -1L;
                            String applicationId = Global.getApplicationId();
                            Log.d("SaveTask", "setApplicationId: " + applicationId, new Object[0]);
                            c2940b.f24004i = applicationId;
                            C2862b.b().p(c2940b);
                        } else {
                            C3073a c3073aA = C2862b.a();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            c3073aA.getClass();
                            C2939a c2939a = new C2939a();
                            c2939a.f23998c = jCurrentTimeMillis;
                            c2939a.b = this.f23482W;
                            c2939a.d = Global.getApplicationId();
                            C2862b.a().p(c2939a);
                        }
                        Log.w("ParallelSaveRequest", "insert full size picture:" + this.f23482W, new Object[0]);
                    }
                    int i11 = this.f23497i;
                    int i12 = this.f23498j;
                    int iR = this.d.f7789r0.a(this.e).r();
                    if ((this.f23499k + iR) % 180 != 0) {
                        i12 = i11;
                        i11 = i12;
                    }
                    String strG = this.f23482W != null ? Xb.t.g(new File(this.f23482W)) : C0550d3.a(this.f23504p);
                    if (c2940bG2 == null || !c2940bG2.b()) {
                        Bb.d<byte[], Bb.b> dVarA = this.f23483Y.a(new Bb.d(this.e, d(), false, false, true));
                        byte[] bArr = dVarA.f1093a;
                        this.e = bArr;
                        if (bArr != null && !this.f23506r && dVarA.e) {
                            P9.o oVar = this.d;
                            C2877d.a aVarJ = C2877d.j(bArr, oVar == null ? null : oVar.f7789r0);
                            aVarJ.b(iR, this.f23497i, this.f23498j);
                            aVarJ.f23530c = this.f23504p;
                            aVarJ.f23539n = this.f23505q;
                            aVarJ.f23531f = this.f23503o;
                            aVarJ.f23535j = this.f23502n;
                            P9.o oVar2 = this.d;
                            aVarJ.f23538m = oVar2.f7739H;
                            aVarJ.f23547v = oVar2.f7792t;
                            this.e = aVarJ.e();
                        }
                        Uri uriA = C.a(this.f23492a, strG, this.f23504p, this.f23502n, iR, this.e, this.f23500l, i11, i12, c2940bG2 != null, c2940bG2 != null, 0L, b(), r9.d.d());
                        if (uriA != null && !C.t(strG)) {
                            if (this.f23494f) {
                                i10 = i11;
                                W3 w3D = W3.d(this.e, iR, Integer.highestOneBit((int) Math.ceil(Math.max(i11, i12) / 1080.0d)), uriA);
                                if (w3D != null) {
                                    w3D.o(this.e == null ? -1L : r5.length);
                                    ((j) this.b).u(w3D, true);
                                    z4 = true;
                                    ((j) this.b).o(2, uriA, strG, this.f23500l, false);
                                    if (c2940bG2 == null) {
                                        Log.d("ParallelSaveRequest", "algo mark: " + uriA, new Object[0]);
                                        c2940bG2.f24000c = Long.valueOf(ContentUris.parseId(uriA));
                                        C3170a.c(this.f23492a, c2940bG2);
                                        j.a aVar2 = ((j) this.b).f23566a.get();
                                        if (aVar2 != null) {
                                            aVar2.d(uriA);
                                        }
                                    } else if (!z4) {
                                        W3 w3D2 = W3.d(this.e, iR, Integer.highestOneBit((int) Math.ceil(Math.max(i10, i12) / 1080.0d)), uriA);
                                        if (w3D2 != null) {
                                            w3D2.o(this.e == null ? -1L : r3.length);
                                            ((j) this.b).u(w3D2, true);
                                        }
                                        if (r9.d.b() < 3) {
                                            q4.d.f(this.f23492a, ContentUris.parseId(uriA), this.f23482W, null, 0L, null, 0L, 0, 0, 0, null, this.f23481V);
                                        }
                                    }
                                } else {
                                    ((j) this.b).t();
                                }
                            } else {
                                i10 = i11;
                            }
                            z4 = false;
                            ((j) this.b).o(2, uriA, strG, this.f23500l, false);
                            if (c2940bG2 == null) {
                            }
                        } else if (C.t(strG)) {
                            ((j) this.b).o(3, uriA, strG, this.f23500l, false);
                        }
                    } else {
                        Log.d("ParallelSaveRequest", "algo mark: uri: " + ContentUris.withAppendedId(Uri.parse("content://com.xiaomi.camera.parallelservice.provider.SpecialTypesProvider/processing"), c2940bG2.f24000c.longValue()) + " | " + c2940bG2.d, new Object[0]);
                        Log.d("ParallelSaveRequest", "algo mark: " + this.f23499k + " | " + i11 + " | " + i12 + " | " + iR, new Object[0]);
                        Uri uriWithAppendedId = ContentUris.withAppendedId(C.i(this.f23492a, this.f23482W, false), c2940bG2.f24000c.longValue());
                        Bb.d<byte[], Bb.b> dVarA2 = this.f23483Y.a(new Bb.d(this.e, d(), false, false, true));
                        byte[] bArr2 = dVarA2.f1093a;
                        this.e = bArr2;
                        if (bArr2 != null && !this.f23506r && dVarA2.e) {
                            P9.o oVar3 = this.d;
                            C2877d.a aVarJ2 = C2877d.j(bArr2, oVar3 == null ? null : oVar3.f7789r0);
                            aVarJ2.b(iR, this.f23497i, this.f23498j);
                            aVarJ2.f23530c = this.f23504p;
                            aVarJ2.f23539n = this.f23505q;
                            aVarJ2.f23531f = this.f23503o;
                            aVarJ2.f23535j = this.f23502n;
                            P9.o oVar4 = this.d;
                            aVarJ2.f23538m = oVar4.f7739H;
                            aVarJ2.f23547v = oVar4.f7792t;
                            this.e = aVarJ2.e();
                        }
                        Uri uri = (Uri) H.f("Storage.updateImage", new B(this.f23492a, this.e, this.f23500l, uriWithAppendedId, strG, this.f23502n, iR, i11, i12, this.f23504p, b(), r9.d.d()));
                        if (uri == null || uri.equals(uriWithAppendedId)) {
                            ((j) this.b).o(2, uri, strG, this.f23500l, false);
                        } else {
                            i(iR, strG, uri, this.e);
                        }
                        ((j) this.b).z(new C0681f0(6, this, uri));
                        C3170a.c(this.f23492a, c2940bG2);
                        if (L3.b.c()) {
                            Integer num = (Integer) K.j(this.d.f7768h, I.f20864y2, 47806);
                            LogK.i("ParallelSaveRequest", "BugHunter parse errorCode = " + num);
                            if (num != null && num.intValue() != 0) {
                                String str3 = (String) K.j(this.d.f7768h, I.f20773Z1, 47806);
                                u uVar = this.b;
                                int iIntValue = num.intValue();
                                j.a aVar3 = ((j) uVar).f23566a.get();
                                if (aVar3 != null) {
                                    aVar3.h(iIntValue, str3);
                                }
                            }
                        }
                    }
                    P9.o oVar5 = this.d;
                    if (oVar5 != null && 9 != oVar5.f7760c) {
                        Ib.i iVarA = i.a.a("key_picture_save");
                        iVarA.a(this.d);
                        iVarA.d();
                        com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                        Ib.i iVarA2 = i.a.a("key_watermark_capture");
                        iVarA2.c(String.valueOf(this.d.e), "attr_time_stamp");
                        iVarA2.c((bVarA == null || bVarA.l().q().isEmpty()) ? null : bVarA.f18248f.h(), "attr_watermark_frame_color");
                        iVarA2.c(D4.l.e(bVarA), "attr_watermark_time");
                        iVarA2.c(D4.l.d(bVarA), "attr_watermark_location");
                        iVarA2.a(bVarA);
                        iVarA2.d();
                    }
                    e0.q qVarF = Z.a.f();
                    N9.f.i(19, strG, Integer.valueOf(qVarF.B(qVarF.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
                } finally {
                }
            }
        }
        P9.o oVar6 = this.d;
        if (oVar6 != null && oVar6.f7764f != 0) {
            String strValueOf = String.valueOf(V.n(System.currentTimeMillis() - this.d.f7764f));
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
            L3.l.g().d("algo_capture_total_" + this.d.f7764f, "algo_image_save_" + this.d.e, "shot_2_view_" + this.d.f7764f);
        }
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.u1()) {
            Log.d("ParallelSaveRequest", "parallel save finish, isQuickSnapshot: " + this.d.f7777l0 + ", timestamp: " + this.d.e + ", mSavePath: " + this.f23482W, new Object[0]);
            if (this.d.f7777l0) {
                AidlBGServiceClient.getInstance().setPhotoSaveCompleted(this.d.e);
            }
        }
        MIVICaptureManager.releaseUnuseEarlyImage(this.d.e);
        LogK.i("ParallelSaveRequest", "image save onFinish");
        this.e = null;
        P9.o oVar7 = this.d;
        if (oVar7 != null) {
            Log.i("ParallelSaveRequest", LogPrefixUtil.getPrefix("CAPTURE", 0, this.d.f7753W) + "saved image finished, timestamp: " + oVar7.e, new Object[0]);
            this.d.k();
            this.d = null;
        }
        ((j) this.b).q(this.f23496h);
    }
}
