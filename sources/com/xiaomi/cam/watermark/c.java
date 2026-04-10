package com.xiaomi.cam.watermark;

import A.C0542c0;
import A.C0589l2;
import A.N2;
import Ae.a;
import Bc.a;
import Cg.g;
import Eg.J;
import Wb.f;
import We.j;
import We.s;
import Xe.m;
import Xe.u;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.Size;
import androidx.core.view.ViewCompat;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.offline.DownloadService;
import com.market.sdk.utils.Constants$Properties;
import com.xiaomi.cam.watermark.a;
import com.xiaomi.onetrack.api.al;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import miuix.smartaction.SmartAction;
import n9.C3016a;
import n9.p;
import rf.C3247e;
import uc.v;
import vc.EnumC3505a;
import vc.EnumC3506b;
import ve.C3508a;
import ve.h;
import ve.k;
import ve.n;
import ve.o;
import wc.C3599a;
import xc.e;
import yc.C3719a;
import zc.C3777f;
import zc.C3778g;
import zc.C3785n;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18253a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18254c;
    public String d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f18257h;

    public final C3508a a(Context context, Bitmap bitmap, EnumC3506b enumC3506b, int i10, v vVar, String str, C3778g c3778g, boolean z4, PorterDuff.Mode mode) throws Throwable {
        e eVar = vVar.b;
        String str2 = vVar.f28812c.f30047m;
        if (str2 == null) {
            l.n("position");
            throw null;
        }
        this.f18253a = str2;
        this.b = vVar.f28819l;
        this.f18254c = vVar.f28820m;
        this.d = vVar.f28817j;
        this.e = vVar.f28818k;
        this.f18255f = "cn".equalsIgnoreCase(f.b(Constants$Properties.RO_MIUI_BUILD_REGION, "cn"));
        this.f18256g = i10;
        int i11 = Ae.a.f918a;
        C3508a c3508aD = d(context, bitmap, enumC3506b, eVar, c3778g, str, a.C0002a.b(bitmap.getWidth(), bitmap.getHeight()), null, "", z4, mode);
        l.d(c3508aD, "null cannot be cast to non-null type com.xiaomi.pendant.Pendant");
        return c3508aD;
    }

    public final Bitmap b(Context context, Bitmap srcBitmap, EnumC3506b enumC3506b, int i10, v watermarkConfig, String folderPath, boolean z4, PorterDuff.Mode mode) {
        l.f(context, "context");
        l.f(srcBitmap, "srcBitmap");
        l.f(watermarkConfig, "watermarkConfig");
        l.f(folderPath, "folderPath");
        try {
            this.f18257h = watermarkConfig.f28812c.a();
            C3778g c3778gC = watermarkConfig.m().c();
            ve.e eVar = (ve.e) C3508a.l(new n(360 - i10), -1, -1, 0, 0, 0, 28);
            eVar.o(a(context, srcBitmap, enumC3506b, i10, watermarkConfig, folderPath, c3778gC, z4, mode));
            return C3508a.j(eVar, null, srcBitmap.getColorSpace(), 0, 0, 29);
        } catch (Exception e) {
            String str = this.f18257h;
            if (str == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.n("WatermarkProcessor", str + " createWaterBitmap Exception: " + e.getMessage(), null);
            return srcBitmap;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v103, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r0v104, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r0v105, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r0v19, resolved type: A */
    /* JADX DEBUG: Multi-variable search result rejected for r0v26, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r0v27, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: A */
    /* JADX DEBUG: Multi-variable search result rejected for r0v48, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r0v55, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r0v63, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: B */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: B */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: boolean */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x07f6 A[PHI: r3 r12 r18 r20 r21
      0x07f6: PHI (r3v11 java.lang.String) = (r3v12 java.lang.String), (r3v14 java.lang.String), (r3v15 java.lang.String) binds: [B:18:0x00aa, B:303:0x07c1, B:286:0x073e] A[DONT_GENERATE, DONT_INLINE]
      0x07f6: PHI (r12v5 int) = (r12v6 int), (r12v7 int), (r12v8 int) binds: [B:18:0x00aa, B:303:0x07c1, B:286:0x073e] A[DONT_GENERATE, DONT_INLINE]
      0x07f6: PHI (r18v5 int) = (r18v6 int), (r18v7 int), (r18v7 int) binds: [B:18:0x00aa, B:303:0x07c1, B:286:0x073e] A[DONT_GENERATE, DONT_INLINE]
      0x07f6: PHI (r20v2 java.lang.String) = (r20v3 java.lang.String), (r20v4 java.lang.String), (r20v5 java.lang.String) binds: [B:18:0x00aa, B:303:0x07c1, B:286:0x073e] A[DONT_GENERATE, DONT_INLINE]
      0x07f6: PHI (r21v5 java.lang.String) = (r21v6 java.lang.String), (r21v7 java.lang.String), (r21v8 java.lang.String) binds: [B:18:0x00aa, B:303:0x07c1, B:286:0x073e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x08d9  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x02c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:425:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ve.c c(Context context, C3777f c3777f, Bitmap bitmap, EnumC3506b enumC3506b, e eVar, String str, float f10, String str2, boolean z4, PorterDuff.Mode mode) throws Throwable {
        C3777f c3777f2;
        int i10;
        String str3;
        String str4;
        int i11;
        int i12;
        j jVar;
        Bitmap bitmap2;
        int width;
        int i13;
        int height;
        String str5;
        Bitmap bitmapDecodeFile;
        Size size;
        String str6;
        C3719a.C0452a next;
        int width2;
        int height2;
        int i14;
        int iE;
        int i15;
        int iE2;
        Object obj;
        Integer numE;
        Integer numE2;
        Integer numE3;
        Object obj2;
        Integer numE4;
        Integer numE5;
        C3719a.C0452a next2;
        C3719a.C0452a next3;
        String str7;
        String str8;
        String str9;
        Throwable th2;
        InputStream inputStream;
        InputStream inputStreamOpen;
        Object objDecodeFile;
        C3719a.C0452a next4;
        c cVar = this;
        if (!c3777f.d) {
            String str10 = cVar.f18257h;
            if (str10 == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l("WatermarkProcessor", str10 + " " + c3777f.g() + " is not enabled");
            return null;
        }
        int i16 = cVar.f18256g;
        if (c3777f.h().length() > 0) {
            LinkedHashMap linkedHashMapI = p.i(c3777f.h());
            String str11 = cVar.f18257h;
            if (str11 == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l("WatermarkProcessor", str11 + " loadAndScaleImage viewId: " + c3777f.g() + "  imagePath: " + c3777f.h() + " pathMap: " + linkedHashMapI);
            String str12 = (String) linkedHashMapI.get("pathType");
            if (str12 != null) {
                i10 = i16;
                switch (str12.hashCode()) {
                    case -1331586071:
                        str5 = "mDeviceLogo";
                        str3 = "mWmDec";
                        str4 = "WatermarkProcessor";
                        i12 = 1;
                        if (str12.equals("direct")) {
                            String filePath = str + "/" + linkedHashMapI.get(al.f19770I);
                            l.f(filePath, "filePath");
                            try {
                                if (new File(filePath).exists()) {
                                    bitmapDecodeFile = BitmapFactory.decodeFile(filePath);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            if (bitmapDecodeFile != 0) {
                                g gVar = Bc.a.f1095a;
                                Size size2 = new Size(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight());
                                c3777f2 = c3777f;
                                int iDoubleValue = (int) c3777f2.f30695s.f9910a.doubleValue();
                                int iDoubleValue2 = (int) c3777f2.f30693q.f9910a.doubleValue();
                                size = (iDoubleValue <= 0 || iDoubleValue2 <= 0) ? (iDoubleValue2 <= 0 || iDoubleValue != 0) ? (iDoubleValue <= 0 || iDoubleValue2 != 0) ? new Size(iDoubleValue, iDoubleValue2) : new Size(iDoubleValue, (size2.getHeight() * iDoubleValue) / size2.getWidth()) : new Size((size2.getWidth() * iDoubleValue2) / size2.getHeight(), iDoubleValue2) : new Size(iDoubleValue, iDoubleValue2);
                                i11 = 0;
                            } else {
                                c3777f2 = c3777f;
                                String str13 = cVar.f18257h;
                                if (str13 == null) {
                                    l.n(str3);
                                    throw null;
                                }
                                String str14 = cVar.b;
                                if (str14 == null) {
                                    l.n(str5);
                                    throw null;
                                }
                                Ag.a.l(str4, str13 + " loadAndScaleImage bitmap is null. mDeviceLogo:" + str14);
                                i11 = 0;
                                size = new Size(0, 0);
                            }
                            jVar = new j(size, bitmapDecodeFile);
                        } else {
                            str6 = cVar.f18257h;
                            if (str6 != null) {
                                l.n(str3);
                                throw null;
                            }
                            Ag.a.l(str4, str6.concat(" loadAndScaleImage pathType error"));
                        }
                        bitmapDecodeFile = 0;
                        if (bitmapDecodeFile != 0) {
                        }
                        jVar = new j(size, bitmapDecodeFile);
                        break;
                    case -906021636:
                        str5 = "mDeviceLogo";
                        str3 = "mWmDec";
                        str4 = "WatermarkProcessor";
                        i12 = 1;
                        if (str12.equals(SmartAction.Feature.SELECT)) {
                            Iterator<C3719a.C0452a> it = eVar.b.b.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next.f30386a.equals(str2)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            l.c(next);
                            Object obj3 = linkedHashMapI.get(al.f19770I);
                            Object obj4 = linkedHashMapI.get(DownloadService.KEY_FOREGROUND);
                            l.c(obj4);
                            String filePath2 = str + "/" + obj3 + "_" + ((Object) next.f30389g.get(Integer.parseInt((String) obj4))) + ".webp";
                            l.f(filePath2, "filePath");
                            try {
                                if (new File(filePath2).exists()) {
                                    bitmapDecodeFile = BitmapFactory.decodeFile(filePath2);
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            if (bitmapDecodeFile != 0) {
                            }
                            jVar = new j(size, bitmapDecodeFile);
                            break;
                        }
                        bitmapDecodeFile = 0;
                        if (bitmapDecodeFile != 0) {
                        }
                        jVar = new j(size, bitmapDecodeFile);
                        break;
                    case -774724365:
                        if (str12.equals("colorChartBuild")) {
                            String str15 = (String) linkedHashMapI.get("type");
                            boolean zA = l.a(str15, "circle");
                            EnumC3506b enumC3506b2 = EnumC3506b.f29372c;
                            str5 = "mDeviceLogo";
                            str3 = "mWmDec";
                            if (zA) {
                                Object obj5 = linkedHashMapI.get("num");
                                l.c(obj5);
                                int i17 = Integer.parseInt((String) obj5);
                                String str16 = (String) linkedHashMapI.get("space");
                                int iIntValue = (int) (((str16 == null || (numE5 = Cg.l.E(str16)) == null) ? 0 : numE5.intValue()) * f10);
                                String str17 = (String) linkedHashMapI.get("radius");
                                int iIntValue2 = (int) (((str17 == null || (numE4 = Cg.l.E(str17)) == null) ? 0 : numE4.intValue()) * f10);
                                if (enumC3506b == enumC3506b2) {
                                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(C0542c0.e(i17, 1, iIntValue, i17 * iIntValue2 * 2), iIntValue2 * 2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                                    Paint paint = new Paint();
                                    paint.setStyle(Paint.Style.FILL);
                                    paint.setAntiAlias(true);
                                    paint.setColor(Color.parseColor("#FFEFEFEF"));
                                    if (i17 >= 0) {
                                        int i18 = 0;
                                        while (true) {
                                            float f11 = iIntValue2;
                                            canvas.drawCircle(((r5 + iIntValue) * i18) + f11, f11, f11, paint);
                                            if (i18 != i17) {
                                                i18++;
                                            }
                                        }
                                    }
                                    obj2 = bitmapCreateBitmap;
                                    str4 = "WatermarkProcessor";
                                    obj = obj2;
                                    i12 = 1;
                                    bitmapDecodeFile = obj;
                                } else {
                                    g gVar2 = Bc.a.f1095a;
                                    a.b bVarB = a.C0011a.b((String) linkedHashMapI.get("order"));
                                    l.f(bitmap, "bitmap");
                                    StringBuilder sbB = C0589l2.b(bitmap.getWidth(), bitmap.getHeight(), "createCircle: bitmap: ", "x", " num: ");
                                    androidx.concurrent.futures.a.h(sbB, i17, " radius: ", iIntValue2, " space: ");
                                    sbB.append(iIntValue);
                                    sbB.append(" ");
                                    sbB.append(bVarB);
                                    Ag.a.l("ColorChart", sbB.toString());
                                    int i19 = iIntValue2 * 2;
                                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(C0542c0.e(i17, 1, iIntValue, i17 * iIntValue2 * 2), i19, Bitmap.Config.ARGB_8888);
                                    Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                                    List listB = a.b(new a(), bitmap, i17, bVarB);
                                    Paint paint2 = new Paint();
                                    paint2.setStyle(Paint.Style.FILL);
                                    int i20 = 1;
                                    paint2.setAntiAlias(true);
                                    int i21 = 0;
                                    for (Object obj6 : listB) {
                                        int i22 = i21 + 1;
                                        if (i21 < 0) {
                                            m.E();
                                            throw null;
                                        }
                                        paint2.setColor(((Number) obj6).intValue());
                                        float f12 = (i19 + iIntValue) * i21;
                                        float f13 = iIntValue2;
                                        canvas2.drawCircle(f12 + f13, f13, f13, paint2);
                                        i21 = i22;
                                        i20 = 1;
                                    }
                                    bitmapDecodeFile = bitmapCreateBitmap2;
                                    str4 = "WatermarkProcessor";
                                    i12 = i20;
                                }
                            } else if (l.a(str15, "rect")) {
                                Object obj7 = linkedHashMapI.get("num");
                                l.c(obj7);
                                int i23 = Integer.parseInt((String) obj7);
                                String str18 = (String) linkedHashMapI.get("space");
                                int iIntValue3 = (int) (((str18 == null || (numE3 = Cg.l.E(str18)) == null) ? 0 : numE3.intValue()) * f10);
                                Object obj8 = linkedHashMapI.get("tileWidth");
                                l.c(obj8);
                                if (Integer.parseInt((String) obj8) != 0) {
                                    String str19 = (String) linkedHashMapI.get("tileWidth");
                                    width2 = (int) (((str19 == null || (numE2 = Cg.l.E(str19)) == null) ? 0 : numE2.intValue()) * f10);
                                } else {
                                    width2 = (bitmap.getWidth() - ((i23 - 1) * iIntValue3)) / i23;
                                }
                                Object obj9 = linkedHashMapI.get("tileHeight");
                                l.c(obj9);
                                if (Integer.parseInt((String) obj9) != 0) {
                                    String str20 = (String) linkedHashMapI.get("tileHeight");
                                    height2 = (int) (((str20 == null || (numE = Cg.l.E(str20)) == null) ? 0 : numE.intValue()) * f10);
                                } else {
                                    height2 = (bitmap.getHeight() - ((i23 - 1) * iIntValue3)) / i23;
                                }
                                g gVar3 = Bc.a.f1095a;
                                boolean zA2 = l.a((String) linkedHashMapI.get("orientation"), "vertical");
                                a.c cVar2 = a.c.b;
                                a.c cVar3 = zA2 ? cVar2 : a.c.f18244a;
                                if (enumC3506b == enumC3506b2) {
                                    if (cVar3 == cVar2) {
                                        iE2 = width2;
                                        i15 = 1;
                                    } else {
                                        i15 = 1;
                                        iE2 = C0542c0.e(i23, 1, iIntValue3, i23 * width2);
                                    }
                                    Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(iE2, cVar3 == cVar2 ? C0542c0.e(i23, i15, iIntValue3, i23 * height2) : height2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas3 = new Canvas(bitmapCreateBitmap3);
                                    Paint paint3 = new Paint();
                                    paint3.setStyle(Paint.Style.FILL);
                                    paint3.setColor(Color.parseColor("#FFEFEFEF"));
                                    if (i23 >= 0) {
                                        int i24 = 0;
                                        while (true) {
                                            paint3.setColor(Color.parseColor("#FFEFEFEF"));
                                            if (cVar3 == cVar2) {
                                                float f14 = i24 * (height2 + iIntValue3);
                                                canvas3.drawRect(0.0f, f14, width2, f14 + height2, paint3);
                                            } else {
                                                float f15 = i24 * (width2 + iIntValue3);
                                                canvas3.drawRect(f15, 0.0f, f15 + width2, height2, paint3);
                                            }
                                            if (i24 != i23) {
                                                i24++;
                                            }
                                        }
                                    }
                                    cVar = this;
                                    obj = bitmapCreateBitmap3;
                                    str4 = "WatermarkProcessor";
                                    i12 = 1;
                                    bitmapDecodeFile = obj;
                                } else {
                                    a.b bVarB2 = a.C0011a.b((String) linkedHashMapI.get("order"));
                                    l.f(bitmap, "bitmap");
                                    StringBuilder sbB2 = C0589l2.b(bitmap.getWidth(), bitmap.getHeight(), "createRect: bitmap: ", "x", " num: ");
                                    androidx.concurrent.futures.a.h(sbB2, i23, " tile: ", width2, " x ");
                                    androidx.concurrent.futures.a.h(sbB2, height2, " space: ", iIntValue3, " ");
                                    sbB2.append(bVarB2);
                                    sbB2.append(" ");
                                    sbB2.append(cVar3);
                                    Ag.a.l("ColorChart", sbB2.toString());
                                    if (cVar3 == cVar2) {
                                        iE = width2;
                                        i14 = 1;
                                    } else {
                                        i14 = 1;
                                        iE = C0542c0.e(i23, 1, iIntValue3, i23 * width2);
                                    }
                                    Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(iE, cVar3 == cVar2 ? C0542c0.e(i23, i14, iIntValue3, i23 * height2) : height2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas4 = new Canvas(bitmapCreateBitmap4);
                                    List listB2 = a.b(new a(), bitmap, i23, bVarB2);
                                    Paint paint4 = new Paint();
                                    paint4.setStyle(Paint.Style.FILL);
                                    int i25 = 0;
                                    for (Object obj10 : listB2) {
                                        int i26 = i25 + 1;
                                        if (i25 < 0) {
                                            m.E();
                                            throw null;
                                        }
                                        paint4.setColor(((Number) obj10).intValue());
                                        if (cVar3 == cVar2) {
                                            float f16 = i25 * (height2 + iIntValue3);
                                            canvas4.drawRect(0.0f, f16, width2, f16 + height2, paint4);
                                        } else {
                                            float f17 = i25 * (width2 + iIntValue3);
                                            canvas4.drawRect(f17, 0.0f, f17 + width2, height2, paint4);
                                        }
                                        i25 = i26;
                                    }
                                    i12 = 1;
                                    cVar = this;
                                    bitmapDecodeFile = bitmapCreateBitmap4;
                                    str4 = "WatermarkProcessor";
                                }
                            } else {
                                cVar = this;
                                i12 = 1;
                                String str21 = cVar.f18257h;
                                if (str21 == null) {
                                    l.n(str3);
                                    throw null;
                                }
                                str4 = "WatermarkProcessor";
                                Ag.a.l(str4, str21.concat(" loadAndScaleImage colorChartBuild type error"));
                                bitmapDecodeFile = 0;
                            }
                            if (bitmapDecodeFile != 0) {
                            }
                            jVar = new j(size, bitmapDecodeFile);
                        }
                        break;
                    case -518401885:
                        if (str12.equals("leica_looks")) {
                            Iterator<C3719a.C0452a> it2 = eVar.b.b.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    if (next2.f30386a.equals(str2)) {
                                    }
                                } else {
                                    next2 = null;
                                }
                            }
                            l.c(next2);
                            C3719a.C0452a c0452a = next2;
                            String str22 = cVar.e;
                            if (str22 == null) {
                                l.n("mLeicaLooksStr");
                                throw null;
                            }
                            Object obj11 = linkedHashMapI.get(DownloadService.KEY_FOREGROUND);
                            l.c(obj11);
                            String filePath3 = str + "/" + str22 + "_" + ((Object) c0452a.f30389g.get(Integer.parseInt((String) obj11))) + ".webp";
                            l.f(filePath3, "filePath");
                            try {
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            objDecodeFile = new File(filePath3).exists() ? BitmapFactory.decodeFile(filePath3) : null;
                            str5 = "mDeviceLogo";
                            str3 = "mWmDec";
                            obj2 = objDecodeFile;
                            str4 = "WatermarkProcessor";
                            obj = obj2;
                            i12 = 1;
                            bitmapDecodeFile = obj;
                            if (bitmapDecodeFile != 0) {
                            }
                            jVar = new j(size, bitmapDecodeFile);
                        }
                        break;
                    case 3143043:
                        if (str12.equals("fill")) {
                            Iterator<C3719a.C0452a> it3 = eVar.b.b.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next3 = it3.next();
                                    if (next3.f30386a.equals(str2)) {
                                    }
                                } else {
                                    next3 = null;
                                }
                            }
                            l.c(next3);
                            C3719a.C0452a c0452a2 = next3;
                            if (cVar.f18255f) {
                                String str23 = cVar.b;
                                if (str23 == null) {
                                    l.n("mDeviceLogo");
                                    throw null;
                                }
                                if (str23.equalsIgnoreCase("redmi")) {
                                    String str24 = c0452a2.f30386a;
                                    if ("white".equalsIgnoreCase(str24) || "black".equalsIgnoreCase(str24)) {
                                        str7 = "red";
                                    }
                                    str8 = cVar.f18254c;
                                    if (str8 != null) {
                                    }
                                }
                            } else {
                                Object obj12 = linkedHashMapI.get(DownloadService.KEY_FOREGROUND);
                                l.c(obj12);
                                String str25 = c0452a2.f30389g.get(Integer.parseInt((String) obj12));
                                l.e(str25, "{\n                      …()]\n                    }");
                                str7 = str25;
                                str8 = cVar.f18254c;
                                if (str8 != null) {
                                    l.n("mDeviceName");
                                    throw null;
                                }
                                if ("leitzphone powered by xiaomi".equalsIgnoreCase(str8)) {
                                    if ("logo".equalsIgnoreCase(c3777f.g())) {
                                        String str26 = cVar.f18254c;
                                        if (str26 == null) {
                                            l.n("mDeviceName");
                                            throw null;
                                        }
                                        String strConcat = "cloud_watermark_material/".concat(Cg.m.N(str26, " ", "_"));
                                        String str27 = cVar.f18253a;
                                        if (str27 == null) {
                                            l.n("mPosition");
                                            throw null;
                                        }
                                        if ("in".equalsIgnoreCase(str27)) {
                                            String str28 = cVar.b;
                                            if (str28 == null) {
                                                l.n("mDeviceLogo");
                                                throw null;
                                            }
                                            str9 = strConcat + "/" + str28 + "_" + str7 + "_shadow.webp";
                                        } else {
                                            String str29 = cVar.b;
                                            if (str29 == null) {
                                                l.n("mDeviceLogo");
                                                throw null;
                                            }
                                            str9 = strConcat + "/" + str29 + "_" + str7 + ".webp";
                                        }
                                        String fileName = str9;
                                        String str30 = cVar.f18257h;
                                        if (str30 == null) {
                                            l.n("mWmDec");
                                            throw null;
                                        }
                                        Ag.a.l("WatermarkProcessor", str30 + " special devices view.id: " + c3777f.g() + " path:" + fileName);
                                        Object objDecodeStream = "File opened successfully: ";
                                        l.f(context, "context");
                                        l.f(fileName, "fileName");
                                        try {
                                            try {
                                                inputStreamOpen = context.getAssets().open(fileName);
                                                try {
                                                    try {
                                                        Ag.a.l("BitmapLoader", "File opened successfully: ".concat(fileName));
                                                        objDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                                                        if (objDecodeStream == null) {
                                                            try {
                                                                Ag.a.n("BitmapLoader", "Failed to decode bitmap from file: ".concat(fileName), null);
                                                                break;
                                                            } catch (IOException e7) {
                                                                e = e7;
                                                                Ag.a.n("BitmapLoader", "Failed to open or read file: ".concat(fileName), e);
                                                                if (inputStreamOpen != null) {
                                                                    inputStreamOpen.close();
                                                                }
                                                                objDecodeFile = objDecodeStream;
                                                                str5 = "mDeviceLogo";
                                                                str3 = "mWmDec";
                                                                obj2 = objDecodeFile;
                                                                str4 = "WatermarkProcessor";
                                                                obj = obj2;
                                                                i12 = 1;
                                                                bitmapDecodeFile = obj;
                                                                if (bitmapDecodeFile != 0) {
                                                                }
                                                                jVar = new j(size, bitmapDecodeFile);
                                                                if (Math.abs(((double) c3777f2.f30697u) - 1.0d) > 0.009999999776482582d) {
                                                                }
                                                                Size size3 = (Size) jVar.f9910a;
                                                                bitmap2 = (Bitmap) jVar.b;
                                                                if (bitmap2 != null) {
                                                                }
                                                            }
                                                        }
                                                    } catch (IOException e10) {
                                                        e = e10;
                                                        objDecodeStream = null;
                                                    }
                                                } catch (Throwable th3) {
                                                    th2 = th3;
                                                    inputStream = inputStreamOpen;
                                                    if (inputStream != null) {
                                                        throw th2;
                                                    }
                                                    try {
                                                        inputStream.close();
                                                        throw th2;
                                                    } catch (IOException e11) {
                                                        Ag.a.n("BitmapLoader", "Failed to close input stream", e11);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (IOException e12) {
                                                Ag.a.n("BitmapLoader", "Failed to close input stream", e12);
                                            }
                                        } catch (IOException e13) {
                                            e = e13;
                                            objDecodeStream = null;
                                            inputStreamOpen = null;
                                        } catch (Throwable th4) {
                                            th2 = th4;
                                            inputStream = null;
                                            if (inputStream != null) {
                                            }
                                        }
                                        if (inputStreamOpen != null) {
                                            inputStreamOpen.close();
                                        }
                                        objDecodeFile = objDecodeStream;
                                        break;
                                    } else {
                                        String str31 = cVar.b;
                                        if (str31 == null) {
                                            l.n("mDeviceLogo");
                                            throw null;
                                        }
                                        String filePath4 = str + "/" + str31 + "_" + str7 + ".webp";
                                        String str32 = cVar.f18257h;
                                        if (str32 == null) {
                                            l.n("mWmDec");
                                            throw null;
                                        }
                                        Ag.a.l("WatermarkProcessor", str32 + " view.id: " + c3777f.g() + " path:" + filePath4);
                                        l.f(filePath4, "filePath");
                                        try {
                                            if (new File(filePath4).exists()) {
                                                objDecodeFile = BitmapFactory.decodeFile(filePath4);
                                                break;
                                            }
                                        } catch (Exception e14) {
                                            e14.printStackTrace();
                                            break;
                                        }
                                    }
                                    str5 = "mDeviceLogo";
                                    str3 = "mWmDec";
                                    obj2 = objDecodeFile;
                                    str4 = "WatermarkProcessor";
                                    obj = obj2;
                                    i12 = 1;
                                    bitmapDecodeFile = obj;
                                    if (bitmapDecodeFile != 0) {
                                    }
                                    jVar = new j(size, bitmapDecodeFile);
                                } else {
                                    String str33 = cVar.f18254c;
                                    if (str33 == null) {
                                        l.n("mDeviceName");
                                        throw null;
                                    }
                                    if ("17 ultra by leica".equalsIgnoreCase(str33)) {
                                    }
                                }
                            }
                        }
                        break;
                    case 1230193711:
                        if (str12.equals("leica_lens")) {
                            Iterator<C3719a.C0452a> it4 = eVar.b.b.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    next4 = it4.next();
                                    if (next4.f30386a.equals(str2)) {
                                    }
                                } else {
                                    next4 = null;
                                }
                            }
                            l.c(next4);
                            C3719a.C0452a c0452a3 = next4;
                            String str34 = cVar.d;
                            if (str34 == null) {
                                l.n("mLeicaLensStr");
                                throw null;
                            }
                            Object obj13 = linkedHashMapI.get(DownloadService.KEY_FOREGROUND);
                            l.c(obj13);
                            String filePath5 = str + "/" + str34 + "_" + ((Object) c0452a3.f30389g.get(Integer.parseInt((String) obj13))) + ".webp";
                            l.f(filePath5, "filePath");
                            try {
                                if (new File(filePath5).exists()) {
                                    objDecodeFile = BitmapFactory.decodeFile(filePath5);
                                    break;
                                }
                            } catch (Exception e15) {
                                e15.printStackTrace();
                                break;
                            }
                            str5 = "mDeviceLogo";
                            str3 = "mWmDec";
                            obj2 = objDecodeFile;
                            str4 = "WatermarkProcessor";
                            obj = obj2;
                            i12 = 1;
                            bitmapDecodeFile = obj;
                            if (bitmapDecodeFile != 0) {
                            }
                            jVar = new j(size, bitmapDecodeFile);
                        }
                        break;
                }
            } else {
                i10 = i16;
            }
            str5 = "mDeviceLogo";
            str3 = "mWmDec";
            str4 = "WatermarkProcessor";
            i12 = 1;
            str6 = cVar.f18257h;
            if (str6 != null) {
            }
        } else {
            c3777f2 = c3777f;
            i10 = i16;
            str3 = "mWmDec";
            str4 = "WatermarkProcessor";
            i11 = 0;
            i12 = 1;
            jVar = new j(new Size(bitmap.getWidth(), bitmap.getHeight()), bitmap);
        }
        if (Math.abs(((double) c3777f2.f30697u) - 1.0d) > 0.009999999776482582d) {
            Size size4 = (Size) jVar.f9910a;
            jVar = new j(new Size((int) (size4.getWidth() * c3777f2.f30697u), (int) (size4.getHeight() * c3777f2.f30697u)), (Bitmap) jVar.b);
        }
        Size size32 = (Size) jVar.f9910a;
        bitmap2 = (Bitmap) jVar.b;
        if (bitmap2 != null) {
            String str35 = cVar.f18257h;
            if (str35 == null) {
                l.n(str3);
                throw null;
            }
            Ag.a.l(str4, str35 + " " + c3777f.g() + " loadAndScaleImage bitmap is null");
            return null;
        }
        int i27 = c3777f.h().length() == 0 ? i12 : i11;
        if (i27 == 0) {
            width = size32.getWidth() > 0 ? (int) (size32.getWidth() * f10) : size32.getWidth();
            i13 = i11;
        } else {
            width = size32.getWidth();
            i13 = i10;
        }
        if (i27 == 0) {
            int height3 = size32.getHeight();
            height = size32.getHeight();
            if (height3 > 0) {
                height = (int) (height * f10);
            }
            i13 = i11;
        } else {
            height = size32.getHeight();
        }
        if (i13 % 180 != 0) {
            int i28 = width;
            width = height;
            height = i28;
        }
        boolean z7 = (!z4 || i27 == 0) ? i11 : i12;
        PorterDuff.Mode mode2 = i27 != 0 ? mode : null;
        ve.c cVar4 = new ve.c(bitmap2, i13, c3777f.g(), c3777f2.f30681j);
        cVar4.f29392p = z7;
        cVar4.f29393q = mode2;
        cVar4.k(width, height, (int) c3777f2.f30691o.f9910a.doubleValue(), (int) (c3777f2.e * f10), (int) (c3777f2.f30677f * f10));
        cVar4.m(c3777f2.f30679h);
        return cVar4;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0612 A[LOOP:1: B:168:0x060c->B:170:0x0612, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C3508a d(Context context, Bitmap bitmap, EnumC3506b enumC3506b, e eVar, Ac.a aVar, String str, float f10, ve.e eVar2, String str2, boolean z4, PorterDuff.Mode mode) throws Throwable {
        C3508a c3508aC;
        C3719a.C0452a next;
        int color;
        int iS;
        ve.e hVar;
        C3719a.C0452a next2;
        String str3;
        C3778g c3778g;
        int i10;
        String str4;
        Iterator it;
        C3719a.C0452a c0452a;
        String str5 = str;
        String str6 = str2;
        if (aVar instanceof C3778g) {
            C3778g c3778g2 = (C3778g) aVar;
            String id2 = c3778g2.getId();
            if (c3778g2.f30713p) {
                Size size = new Size(bitmap.getWidth(), bitmap.getHeight());
                int i11 = c3778g2.f30702c;
                String str7 = c3778g2.d;
                if (str7 == null) {
                    l.n("orientation");
                    throw null;
                }
                int iHashCode = str7.hashCode();
                if (iHashCode == -1984141450) {
                    if (str7.equals("vertical")) {
                        hVar = new h(i11, id2);
                    }
                    ve.e eVar3 = hVar;
                    eVar3.p(e(c3778g2.f30705h, size, f10), e(c3778g2.f30707j, size, f10), (int) c3778g2.f30703f.f9910a.doubleValue(), (int) (c3778g2.f30709l * f10), (int) (c3778g2.f30710m * f10));
                    boolean z7 = c3778g2.f30715r;
                    if (Cg.m.P(c3778g2.f(), "@foreground", false)) {
                    }
                    c3778g = c3778g2;
                    str4 = str6;
                    while (it.hasNext()) {
                    }
                    c3508aC = eVar3;
                } else if (iHashCode != -1091287993) {
                    hVar = (iHashCode == 1387629604 && str7.equals("horizontal")) ? new ve.f(i11, id2) : new ve.e(id2);
                    ve.e eVar32 = hVar;
                    eVar32.p(e(c3778g2.f30705h, size, f10), e(c3778g2.f30707j, size, f10), (int) c3778g2.f30703f.f9910a.doubleValue(), (int) (c3778g2.f30709l * f10), (int) (c3778g2.f30710m * f10));
                    boolean z72 = c3778g2.f30715r;
                    if (Cg.m.P(c3778g2.f(), "@foreground", false)) {
                        Iterator<C3719a.C0452a> it2 = eVar.b.b.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                c0452a = null;
                                break;
                            }
                            C3719a.C0452a next3 = it2.next();
                            if (next3.f30386a.equals(str6)) {
                                c0452a = next3;
                                break;
                            }
                        }
                        l.c(c0452a);
                        String str8 = c0452a.f30389g.get(Integer.parseInt((String) Cg.p.h0(c3778g2.f(), new String[]{"="}, 0, 6).get(1)));
                        l.e(str8, "background.foreground[vi…ef.split(\"=\")[1].toInt()]");
                        int color2 = Color.parseColor(str8);
                        if (z72) {
                            color2 = (color2 & ViewCompat.MEASURED_SIZE_MASK) | (C3247e.s((int) (((color2 >> 24) & 255) * c3778g2.f30716s), 0, 255) << 24);
                        }
                        eVar32.q(color2);
                    } else if (Cg.m.P(c3778g2.f(), "#", false)) {
                        int color3 = Color.parseColor(c3778g2.f());
                        if (z72) {
                            color3 = (color3 & ViewCompat.MEASURED_SIZE_MASK) | (C3247e.s((int) (((color3 >> 24) & 255) * c3778g2.f30716s), 0, 255) << 24);
                        }
                        eVar32.q(color3);
                    } else {
                        if (Cg.p.h0(c3778g2.f(), new String[]{"="}, 0, 6).size() >= 2) {
                            String str9 = (String) Cg.p.h0(c3778g2.f(), new String[]{"="}, 0, 6).get(1);
                            if (str2.length() == 0) {
                                str6 = str9;
                            }
                            Iterator<C3719a.C0452a> it3 = eVar.b.b.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it3.next();
                                if (next2.f30386a.equals(str9)) {
                                    break;
                                }
                            }
                            l.c(next2);
                            C3719a.b bVarA = C3719a.b.C0453a.a(next2.e);
                            String str10 = bVarA.f30391c;
                            String strSubstring = bVarA.d;
                            if (strSubstring != null) {
                                String str11 = this.f18257h;
                                if (str11 == null) {
                                    l.n("mWmDec");
                                    throw null;
                                }
                                Ag.a.l("WatermarkProcessor", str11 + " processLayout algo: " + strSubstring);
                                if (Cg.m.P(strSubstring, "light_blur", false)) {
                                    Bitmap bitmapA = C3016a.a(1, bitmap);
                                    int i12 = this.f18256g;
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(i12);
                                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix, true);
                                    l.e(bitmapCreateBitmap, "createBitmap(bitmap, 0, …map.height, matrix, true)");
                                    C3508a.n(eVar32, 0, bitmapCreateBitmap);
                                } else {
                                    str3 = str6;
                                    if (Cg.m.P(strSubstring, "dark_blur", false)) {
                                        Bitmap bitmapA2 = C3016a.a(2, bitmap);
                                        int i13 = this.f18256g;
                                        Matrix matrix2 = new Matrix();
                                        matrix2.postRotate(i13);
                                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapA2, 0, 0, bitmapA2.getWidth(), bitmapA2.getHeight(), matrix2, true);
                                        l.e(bitmapCreateBitmap2, "createBitmap(bitmap, 0, …map.height, matrix, true)");
                                        C3508a.n(eVar32, 0, bitmapCreateBitmap2);
                                        c3778g = c3778g2;
                                    } else if (!Cg.m.P(strSubstring, "gradient_color", false)) {
                                        c3778g = c3778g2;
                                        if (!Cg.m.P(strSubstring, "noise_blur", false)) {
                                            String str12 = this.f18257h;
                                            if (str12 == null) {
                                                l.n("mWmDec");
                                                throw null;
                                            }
                                            Ag.a.l("WatermarkProcessor", str12 + " processLayout: " + strSubstring + " is not supported");
                                        } else if (str10 != null) {
                                            String filePath = str5 + "/" + str10;
                                            l.f(filePath, "filePath");
                                            try {
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                            Bitmap bitmapDecodeFile = new File(filePath).exists() ? BitmapFactory.decodeFile(filePath) : null;
                                            if (bitmapDecodeFile != null) {
                                                eVar32.o(C3508a.l(new k(bitmapDecodeFile, bitmap.getWidth() / 10, bitmap.getHeight() / 10), -2, -2, 0, 0, 0, 28));
                                            } else {
                                                String str13 = this.f18257h;
                                                if (str13 == null) {
                                                    l.n("mWmDec");
                                                    throw null;
                                                }
                                                Ag.a.l("WatermarkProcessor", str13 + " processLayout: " + strSubstring + " bgBitmap is null");
                                            }
                                        }
                                    } else {
                                        if (strSubstring.length() == 0 || !Cg.m.P(strSubstring, "gradient_color", false)) {
                                            throw new IllegalArgumentException("parseGradientColorParams: ".concat(strSubstring));
                                        }
                                        int iV = Cg.p.V(strSubstring, '(', 0, false, 6);
                                        if (iV != -1) {
                                            strSubstring = strSubstring.substring(iV + 1, strSubstring.length());
                                            l.e(strSubstring, "substring(...)");
                                        }
                                        int iA0 = Cg.p.a0(strSubstring, ')', 0, 6);
                                        if (iA0 != -1) {
                                            strSubstring = strSubstring.substring(0, iA0);
                                            l.e(strSubstring, "substring(...)");
                                        }
                                        List listG0 = Cg.p.g0(strSubstring, new char[]{','});
                                        ArrayList arrayList = new ArrayList(m.y(listG0, 10));
                                        Iterator it4 = listG0.iterator();
                                        while (it4.hasNext()) {
                                            arrayList.add(Cg.p.n0((String) it4.next()).toString());
                                        }
                                        float f11 = Float.parseFloat((String) arrayList.get(0));
                                        float f12 = Float.parseFloat((String) arrayList.get(1));
                                        float f13 = Float.parseFloat((String) arrayList.get(2));
                                        float f14 = Float.parseFloat((String) arrayList.get(3));
                                        int i14 = Integer.parseInt((String) arrayList.get(4));
                                        int i15 = i14 + 5;
                                        List listSubList = arrayList.subList(5, i15);
                                        c3778g = c3778g2;
                                        ArrayList arrayList2 = new ArrayList(m.y(listSubList, 10));
                                        Iterator it5 = listSubList.iterator();
                                        while (it5.hasNext()) {
                                            arrayList2.add(Integer.valueOf(Color.parseColor((String) it5.next())));
                                        }
                                        List listSubList2 = arrayList.subList(i15, (i14 * 2) + 5);
                                        ArrayList arrayList3 = new ArrayList(m.y(listSubList2, 10));
                                        Iterator it6 = listSubList2.iterator();
                                        while (it6.hasNext()) {
                                            arrayList3.add(Float.valueOf(Float.parseFloat((String) it6.next())));
                                        }
                                        PointF pointF = new PointF(f11, f12);
                                        PointF pointF2 = new PointF(f13, f14);
                                        int[] iArrR0 = u.r0(arrayList2);
                                        float[] fArrQ0 = u.q0(arrayList3);
                                        Size size2 = new Size(720, 720);
                                        Bitmap bitmap2 = Bitmap.createBitmap(size2.getWidth(), size2.getHeight(), Bitmap.Config.ARGB_8888);
                                        Canvas canvas = new Canvas(bitmap2);
                                        Paint paint = new Paint();
                                        paint.setShader(new LinearGradient(pointF.x * size2.getWidth(), pointF.y * size2.getHeight(), pointF2.x * size2.getWidth(), pointF2.y * size2.getHeight(), iArrR0, fArrQ0, Shader.TileMode.CLAMP));
                                        canvas.drawRect(0.0f, 0.0f, size2.getWidth(), size2.getHeight(), paint);
                                        String pathStr = str5 + "/" + str9 + FUMediaConstants.IMAGE_FORMAT_PNG;
                                        l.f(bitmap2, "bitmap");
                                        l.f(pathStr, "pathStr");
                                        if (p.f26723a) {
                                            Path path = FileSystems.getDefault().getPath(pathStr, new String[0]);
                                            Path watermarkPath = FileSystems.getDefault().getPath("/data/vendor/camera/watermarks", new String[0]);
                                            l.e(watermarkPath, "watermarkPath");
                                            p.f(watermarkPath);
                                            Path parent = path.getParent().getParent();
                                            l.e(parent, "path.parent.parent");
                                            Path groupPath = watermarkPath.resolve(p000if.a.u(parent));
                                            l.e(groupPath, "groupPath");
                                            p.f(groupPath);
                                            Path parent2 = path.getParent();
                                            l.e(parent2, "path.parent");
                                            Path dirNamePath = groupPath.resolve(p000if.a.u(parent2));
                                            l.e(dirNamePath, "dirNamePath");
                                            p.f(dirNamePath);
                                            Path pathResolve = dirNamePath.resolve(p000if.a.u(path));
                                            if (Ra.a.b(pathResolve.getParent().toString(), p000if.a.u(pathResolve))) {
                                                Log.d("FileUtil", "File already exists: " + pathResolve, new Object[0]);
                                            } else {
                                                try {
                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                    try {
                                                        bitmap2.compress(Bitmap.CompressFormat.PNG, 98, byteArrayOutputStream);
                                                        if (Ra.a.c(pathResolve.getParent().toString(), p000if.a.u(pathResolve), byteArrayOutputStream.toByteArray())) {
                                                            Log.d("FileUtil", "Write watermark to " + pathResolve, new Object[0]);
                                                        } else {
                                                            Log.e("FileUtil", "Failed to write watermark to " + pathResolve, new Object[0]);
                                                        }
                                                        s sVar = s.f9920a;
                                                        J.b(byteArrayOutputStream, null);
                                                    } finally {
                                                    }
                                                } catch (IOException unused) {
                                                    i10 = 0;
                                                    Log.w("FileUtil", "Failed to get watermark webp data", new Object[0]);
                                                }
                                            }
                                            i10 = 0;
                                            C3508a.n(eVar32, i10, bitmap2);
                                        } else {
                                            i10 = 0;
                                            C3508a.n(eVar32, i10, bitmap2);
                                        }
                                    }
                                    str4 = str3;
                                }
                            } else if (str10 != null) {
                                String filePath2 = str5 + "/" + str10;
                                l.f(filePath2, "filePath");
                                try {
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                                Bitmap bitmapDecodeFile2 = new File(filePath2).exists() ? BitmapFactory.decodeFile(filePath2) : null;
                                C3508a.n(eVar32, bVarA.f30390a, bitmapDecodeFile2);
                            }
                            c3778g = c3778g2;
                            str3 = str6;
                            str4 = str3;
                        }
                        for (it = c3778g.f30708k.iterator(); it.hasNext(); it = it) {
                            d(context, bitmap, enumC3506b, eVar, (Ac.a) it.next(), str, f10, eVar32, str4, z4, mode);
                            eVar32 = eVar32;
                            str5 = str5;
                        }
                        c3508aC = eVar32;
                    }
                    c3778g = c3778g2;
                    str4 = str6;
                    while (it.hasNext()) {
                    }
                    c3508aC = eVar32;
                } else {
                    if (str7.equals("overlap")) {
                        hVar = new ve.g(i11, id2);
                    }
                    ve.e eVar322 = hVar;
                    eVar322.p(e(c3778g2.f30705h, size, f10), e(c3778g2.f30707j, size, f10), (int) c3778g2.f30703f.f9910a.doubleValue(), (int) (c3778g2.f30709l * f10), (int) (c3778g2.f30710m * f10));
                    boolean z722 = c3778g2.f30715r;
                    if (Cg.m.P(c3778g2.f(), "@foreground", false)) {
                    }
                    c3778g = c3778g2;
                    str4 = str6;
                    while (it.hasNext()) {
                    }
                    c3508aC = eVar322;
                }
            } else {
                String str14 = this.f18257h;
                if (str14 == null) {
                    l.n("mWmDec");
                    throw null;
                }
                Ag.a.l("WatermarkProcessor", str14 + " " + id2 + " is not enabled");
                c3508aC = null;
            }
        } else if (aVar instanceof C3785n) {
            C3785n c3785n = (C3785n) aVar;
            if (c3785n.d) {
                C3599a c3599a = (C3599a) eVar.f30060c.f30395a.get(c3785n.f30740o);
                if (c3599a == null) {
                    throw new IllegalStateException("Font data not found");
                }
                Iterator<C3719a.C0452a> it7 = eVar.b.b.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it7.next();
                    if (next.f30386a.equals(str6)) {
                        break;
                    }
                }
                C3719a.C0452a c0452a2 = next;
                g gVar = Bc.a.f1095a;
                TextPaint textPaintC = a.C0011a.c(context, c3599a, c0452a2, str5);
                textPaintC.setTextSize(c3785n.f30741p * f10 * textPaintC.getTextSize());
                textPaintC.setAlpha((int) (textPaintC.getAlpha() * c3785n.f30681j));
                List<String> list = c3599a.f29910g;
                float f15 = Float.parseFloat(list.get(0)) * f10;
                int color4 = Color.parseColor(list.get(3));
                if (f15 > 0.0f && color4 != 0) {
                    textPaintC.setShadowLayer(f15, Float.parseFloat(list.get(1)) * f10, Float.parseFloat(list.get(2)) * f10, Color.argb((textPaintC.getAlpha() * Color.alpha(color4)) / 255, Color.red(color4), Color.green(color4), Color.blue(color4)));
                }
                C3785n.a aVar2 = c3785n.f30743r;
                if (aVar2 == null || c3785n.f30739n.length() <= 0) {
                    C3508a jVar = new ve.j(c3785n.f30739n, textPaintC);
                    C3508a.l(jVar, 0, 0, (int) c3785n.f30738m.f9910a.doubleValue(), (int) (c3785n.e * f10), (int) (c3785n.f30677f * f10), 3);
                    jVar.m(c3785n.f30679h);
                    c3508aC = jVar;
                } else {
                    if (aVar2.a().length() == 0) {
                        color = 0;
                    } else if (Cg.m.P(aVar2.a(), "#", false) || c0452a2 == null) {
                        color = Color.parseColor(aVar2.a());
                    } else {
                        String str15 = c0452a2.f30389g.get(Integer.parseInt((String) Cg.p.h0(aVar2.a(), new String[]{"="}, 0, 6).get(1)));
                        l.e(str15, "background.foreground[re…ef.split(\"=\")[1].toInt()]");
                        color = Color.parseColor(str15);
                    }
                    String str16 = aVar2.f30747g;
                    if (str16 == null) {
                        l.n("rectFillColorStr");
                        throw null;
                    }
                    if (!Cg.m.P(str16, "@foreground", false) || c0452a2 == null) {
                        iS = aVar2.f30748h;
                        if (c3785n.f30680i) {
                            color = (color & ViewCompat.MEASURED_SIZE_MASK) | (C3247e.s((int) (((color >> 24) & 255) * c3785n.f30681j), 0, 255) << 24);
                            iS = (iS & ViewCompat.MEASURED_SIZE_MASK) | (C3247e.s((int) (((iS >> 24) & 255) * c3785n.f30681j), 0, 255) << 24);
                        }
                        o oVar = new o(context, c3785n.f30739n, textPaintC, aVar2.f30744a, aVar2.b, aVar2.f30745c, aVar2.e, f10, color, iS, null, 2176);
                        oVar.p((int) (aVar2.f30750j.f9910a.doubleValue() <= 0.0d ? aVar2.f30750j.f9910a.doubleValue() * ((double) f10) * ((double) c3785n.f30741p) : aVar2.f30750j.f9910a.doubleValue()), (int) (aVar2.f30752l.f9910a.doubleValue() <= 0.0d ? aVar2.f30752l.f9910a.doubleValue() * ((double) f10) * ((double) c3785n.f30741p) : aVar2.f30752l.f9910a.doubleValue()), (int) c3785n.f30738m.f9910a.doubleValue(), (int) (c3785n.e * f10), (int) (c3785n.f30677f * f10));
                        oVar.q(c3785n.f30679h);
                        c3508aC = oVar;
                    } else {
                        ArrayList<String> arrayList4 = c0452a2.f30389g;
                        String str17 = aVar2.f30747g;
                        if (str17 == null) {
                            l.n("rectFillColorStr");
                            throw null;
                        }
                        String str18 = arrayList4.get(Integer.parseInt((String) Cg.p.h0(str17, new String[]{"="}, 0, 6).get(1)));
                        if (str18 != null) {
                            iS = Color.parseColor(str18);
                        }
                        if (c3785n.f30680i) {
                        }
                        o oVar2 = new o(context, c3785n.f30739n, textPaintC, aVar2.f30744a, aVar2.b, aVar2.f30745c, aVar2.e, f10, color, iS, null, 2176);
                        oVar2.p((int) (aVar2.f30750j.f9910a.doubleValue() <= 0.0d ? aVar2.f30750j.f9910a.doubleValue() * ((double) f10) * ((double) c3785n.f30741p) : aVar2.f30750j.f9910a.doubleValue()), (int) (aVar2.f30752l.f9910a.doubleValue() <= 0.0d ? aVar2.f30752l.f9910a.doubleValue() * ((double) f10) * ((double) c3785n.f30741p) : aVar2.f30752l.f9910a.doubleValue()), (int) c3785n.f30738m.f9910a.doubleValue(), (int) (c3785n.e * f10), (int) (c3785n.f30677f * f10));
                        oVar2.q(c3785n.f30679h);
                        c3508aC = oVar2;
                    }
                }
            } else {
                String str19 = this.f18257h;
                if (str19 == null) {
                    l.n("mWmDec");
                    throw null;
                }
                Ag.a.l("WatermarkProcessor", str19 + " " + c3785n.g() + " is not enabled");
                c3508aC = null;
            }
        } else {
            if (!(aVar instanceof C3777f)) {
                throw new IllegalArgumentException(N2.g("Unknown wmView type: ", D.f23411a.b(aVar.getClass()).getSimpleName()));
            }
            c3508aC = c(context, (C3777f) aVar, bitmap, enumC3506b, eVar, str, f10, str2, z4, mode);
        }
        if (eVar2 != null) {
            eVar2.o(c3508aC);
        }
        return c3508aC;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: B */
    /* JADX WARN: Multi-variable type inference failed */
    public final int e(j<Double, ? extends EnumC3505a> jVar, Size size, float f10) {
        int iDoubleValue;
        int i10;
        int iOrdinal = ((EnumC3505a) jVar.b).ordinal();
        Double d = jVar.f9910a;
        if (iOrdinal == 0) {
            iDoubleValue = (int) (d.doubleValue() * ((double) f10));
            i10 = iDoubleValue % 2;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return (int) d.doubleValue();
            }
            if (this.f18256g % 180 != 0) {
                iDoubleValue = (int) (d.doubleValue() * ((double) size.getWidth()));
                i10 = iDoubleValue % 2;
            } else {
                iDoubleValue = (int) (d.doubleValue() * ((double) size.getHeight()));
                i10 = iDoubleValue % 2;
            }
        } else if (this.f18256g % 180 != 0) {
            iDoubleValue = (int) (d.doubleValue() * ((double) size.getHeight()));
            i10 = iDoubleValue % 2;
        } else {
            iDoubleValue = (int) (d.doubleValue() * ((double) size.getWidth()));
            i10 = iDoubleValue % 2;
        }
        return iDoubleValue + i10;
    }
}
