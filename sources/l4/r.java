package l4;

import A.C0589l2;
import A.R2;
import A.W3;
import V0.c;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Size;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.mivi.AidlBGServiceClient;
import com.xiaomi.camera.mivi.qcom.ParallelTaskDataConverter;
import f8.C2346a;
import f8.C2347b;
import io.reactivex.schedulers.Schedulers;
import ja.C2808a;
import ja.C2809b;
import java.io.File;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import l0.C2862b;
import l4.AbstractC2874a;
import l4.C2877d;
import l4.j;
import m0.C2939a;
import m0.C2940b;
import o0.C3073a;
import o0.C3074b;
import q0.C3170a;
import vc.EnumC3506b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC2874a {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f23583Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Size f23584a0;

    @JacocoForceIgnore
    public static class a extends AbstractC2874a.AbstractC0332a {
    }

    @Override // l4.t
    public final int getSize() {
        return this.f23496h;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01c5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z4;
        int i10;
        int i11;
        P9.o oVar;
        int i12;
        Location location;
        String str;
        C3593b c3593b;
        v9.f fVar;
        final r rVar;
        P9.o oVar2;
        String str2;
        int height;
        int width;
        FutureTask futureTask;
        boolean z7;
        byte[] bArr;
        W3 w3D;
        C2808a c2808a;
        Bitmap bitmapB;
        P9.o oVar3 = this.d;
        P9.p pVar = oVar3.f7788r;
        int i13 = pVar.f7854o;
        int i14 = pVar.f7855p;
        int i15 = pVar.f7856q;
        boolean z10 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        byte[] bArr2 = c3593b2.e.J3() ? oVar3.f7780n : oVar3.f7772j;
        int i16 = pVar.f7848l;
        int i17 = pVar.f7852n;
        boolean z11 = pVar.f7826X;
        String str3 = pVar.f7817O;
        int i18 = pVar.f7862w;
        boolean z12 = !(i16 == P0.d.f6479w && i17 == P0.d.f6481y && i13 == P0.d.f6464V && i14 == P0.d.f6465W && i15 == P0.d.f6466Y) && z11;
        int width2 = pVar.f7812I.getWidth();
        int height2 = pVar.f7812I.getHeight();
        Location location2 = pVar.f7805B;
        String str4 = pVar.L;
        v9.f fVar2 = pVar.f7815M;
        int i19 = pVar.f7861v;
        StringBuilder sbB = C0589l2.b(i19, i18, "preview orientation: ", ", jpegOrientation: ", ", anchorPreview: ");
        sbB.append(z11);
        sbB.append(", isSupportJpegQuickView: ");
        sbB.append(oVar3.f7769h0);
        Log.d("PreviewSaveRequest", sbB.toString(), new Object[0]);
        String strG = Xb.t.g(new File((String) Optional.ofNullable(oVar3.f7786q).orElse("")));
        if (oVar3.f7769h0 || ((!z12 && TextUtils.isEmpty(str3)) || TextUtils.isEmpty(strG))) {
            z4 = z11;
            i10 = width2;
            i11 = i19;
            oVar = oVar3;
            i12 = height2;
            location = location2;
            str = "PreviewSaveRequest";
            c3593b = c3593b2;
            fVar = fVar2;
            rVar = this;
        } else {
            Size size = pVar.f7842i;
            i11 = i19;
            z4 = z11;
            location = location2;
            str = "PreviewSaveRequest";
            i12 = height2;
            i10 = width2;
            c3593b = c3593b2;
            fVar = fVar2;
            V0.d dVarE = AbstractC2874a.e(bArr2, size.getWidth(), size.getHeight(), pVar.f7848l, pVar.f7850m, pVar.f7852n, pVar.f7854o, pVar.f7855p, pVar.f7856q, pVar.f7857r, pVar.f7858s, pVar.f7859t, pVar.f7812I.getWidth(), pVar.f7812I.getHeight(), pVar.f7861v, pVar.f7862w, pVar.f7864y, false, pVar.f7809F, pVar.f7832c, pVar.b(), pVar.d, pVar.f7818P, pVar.f7815M, pVar.f7817O, pVar.f7819Q, true, oVar3.f7793t0.getEffectRectAttribute(), pVar.f7845j0, pVar.f7847k0, pVar.f7849l0, false);
            C2347b c2347bC = C2346a.c(bArr2);
            if (!TextUtils.isEmpty(pVar.L) && c2347bC != null) {
                c2347bC.R("algorithmComment", pVar.L);
            }
            rVar = this;
            ((j) rVar.b).v(dVarE, c2347bC, c.a.f8872a.a());
            byte[] bArrF = dVarE.f8873a;
            oVar = oVar3;
            if (oVar.f7754X) {
                P9.p pVar2 = oVar.f7788r;
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrF, 0, bArrF.length);
                if (bitmapDecodeByteArray != null && (bitmapB = r9.e.b(bitmapDecodeByteArray, pVar2.f7838g, pVar2.f7861v, oVar.f7755Y, pVar2.f7818P.b, pVar2.f7826X)) != null) {
                    R2 r22 = R2.NORMAL;
                    bArrF = C1115e.f(87, bitmapB);
                }
                bArr2 = bArrF;
            }
        }
        if (!oVar.f7769h0 && oVar.f7788r.f7829a && L9.r.c()) {
            rVar.d.j(bArr2);
            P9.o oVar4 = rVar.d;
            P9.p pVar3 = oVar4.f7788r;
            if (pVar3.f7829a) {
                TotalCaptureResult totalCaptureResult = oVar4.f7768h;
                CaptureResult captureResult = oVar4.f7770i;
                Location location3 = pVar3.f7805B;
                boolean z13 = oVar4.f7796v;
                byte[] bArrK = z13 ? Jg.i.k() : null;
                byte[] bArr3 = oVar4.f7772j;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredColorSpace = ColorSpace.get(bArrK != null ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
                Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bArr3, 0, bArr3.length, options);
                EnumC3506b enumC3506b = EnumC3506b.f29372c;
                if (totalCaptureResult == null && captureResult == null) {
                    Log.d("ExternalWatermarkProcess", "EarlyIamge imageName captureResult is null", new Object[0]);
                    c2808a = new C2808a(bitmapDecodeByteArray2, enumC3506b, oVar4.f7788r.f7860u);
                    D5.b.a().getClass();
                    D5.b.c();
                    com.android.camera.data.data.o.G();
                    c3593b.o();
                    c2808a.f23040r = com.android.camera.data.data.o.p0();
                    com.android.camera.data.data.o.z();
                    oVar2 = oVar;
                } else {
                    C2809b c2809bB = totalCaptureResult != null ? D5.c.b(totalCaptureResult) : D5.c.b(captureResult);
                    Log.d("ExternalWatermarkProcess", "EarlyIamge imageName = " + oVar4.f7753W + ", exif = " + c2809bB.toString(), new Object[0]);
                    boolean z14 = oVar4.f7788r.f7834d0;
                    boolean zP0 = com.android.camera.data.data.o.p0();
                    if (com.android.camera.data.data.o.q0()) {
                        Z.a.f().g("pref_leica100_watermark_time", true);
                        D5.b.a().getClass();
                        D5.b.e();
                        zP0 = com.android.camera.data.data.o.r0();
                    }
                    P9.p pVar4 = oVar4.f7788r;
                    long j10 = pVar4.f7811H;
                    if (j10 == 0) {
                        j10 = c2809bB.f23042a;
                    }
                    String str5 = pVar4.f7807D;
                    boolean z15 = pVar4.f7808E;
                    oVar2 = oVar;
                    C2808a c2808a2 = new C2808a(bitmapDecodeByteArray2, enumC3506b, pVar4.f7860u);
                    c2808a2.f23026a = pVar4.f7806C;
                    c2808a2.f23033k = location3;
                    c2808a2.f23034l = str5;
                    c2808a2.f23035m = z15;
                    c2808a2.f23028f = c2809bB.f23043c;
                    c2808a2.f23029g = c2809bB.d;
                    c2808a2.f23030h = j10;
                    c3593b.o();
                    c2808a2.f23031i = c2809bB.b;
                    c2808a2.f23032j = oVar4.f7740I;
                    c2808a2.f23036n = bArrK;
                    com.android.camera.data.data.o.z();
                    c2808a2.f23040r = zP0;
                    c2808a = c2808a2;
                }
                Bitmap bitmapG = D5.b.a().g(c2808a);
                R2 r23 = R2.NORMAL;
                byte[] bArrF2 = C1115e.f(87, bitmapG);
                P9.p pVar5 = oVar4.f7788r;
                int width3 = bitmapG.getWidth();
                int height3 = bitmapG.getHeight();
                pVar5.getClass();
                pVar5.f7812I = new Size(width3, height3);
                oVar4.j(bArrF2);
                oVar4.f7789r0.f7705a = z13;
            } else {
                oVar2 = oVar;
            }
            P9.o oVar5 = rVar.d;
            bArr2 = oVar5.f7772j;
            Size size2 = oVar5.f7788r.f7812I;
            str2 = str;
            Log.d(str2, "outputSize (beforeWidth=%d, beforeHeight=%d),  (waterWidth=%d, waterHeight=%d)", Integer.valueOf(i10), Integer.valueOf(i12), Integer.valueOf(size2.getWidth()), Integer.valueOf(size2.getHeight()));
            width = size2.getWidth();
            height = size2.getHeight();
        } else {
            oVar2 = oVar;
            str2 = str;
            height = i12;
            width = i10;
        }
        Log.d(str2, "reFill preview image", new Object[0]);
        rVar.e = bArr2;
        P9.o oVar6 = oVar2;
        rVar.f23494f = oVar6.f7734C;
        String str6 = oVar6.f7786q;
        rVar.f23482W = str6;
        rVar.f23504p = oVar6.f7740I;
        rVar.f23502n = location;
        rVar.f23497i = width;
        rVar.f23498j = height;
        rVar.f23499k = z4 ? i18 : i11;
        rVar.f23485w = true;
        rVar.f23486x = true;
        rVar.f23505q = str4;
        rVar.f23503o = fVar;
        if (bArr2 == null || TextUtils.isEmpty(str6)) {
            return;
        }
        String strG2 = Xb.t.g(new File(rVar.f23482W));
        e0.q qVarF = Z.a.f();
        N9.f.i(18, strG2, Integer.valueOf(qVarF.B(qVarF.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
        synchronized (rVar.f23482W.intern()) {
            try {
                C3074b c3074bB = C2862b.b();
                String str7 = rVar.f23482W;
                c3074bB.getClass();
                C2940b c2940bG = C3074b.G(str7);
                if (r9.d.b() < 3) {
                    if (c2940bG != null) {
                        Log.w("PreviewSaveRequest", "save preview: task existed! isValid = " + c2940bG.b(), new Object[0]);
                        C3170a.b(rVar.f23482W);
                        ((j) rVar.b).i();
                        return;
                    }
                } else {
                    if (c2940bG != null) {
                        Log.w("PreviewSaveRequest", "save preview: task existed! saveTask: " + c2940bG, new Object[0]);
                        return;
                    }
                    C3073a c3073aA = C2862b.a();
                    String str8 = rVar.f23482W;
                    c3073aA.getClass();
                    if (C3073a.B(str8) != null) {
                        C3073a c3073aA2 = C2862b.a();
                        String str9 = rVar.f23482W;
                        c3073aA2.getClass();
                        C2939a c2939aB = C3073a.B(str9);
                        C2862b.a().getClass();
                        Wg.b.y(c2939aB);
                        Log.w("PreviewSaveRequest", "save preview: image file already exists: " + rVar.f23482W, new Object[0]);
                        ((j) rVar.b).i();
                        return;
                    }
                }
                byte[] bArr4 = rVar.e;
                C2940b c2940b = (C2940b) C2862b.b().E(rVar.f23504p);
                c2940b.d = rVar.f23482W;
                c2940b.f24003h = rVar.f23583Z ? 1 : 0;
                String applicationId = Global.getApplicationId();
                Log.d("SaveTask", "setApplicationId: " + applicationId, new Object[0]);
                c2940b.f24004i = applicationId;
                c2940b.f24015t = AidlBGServiceClient.getInstance().getMiviBgServiceId();
                C2862b.b().p(c2940b);
                Log.d("PreviewSaveRequest", "insert preview picture: " + rVar.f23482W, new Object[0]);
                StringBuilder sb2 = new StringBuilder("mySupportAlgoUp =");
                C3593b c3593b3 = c3593b;
                sb2.append(c3593b3.e.P5());
                Log.d("PreviewSaveRequest", sb2.toString(), new Object[0]);
                if (c3593b3.e.P5()) {
                    futureTask = new FutureTask(new Callable() { // from class: l4.q
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            r rVar2 = this.f23582a;
                            rVar2.getClass();
                            int priority = Thread.currentThread().getPriority();
                            Thread.currentThread().setPriority(10);
                            if (!rVar2.f23506r) {
                                C2877d.a aVarI = C2877d.i(rVar2.e);
                                aVarI.b(rVar2.f23499k, rVar2.f23497i, rVar2.f23498j);
                                aVarI.f23530c = rVar2.f23504p;
                                aVarI.f23539n = rVar2.f23505q;
                                aVarI.f23531f = rVar2.f23503o;
                                aVarI.f23535j = rVar2.f23502n;
                                aVarI.f23537l = rVar2.d.f7789r0.f7705a ? Jg.i.k() : null;
                                aVarI.f23538m = rVar2.d.f7739H;
                                rVar2.e = aVarI.e();
                            }
                            boolean z16 = C3593b.f29847h;
                            if (C3593b.C0436b.f29857a.u1() && !rVar2.d.f7779m0) {
                                ParallelTaskDataConverter parallelTaskDataConverterInstance = ParallelTaskDataConverter.instance();
                                byte[] bArr5 = rVar2.e;
                                P9.o oVar7 = rVar2.d;
                                rVar2.e = parallelTaskDataConverterInstance.combineParallelTaskDataToSmallJpeg(bArr5, oVar7.f7753W, oVar7.f7759b0);
                            }
                            Uri uriA = C.a(rVar2.f23492a, Xb.t.g(new File(rVar2.f23482W)), rVar2.f23504p, rVar2.f23502n, rVar2.f23499k, rVar2.e, rVar2.f23500l, rVar2.f23497i, rVar2.f23498j, rVar2.f23486x, rVar2.f23583Z, rVar2.d.e, rVar2.b(), r9.d.d());
                            Thread.currentThread().setPriority(priority);
                            return uriA;
                        }
                    });
                    Bg.l.u(Schedulers.io(), futureTask);
                } else {
                    futureTask = null;
                }
                if (rVar.f23494f) {
                    if (((j) rVar.b).m(rVar.f23485w)) {
                        int iCeil = (int) Math.ceil(Math.max(rVar.f23497i, rVar.f23498j) / 1080.0d);
                        int i20 = rVar.f23497i;
                        int i21 = rVar.f23498j;
                        Size size3 = rVar.f23584a0;
                        int iHighestOneBit = (i20 == size3.getWidth() && i21 == size3.getHeight()) ? 2 : Integer.highestOneBit(iCeil);
                        LogK.i("PreviewSaveRequest", "image save try to create thumbnail, mOrientation = " + rVar.f23499k);
                        bArr = null;
                        w3D = W3.d(bArr4, rVar.f23499k, iHighestOneBit, null);
                        if (w3D != null) {
                            w3D.d = true;
                            w3D.f197n = rVar.d.f7777l0;
                            z7 = true;
                            ((j) rVar.b).u(w3D, true);
                            if (r9.e.f27884i && r9.e.i()) {
                                Bitmap bitmap = w3D.b;
                                kotlin.jvm.internal.l.f(bitmap, "<this>");
                                r9.e.m("early_image_bitmap_" + w3D.b.getWidth() + CloudFilterItem.FILTER_TYPE_ALL + w3D.b.getHeight() + "_" + rVar.d.f7753W, C1115e.f(100, bitmap));
                            }
                        } else {
                            z7 = true;
                            ((j) rVar.b).t();
                        }
                    } else {
                        z7 = true;
                        bArr = null;
                        w3D = null;
                    }
                }
                Uri uri = (Uri) futureTask.get();
                j.a aVar = ((j) rVar.b).f23566a.get();
                if (aVar != null) {
                    aVar.d(uri);
                }
                byte[] bArrK2 = rVar.d.f7789r0.f7705a ? Jg.i.k() : bArr;
                boolean z16 = (bArrK2 == null || bArrK2.length <= 0) ? false : z7;
                if (w3D != null) {
                    w3D.q(uri);
                    w3D.f198o = Boolean.valueOf(z16);
                }
                Log.i("PreviewSaveRequest", "image save try to create thumbnail", new Object[0]);
                Bg.l.u(Schedulers.io(), new Be.f(rVar, w3D, uri));
            } catch (Exception e) {
                Log.w("PreviewSaveRequest", e);
                throw new RuntimeException(e);
            } finally {
            }
        }
    }
}
