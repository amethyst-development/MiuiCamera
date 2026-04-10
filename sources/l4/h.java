package l4;

import A.B2;
import A.C0550d3;
import A.C0589l2;
import A.H0;
import A.M2;
import A.N2;
import A.O;
import A.W3;
import Eg.V;
import Ib.i;
import P5.L;
import P5.M;
import V0.c;
import Xb.H;
import android.annotation.SuppressLint;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Size;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.AmbilightModule;
import com.xiaomi.camera.bean.CloudWmAttribute;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import com.xiaomi.libyuv.YuvUtils;
import f8.C2347b;
import ja.C2808a;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Locale;
import ka.C2844b;
import l4.AbstractC2874a;
import l4.C2877d;
import ma.C2972a;
import n9.C3012E;
import n9.I;
import r9.f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class h extends AbstractC2874a {

    @JacocoForceIgnore
    public static class a extends AbstractC2874a.AbstractC0332a {
    }

    @Override // l4.t
    public final int getSize() {
        return this.f23496h;
    }

    @Override // l4.AbstractC2874a
    public final byte[] h(byte[] bArr, P9.o oVar) {
        TotalCaptureResult totalCaptureResult;
        if (oVar != null && (totalCaptureResult = oVar.f7768h) != null && C3594c.f29863i) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (!c3593b.B1() && !c3593b.x1()) {
                Log.d("ImageSaveRequest", "populateExif: E", new Object[0]);
                this.f23506r = true;
                int width = oVar.f7788r.f7812I.getWidth();
                int height = oVar.f7788r.f7812I.getHeight();
                P9.p pVar = oVar.f7788r;
                int i10 = pVar.f7862w;
                long j10 = oVar.f7740I;
                Location location = pVar.f7805B;
                C2877d.a aVarI = C2877d.i(bArr);
                aVarI.b(i10, width, height);
                aVarI.f23530c = j10;
                P9.p pVar2 = oVar.f7788r;
                aVarI.f23539n = pVar2.L;
                aVarI.f23531f = pVar2.f7815M;
                aVarI.f23535j = location;
                aVarI.a(totalCaptureResult);
                aVarI.f23537l = null;
                aVarI.f23538m = oVar.f7739H;
                byte[] bArrE = aVarI.e();
                Log.d("ImageSaveRequest", "populateExif: X", new Object[0]);
                return bArrE;
            }
        }
        return bArr;
    }

    @SuppressLint({"SwitchIntDef"})
    public void i() {
        String str;
        String str2;
        String str3;
        int i10;
        P9.o oVar;
        String str4;
        int i11;
        int i12;
        CaptureResult captureResult;
        int i13;
        CloudWmAttribute cloudWmAttribute;
        byte[] bArr;
        int i14;
        boolean z4;
        int i15;
        CloudWmAttribute cloudWmAttribute2;
        byte[] bArr2;
        P9.o oVar2;
        int i16;
        int i17;
        int i18;
        String str5;
        h hVar;
        if (this.d == null) {
            Log.v("ImageSaveRequest", "mParallelTaskData is null, ignore");
            return;
        }
        Log.d("ImageSaveRequest", "parserParallelTaskData: hashcode = " + this.d.hashCode() + ", savePath = " + this.d.f7786q + ", parallelType = " + this.d.f7760c, new Object[0]);
        P9.o oVar3 = this.d;
        int i19 = oVar3.f7760c;
        if (i19 != -4) {
            if (i19 != 9) {
                if (i19 == 12) {
                    P9.p pVar = oVar3.f7788r;
                    byte[] bArr3 = oVar3.f7772j;
                    int width = pVar.f7812I.getWidth();
                    int height = pVar.f7812I.getHeight();
                    int i20 = pVar.f7862w;
                    int iR = oVar3.f7789r0.a(bArr3).r();
                    String strA = C0550d3.a(System.currentTimeMillis());
                    boolean z7 = (iR + i20) % 180 == 0;
                    int i21 = z7 ? width : height;
                    int i22 = z7 ? height : width;
                    if (pVar.f7848l != P0.d.f6479w) {
                        Size size = pVar.f7842i;
                        i18 = i20;
                        i17 = height;
                        i16 = width;
                        oVar2 = oVar3;
                        str5 = strA;
                        V0.d dVarE = AbstractC2874a.e(bArr3, size.getWidth(), size.getHeight(), pVar.f7848l, pVar.f7850m, pVar.f7852n, pVar.f7854o, pVar.f7855p, pVar.f7856q, pVar.f7857r, pVar.f7858s, pVar.f7859t, i21, i22, pVar.f7865z, pVar.f7862w, pVar.f7864y, false, pVar.f7809F, pVar.f7832c, pVar.b(), pVar.d, pVar.f7818P, pVar.f7815M, pVar.f7817O, pVar.f7819Q, false, oVar3.f7793t0.getEffectRectAttribute(), pVar.f7845j0, pVar.f7847k0, pVar.f7849l0, false);
                        hVar = this;
                        C2347b c2347bA = hVar.d.f7789r0.a(bArr3);
                        if (!TextUtils.isEmpty(pVar.L)) {
                            c2347bA.R("algorithmComment", pVar.L);
                        }
                        ((j) hVar.b).v(dVarE, c2347bA, c.a.f8872a.a());
                    } else {
                        oVar2 = oVar3;
                        i16 = width;
                        i17 = height;
                        i18 = i20;
                        str5 = strA;
                        hVar = this;
                    }
                    hVar.e = bArr3;
                    P9.o oVar4 = oVar2;
                    hVar.f23494f = oVar4.f7734C;
                    hVar.f23484u = str5;
                    hVar.f23504p = oVar4.f7740I;
                    hVar.f23493c = null;
                    hVar.f23502n = null;
                    hVar.f23497i = i16;
                    hVar.f23498j = i17;
                    hVar.f23499k = i18;
                    hVar.f23485w = true;
                    hVar.f23486x = false;
                    hVar.f23505q = AmbilightModule.ALGO_XML_FOLDER_NAME;
                    hVar.f23503o = pVar.f7815M;
                    hVar.f23487y = oVar4.f7790s;
                    return;
                }
                if (i19 != 17 && i19 != 103) {
                    g(c.a.f8872a.a());
                    return;
                }
            }
            P9.p pVar2 = oVar3.f7788r;
            Log.d("ImageSaveRequest", "insertParallelBurstTask: path=" + oVar3.f7786q, new Object[0]);
            if (oVar3.f7786q == null) {
                Log.e("ImageSaveRequest", "insertParallelBurstTask:ignore save", new Object[0]);
                return;
            }
            byte[] bArrH = h(oVar3.f7772j, oVar3);
            P9.h hVar2 = oVar3.f7789r0;
            C2347b c2347bA2 = hVar2.a(bArrH);
            int width2 = pVar2.f7844j.getWidth();
            int height2 = pVar2.f7844j.getHeight();
            Long l8 = C2877d.b;
            int iR2 = c2347bA2.r();
            int i23 = pVar2.f7862w;
            Locale locale = Locale.ENGLISH;
            Log.d("ImageSaveRequest", O.c(C0589l2.b(width2, height2, "insertParallelBurstTask: ", " x ", ", "), i23, iR2, " : "), new Object[0]);
            if ((i23 + iR2) % 180 == 0) {
                i14 = width2;
            } else {
                i14 = height2;
                height2 = width2;
            }
            Log.d("ImageSaveRequest", B2.e(i14, height2, "insertParallelBurstTask: result = ", "x"), new Object[0]);
            String strG = Xb.t.g(new File(oVar3.f7786q));
            Log.d("ImageSaveRequest", "insertParallelBurstTask: ".concat(strG), new Object[0]);
            boolean z10 = oVar3.f7734C;
            if (pVar2.b && (cloudWmAttribute2 = pVar2.f7851m0) != null && (bArr2 = cloudWmAttribute2.mUserConfigData) != null && bArr2.length > 0) {
                c2347bA2.T(bArr2);
            }
            r9.f fVar = new r9.f(c2347bA2, bArrH);
            P9.p pVar3 = oVar3.f7788r;
            if (pVar2.b) {
                com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                I i24 = bVarA != null ? bVarA.f18248f : null;
                String strM = i24 != null ? i24.m() : null;
                z4 = z10;
                i15 = iR2;
                fVar.c(pVar2.f7862w, pVar2.f7863x, pVar3.f7837f0, pVar3.f7839g0, strM != null && ("location_latlng_switch".equals(strM) || "location_latlng".equals(strM)), (i24 == null || i24.q() == null || !i24.q().booleanValue()) ? false : true, pVar3.f7841h0, false);
            } else {
                z4 = z10;
                i15 = iR2;
            }
            f.a aVarI = fVar.i();
            if (aVarI.f27888a) {
                hVar2.b = null;
            }
            this.e = aVarI.b;
            this.f23494f = oVar3.f7734C;
            this.f23484u = strG;
            this.f23504p = oVar3.f7740I;
            this.f23493c = null;
            this.f23502n = pVar2.f7805B;
            this.f23497i = i14;
            this.f23498j = height2;
            this.f23499k = i15;
            this.f23485w = z4;
            this.f23486x = true;
            this.f23505q = pVar2.L;
            this.f23503o = pVar2.f7815M;
            this.f23487y = -1;
            return;
        }
        h hVar3 = this;
        P9.p pVar4 = oVar3.f7788r;
        byte[] bArr4 = oVar3.f7772j;
        int width3 = pVar4.f7812I.getWidth();
        int height3 = pVar4.f7812I.getHeight();
        int i25 = pVar4.f7862w;
        boolean zIsHasEffect = oVar3.f7793t0.isHasEffect();
        String strA2 = C0550d3.a(System.currentTimeMillis());
        if (pVar4.c()) {
            boolean z11 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
        }
        Log.d("ImageSaveRequest", "parserMimojiCaptureTask: hasEffect = " + zIsHasEffect + ", hasWaterMark = false", new Object[0]);
        if (zIsHasEffect) {
            Size size2 = pVar4.f7842i;
            str = "ImageSaveRequest";
            str2 = "location_latlng";
            str3 = "location_latlng_switch";
            i10 = width3;
            oVar = oVar3;
            str4 = strA2;
            i11 = i25;
            i12 = height3;
            V0.d dVarE2 = AbstractC2874a.e(bArr4, size2.getWidth(), size2.getHeight(), pVar4.f7848l, pVar4.f7850m, pVar4.f7852n, pVar4.f7854o, pVar4.f7855p, pVar4.f7856q, pVar4.f7857r, pVar4.f7858s, pVar4.f7859t, i10, i12, pVar4.f7865z, pVar4.f7862w, pVar4.f7864y, false, pVar4.f7809F, pVar4.f7832c, pVar4.b(), pVar4.d, pVar4.f7818P, pVar4.f7815M, pVar4.f7817O, pVar4.f7819Q, false, oVar3.f7793t0.getEffectRectAttribute(), pVar4.f7845j0, pVar4.f7847k0, pVar4.f7849l0, false);
            hVar3 = this;
            C2347b c2347bA3 = hVar3.d.f7789r0.a(bArr4);
            if (!TextUtils.isEmpty(pVar4.L)) {
                c2347bA3.R("algorithmComment", pVar4.L);
            }
            ((j) hVar3.b).v(dVarE2, c2347bA3, c.a.f8872a.a());
            bArr4 = dVarE2.f8873a;
            byte[] bArr5 = dVarE2.b.b.f8893k;
        } else {
            oVar = oVar3;
            str = "ImageSaveRequest";
            i10 = width3;
            str2 = "location_latlng";
            str3 = "location_latlng_switch";
            str4 = strA2;
            i11 = i25;
            i12 = height3;
        }
        hVar3.e = bArr4;
        P9.o oVar5 = oVar;
        hVar3.f23494f = oVar5.f7734C;
        String str6 = str4;
        hVar3.f23484u = str6;
        hVar3.f23504p = oVar5.f7740I;
        hVar3.f23493c = null;
        hVar3.f23502n = pVar4.f7805B;
        hVar3.f23497i = i10;
        hVar3.f23498j = i12;
        hVar3.f23499k = i11;
        hVar3.f23485w = true;
        hVar3.f23486x = false;
        hVar3.f23505q = "mimoji";
        hVar3.f23503o = pVar4.f7815M;
        hVar3.f23487y = oVar5.f7790s;
        if (oVar5.f7788r.b && (captureResult = oVar5.f7770i) != null) {
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr4, 0, bArr4.length);
            int width4 = bitmapDecodeByteArray.getWidth();
            int height4 = bitmapDecodeByteArray.getHeight();
            C2844b c2844b = C2844b.a.f23291a;
            byte[] bArrB = c2844b.b(bitmapDecodeByteArray.getByteCount());
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrB);
            bitmapDecodeByteArray.copyPixelsToBuffer(byteBufferWrap);
            byte[] bArrB2 = c2844b.b(((width4 * height4) * 3) / 2);
            YuvUtils.RGBAToI420(byteBufferWrap.array(), bArrB2, width4, height4);
            c2844b.c(bArrB);
            ja.f fVar2 = new ja.f(bArrB2, width4, height4);
            Long l10 = (Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
            Float f10 = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
            long jLongValue = l10 == null ? 0L : l10.longValue();
            float fFloatValue = f10 == null ? 0.0f : f10.floatValue();
            int iB = L.b(captureResult);
            short sRound = (short) Math.round(M.c(captureResult));
            int i26 = hVar3.f23499k;
            C2808a c2808a = new C2808a(fVar2, i26);
            c2808a.f23028f = sRound;
            c2808a.f23029g = fFloatValue;
            c2808a.f23030h = jLongValue;
            c2808a.f23032j = oVar5.f7740I;
            c2808a.f23031i = iB;
            P9.p pVar5 = oVar5.f7788r;
            c2808a.f23026a = pVar5.f7806C;
            c2808a.f23033k = pVar5.f7805B;
            c2808a.f23034l = pVar5.f7807D;
            c2808a.f23035m = pVar5.f7808E;
            int i27 = pVar5.f7819Q;
            ja.f fVarH = D5.b.a().h(c2808a, true, i27);
            int i28 = fVarH.d;
            byte[] bArr6 = fVarH.f23047a;
            byte[] bArrA = i28 == 0 ? fVarH.a(i27) : bArr6;
            String str7 = c2808a.f23037o;
            int i29 = fVarH.b;
            int i30 = fVarH.f23048c;
            C2972a.a(str7, "mimoji_final", bArr6, i29, i30);
            P9.p pVar6 = oVar5.f7788r;
            C2347b c2347bA4 = oVar5.f7789r0.a(bArrA);
            if (pVar6.b && (cloudWmAttribute = pVar6.f7851m0) != null && (bArr = cloudWmAttribute.mUserConfigData) != null && bArr.length > 0) {
                c2347bA4.T(bArr);
            }
            r9.f fVar3 = new r9.f(c2347bA4, bArrA);
            com.xiaomi.cam.watermark.b bVarA2 = C3012E.f26691a.a();
            I i31 = bVarA2 != null ? bVarA2.f18248f : null;
            String strM2 = i31 != null ? i31.m() : null;
            fVar3.c(i26, pVar6.f7863x, c2808a.f23038p, c2808a.f23039q, strM2 != null && (str3.equals(strM2) || str2.equals(strM2)), (i31 == null || i31.q() == null || !i31.q().booleanValue()) ? false : true, pVar6.f7841h0, false);
            byte[] bArr7 = fVar3.i().b;
            if (bArr7.length < bArrA.length) {
                String strG2 = N2.g("mimojiCloudWm Failed to compose main sub photos: ", str6);
                i13 = 0;
                Log.e(str, strG2, new Object[0]);
            } else {
                i13 = 0;
                bArrA = bArr7;
            }
            hVar3.e = bArrA;
            hVar3.f23499k = i13;
            hVar3.f23497i = i29;
            hVar3.f23498j = i30;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02cf  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri uri;
        Uri uriA;
        boolean z4;
        P9.o oVar;
        P9.o oVar2;
        D5.c.c(this.d);
        i();
        Uri uri2 = this.f23493c;
        String str = this.f23505q;
        boolean z7 = str != null && str.equals("mimoji");
        if (this.e == null || (this.f23506r && !z7)) {
            Log.e("ImageSaveRequest", "save with null jpeg data!", new Object[0]);
        } else {
            String str2 = this.f23484u;
            boolean zContains = str2 != null ? str2.contains("BURST") : false;
            byte[] bArr = this.e;
            P9.o oVar3 = this.d;
            C2877d.a aVarJ = C2877d.j(bArr, oVar3 == null ? null : oVar3.f7789r0);
            aVarJ.b(this.f23499k, this.f23497i, this.f23498j);
            aVarJ.f23530c = this.f23504p;
            aVarJ.f23539n = this.f23505q;
            aVarJ.f23531f = this.f23503o;
            aVarJ.f23535j = this.f23502n;
            aVarJ.f23538m = -1;
            if (zContains) {
                C2347b c2347b = aVarJ.b;
                c2347b.V(null);
                c2347b.L(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT);
                c2347b.L(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
            }
            this.e = aVarJ.e();
        }
        int iB = b();
        Uri uri3 = this.f23493c;
        if (uri3 != null) {
            Application application = this.f23492a;
            byte[] bArr2 = this.e;
            String str3 = this.f23484u;
            Location location = this.f23502n;
            int i10 = this.f23499k;
            int i11 = this.f23497i;
            int i12 = this.f23498j;
            long j10 = this.f23504p;
            boolean zD = r9.d.d();
            boolean z10 = this.f23500l;
            String str4 = C.f23450a;
            Uri uri4 = (Uri) H.f("Storage.updateImage", new B(application, bArr2, z10, uri3, str3, location, i10, i11, i12, j10, iB, zD));
            uriA = uri4 != null ? uri4 : uri2;
        } else {
            byte[] bArr3 = this.e;
            if (bArr3 == null) {
                uri = uri2;
                C.g(this.f23492a);
                if (!this.f23494f) {
                    z4 = ((j) this.b).m(this.f23485w);
                }
                if (this.f23493c == null) {
                    if (z4) {
                        int iHighestOneBit = Integer.highestOneBit((int) Math.ceil(Math.max(this.f23497i, this.f23498j) / 1080.0d));
                        Log.d("ImageSaveRequest", "image save try to create thumbnail", new Object[0]);
                        byte[] bArr4 = this.e;
                        W3 w3D = bArr4 == null ? null : W3.d(bArr4, this.f23499k, iHighestOneBit, uri);
                        if (w3D != null) {
                            w3D.o(this.e.length);
                            ((j) this.b).u(w3D, true);
                        } else {
                            ((j) this.b).t();
                        }
                        ((j) this.b).n(new n4.a());
                    } else {
                        ((j) this.b).z(new S0.d(2, this, uri));
                        byte[] data = this.e;
                        kotlin.jvm.internal.l.f(data, "data");
                        ((j) this.b).n(new n4.b());
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ((j) this.b).o(2, uri, this.f23484u, this.f23500l, false);
                    P9.o oVar4 = this.d;
                    if (oVar4 != null) {
                        long j11 = oVar4.f7764f;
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
                    M2.g("ImageSaveRequest", "ImageSaveRequest: image save finished");
                    if (this.d != null) {
                        Log.i("ImageSaveRequest", LogPrefixUtil.getPrefix("CAPTURE", 0, this.d.f7753W) + "saved image finished, timestamp: " + this.d.e + ", title:" + this.f23484u, new Object[0]);
                    } else {
                        Log.i("ImageSaveRequest", "saved image finished mParallelTaskData is null", new Object[0]);
                    }
                } else if (C.t(this.f23484u)) {
                    ((j) this.b).o(3, null, this.f23484u, this.f23500l, false);
                } else {
                    Log.e("ImageSaveRequest", "image save failed", new Object[0]);
                    if (z4) {
                        ((j) this.b).t();
                    } else {
                        Log.e("ImageSaveRequest", "set mWaitingForUri is false", new Object[0]);
                        ((j) this.b).z(new H0(this, 28));
                    }
                }
                oVar = this.d;
                if (oVar != null && 9 != oVar.f7760c) {
                    Ib.i iVarA = i.a.a("key_picture_save");
                    iVarA.a(this.d);
                    iVarA.d();
                    com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                    Ib.i iVarA2 = i.a.a("key_watermark_capture");
                    iVarA2.c(String.valueOf(this.d.e), "attr_time_stamp");
                    iVarA2.c((bVarA != null || bVarA.l().q().isEmpty()) ? null : bVarA.f18248f.h(), "attr_watermark_frame_color");
                    iVarA2.c(D4.l.e(bVarA), "attr_watermark_time");
                    iVarA2.c(D4.l.d(bVarA), "attr_watermark_location");
                    iVarA2.a(bVarA);
                    iVarA2.d();
                }
                LogK.i("ImageSaveRequest", "image save onFinish");
                this.e = null;
                oVar2 = this.d;
                if (oVar2 != null) {
                    oVar2.k();
                    L3.l.g().d("algo_capture_total_" + this.d.f7764f, "algo_image_save_" + this.d.e, "shot_2_view_" + this.d.f7764f);
                    this.d = null;
                }
                ((j) this.b).q(this.f23496h);
            }
            uriA = C.a(this.f23492a, this.f23484u, this.f23504p, this.f23502n, this.f23499k, bArr3, this.f23500l, this.f23497i, this.f23498j, false, this.f23486x, 0L, iB, r9.d.d());
            this.f23493c = uriA;
        }
        uri = uriA;
        C.g(this.f23492a);
        if (!this.f23494f) {
        }
        if (this.f23493c == null) {
        }
        oVar = this.d;
        if (oVar != null) {
            Ib.i iVarA3 = i.a.a("key_picture_save");
            iVarA3.a(this.d);
            iVarA3.d();
            com.xiaomi.cam.watermark.b bVarA2 = C3012E.f26691a.a();
            Ib.i iVarA22 = i.a.a("key_watermark_capture");
            iVarA22.c(String.valueOf(this.d.e), "attr_time_stamp");
            if (bVarA2 != null) {
                iVarA22.c((bVarA2 != null || bVarA2.l().q().isEmpty()) ? null : bVarA2.f18248f.h(), "attr_watermark_frame_color");
                iVarA22.c(D4.l.e(bVarA2), "attr_watermark_time");
                iVarA22.c(D4.l.d(bVarA2), "attr_watermark_location");
                iVarA22.a(bVarA2);
                iVarA22.d();
            }
        }
        LogK.i("ImageSaveRequest", "image save onFinish");
        this.e = null;
        oVar2 = this.d;
        if (oVar2 != null) {
        }
        ((j) this.b).q(this.f23496h);
    }
}
