package D5;

import A.N;
import A.W;
import Ha.g;
import Jg.i;
import P5.L;
import P5.M;
import P9.h;
import P9.o;
import P9.p;
import android.app.Application;
import android.content.ContentUris;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.os.ParcelFileDescriptor;
import android.util.Size;
import b0.C1329w;
import com.android.camera.data.data.j;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.camera.heif.Heif;
import com.camera.heif.HeifImage;
import com.camera.heif.HeifMetadata;
import com.camera.heif.meta.XmpHeifMetaData;
import com.camera.heif.meta.water.LensMetaData;
import com.camera.heif.meta.water.SubMetaData;
import com.camera.heif.meta.water.TimeMetaData;
import com.camera.heif.meta.water.UserSettingMetaData;
import com.xiaomi.cam.watermark.WatermarkRemover;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.libyuv.YuvUtils;
import com.xiaomi.protocol.ICustomCaptureResult;
import e0.q;
import f8.C2346a;
import f8.C2347b;
import h.C2661c;
import h.C2663e;
import h.InterfaceC2662d;
import hf.C2712j;
import i.C2735l;
import i.C2740q;
import i.r;
import ja.C2808a;
import ja.C2809b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import k6.C2838a;
import ka.C2844b;
import l0.C2862b;
import l4.C;
import l4.C2877d;
import ma.C2972a;
import o0.C3074b;
import v6.C3490c;
import v6.C3491d;
import v6.C3492e;
import v6.C3493f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static void a(C2347b c2347b, TotalCaptureResult totalCaptureResult, int i10, int i11, C2808a c2808a) {
        boolean z4 = ((C1329w) Z.a.a().v(C1329w.class)).f11324c;
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        C2877d.a aVarG = C2877d.g(c2347b);
        aVarG.b(0, i10, i11);
        aVarG.f23530c = c2808a.f23032j;
        aVarG.f23535j = c2808a.f23033k;
        aVarG.a(totalCaptureResult);
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        aVarG.f23540o = bool;
        aVarG.f23541p = bool2;
        long j10 = c2808a.f23030h;
        aVarG.d = -1L;
        aVarG.e = Long.valueOf(j10);
        aVarG.f23543r = Integer.valueOf(c2808a.f23031i);
        aVarG.f23542q = c2808a.f23028f;
        aVarG.f23544s = true;
        aVarG.f23545t = z4;
        aVarG.f23546u = iB;
        aVarG.c();
    }

    public static C2809b b(CaptureResult captureResult) {
        Long l8 = (Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        Float f10 = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
        Integer num = (Integer) captureResult.get(CaptureResult.JPEG_ORIENTATION);
        long jLongValue = l8 == null ? 0L : l8.longValue();
        float fFloatValue = f10 == null ? 0.0f : f10.floatValue();
        int iIntValue = num == null ? 0 : num.intValue();
        int iB = L.b(captureResult);
        short sRound = (short) Math.round(M.c(captureResult));
        C2809b c2809b = new C2809b();
        c2809b.f23042a = jLongValue;
        c2809b.b = iB;
        c2809b.f23043c = sRound;
        c2809b.d = fFloatValue;
        c2809b.e = iIntValue;
        return c2809b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v12, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r8v31, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r8v32, resolved type: byte[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x044c A[Catch: all -> 0x03ee, Exception -> 0x03f1, TryCatch #8 {all -> 0x03ee, blocks: (B:89:0x0302, B:91:0x0334, B:94:0x0342, B:96:0x0381, B:113:0x03b5, B:115:0x03c9, B:117:0x03cc, B:123:0x03fc, B:122:0x03f4, B:139:0x046d, B:130:0x044b, B:131:0x044c, B:132:0x0461), top: B:246:0x0302 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0381 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0334 A[Catch: all -> 0x03ee, Exception -> 0x0462, TryCatch #8 {all -> 0x03ee, blocks: (B:89:0x0302, B:91:0x0334, B:94:0x0342, B:96:0x0381, B:113:0x03b5, B:115:0x03c9, B:117:0x03cc, B:123:0x03fc, B:122:0x03f4, B:139:0x046d, B:130:0x044b, B:131:0x044c, B:132:0x0461), top: B:246:0x0302 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @JacocoIgnore(ignore = false, key = "!supportMIVI3OutputJpeg", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(o oVar) {
        C3593b c3593b;
        int i10;
        Location location;
        Size size;
        byte[] bArr;
        boolean z4;
        int i11;
        int i12;
        byte[] bArr2;
        h hVar;
        byte[] bArr3;
        String str;
        String str2;
        byte[] bArr4;
        String str3;
        byte[] bArr5;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        File file;
        Object obj;
        File fileCreateTempFile;
        byte[] bArrL;
        Object obj2;
        HashMap mapB;
        WatermarkRemover.b bVar;
        InterfaceC2662d interfaceC2662dC;
        k.f fVar;
        String string;
        Class cls;
        g gVarA;
        long jCurrentTimeMillis;
        int i13;
        byte[] bArr6;
        if (oVar == null) {
            return;
        }
        p pVar = oVar.f7788r;
        boolean z7 = pVar.b;
        boolean z10 = pVar.f7829a;
        if (!z7 || !z10) {
            Log.d("ExternalWatermarkProcess", A.M.f("hasCloudWatermark:", " hasCvWatermark:", z7, z10), new Object[0]);
            return;
        }
        boolean z11 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        if (c3593b2.x1()) {
            byte[] bArr7 = oVar.f7772j;
            if (bArr7 != null && bArr7.length >= 12 && bArr7[4] == 102 && bArr7[5] == 116 && bArr7[6] == 121 && bArr7[7] == 112) {
                byte b = bArr7[8];
                if (b == 104 || b == 109) {
                    Log.d("ExternalWatermarkProcess", "isHeif", new Object[0]);
                    HashMap mapB2 = d.b(null, oVar);
                    Heif heif = new Heif(bArr7);
                    if (!mapB2.isEmpty()) {
                        for (Map.Entry entry : mapB2.entrySet()) {
                            if ("userSettingData".equals(entry.getKey())) {
                                d.a(heif, (byte[]) entry.getValue(), UserSettingMetaData.class);
                            }
                        }
                    }
                    oVar.j(heif.toBytes());
                    heif.release();
                    return;
                }
                return;
            }
            return;
        }
        P9.c.b().f(LongExposureModule.NEXT_UPDATE_DELAY, 6);
        int i14 = oVar.f7788r.f7819Q;
        TotalCaptureResult totalCaptureResult = oVar.f7768h;
        if (totalCaptureResult == null) {
            totalCaptureResult = ICustomCaptureResult.toTotalCaptureResult(oVar.f7766g, 0);
        }
        C2809b c2809bB = b(totalCaptureResult);
        Location location2 = oVar.f7788r.f7805B;
        byte[] bArrK = oVar.f7796v ? i.k() : null;
        Size size2 = oVar.f7788r.f7844j;
        int width = size2.getWidth();
        int height = size2.getHeight();
        byte[] bArr8 = oVar.f7772j;
        String str4 = oVar.f7753W;
        C2972a.a(str4, "origin", bArr8, width, height);
        Size size3 = oVar.f7788r.f7812I;
        Class cls2 = UserSettingMetaData.class;
        int width2 = size3.getWidth();
        String str5 = "userSettingData";
        int height2 = size3.getHeight();
        TotalCaptureResult totalCaptureResult2 = totalCaptureResult;
        byte[] bArr9 = bArrK;
        if (width2 != height2 || width == height) {
            c3593b = c3593b2;
            i10 = width2;
            location = location2;
            size = size2;
        } else {
            size = size2;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            c3593b = c3593b2;
            int iMin = Math.min(width, height);
            location = location2;
            i10 = width2;
            byte[] bArrB = C2844b.a.f23291a.b(((iMin * iMin) * 3) / 2);
            YuvUtils.I420Crop(bArr8, width, height, bArrB, iMin, iMin, width > iMin ? (width - iMin) / 2 : 0, height > iMin ? (height - iMin) / 2 : 0);
            C2972a.a(str4, "square", bArrB, iMin, iMin);
            Log.d("ParallelSaveRequest", W.a(jCurrentTimeMillis2, "ms", new StringBuilder("processCvWatermark: crop square cost=")), new Object[0]);
            width = iMin;
            height = width;
            bArr8 = bArrB;
        }
        p pVar2 = oVar.f7788r;
        long j10 = pVar2.f7811H;
        if (j10 == 0) {
            j10 = c2809bB.f23042a;
        }
        String str6 = pVar2.f7807D;
        boolean z12 = pVar2.f7808E;
        int i15 = oVar.f7792t;
        Log.d("ExternalWatermarkProcess", "currentMode:" + i15 + " getPictureSize:" + size + " outputSize:" + size3, new Object[0]);
        int iMin2 = Math.min(width, height);
        int iMin3 = Math.min(i10, height2);
        float f10 = iMin2 != iMin3 ? iMin3 / iMin2 : 1.0f;
        C2808a c2808a = new C2808a(new ja.f(bArr8, width, height), c2809bB.e);
        c2808a.f23028f = c2809bB.f23043c;
        c2808a.f23029g = c2809bB.d;
        c2808a.f23030h = j10;
        c2808a.f23031i = c2809bB.b;
        c2808a.f23026a = oVar.f7788r.f7806C;
        c2808a.f23033k = location;
        c2808a.f23034l = str6;
        c2808a.f23035m = z12;
        c2808a.f23032j = oVar.f7740I;
        c3593b.o();
        c2808a.f23037o = str4;
        c2808a.f23036n = bArr9;
        com.android.camera.data.data.o.z();
        c2808a.f23040r = com.android.camera.data.data.o.p0();
        c2808a.f23041s = f10;
        boolean z13 = i15 == 163 && com.android.camera.data.data.h.w0() && !j.L();
        ja.f fVarH = b.a().h(c2808a, !z13, i14);
        p pVar3 = oVar.f7788r;
        int i16 = c2808a.f23038p;
        WatermarkRemover.b bVar2 = c2808a.f23039q;
        boolean z14 = !c2808a.f23040r;
        pVar3.f7837f0 = i16;
        pVar3.f7839g0 = bVar2;
        pVar3.f7841h0 = z14;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        h hVar2 = oVar.f7789r0;
        int i17 = fVarH.d;
        int i18 = fVarH.f23048c;
        int i19 = fVarH.b;
        byte[] bArr10 = fVarH.f23047a;
        if (z13) {
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            Charset charset = C2346a.f22044a;
            C2347b c2347b = new C2347b();
            a(c2347b, totalCaptureResult2, i19, i18, c2808a);
            C2877d.c(c2347b, bArr9);
            byte[] bArrE = C2346a.e(c2347b);
            Log.d("ParallelSaveRequest", W.a(jCurrentTimeMillis4, "ms", new StringBuilder("processCvWatermark heif build exif cost=")), new Object[0]);
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            int i20 = fVarH.b;
            int i21 = fVarH.f23048c;
            bArr = bArr9;
            i11 = i17;
            String str7 = "HeifWriter.start cost ";
            byte[] bArr11 = new byte[0];
            long jCurrentTimeMillis6 = System.currentTimeMillis();
            String str8 = oVar.f7786q;
            try {
                C2862b.b().getClass();
                bArr5 = bArr11;
                try {
                    str2 = "HeifWriter.addExifData cost ";
                    bArr4 = bArr10;
                    try {
                        long jLongValue = C3074b.G(str8).f24000c.longValue();
                        Application application = Global.getApplication();
                        str = "saveHeif exception: ";
                        str3 = "HeifWriter.close cost ";
                        try {
                            parcelFileDescriptorOpenFileDescriptor = application.getContentResolver().openFileDescriptor(ContentUris.withAppendedId(C.i(application, str8, false), jLongValue), "rw");
                        } catch (Exception unused) {
                            Log.e("ParallelSaveRequest", "There is no file for this uri. we can still use temp file.", new Object[0]);
                            parcelFileDescriptorOpenFileDescriptor = null;
                        }
                    } catch (Exception unused2) {
                        str = "saveHeif exception: ";
                        str3 = "HeifWriter.close cost ";
                        Log.e("ParallelSaveRequest", "There is no file for this uri. we can still use temp file.", new Object[0]);
                        parcelFileDescriptorOpenFileDescriptor = null;
                        Log.d("ParallelSaveRequest", " createParcelFileDescriptor cost " + (System.currentTimeMillis() - jCurrentTimeMillis6), new Object[0]);
                        long jCurrentTimeMillis7 = System.currentTimeMillis();
                        fileCreateTempFile = File.createTempFile(new File(str8).getName(), ".temp");
                        try {
                            try {
                                g.a aVar = new g.a(fileCreateTempFile.getPath(), null, i20, i21, 0);
                                Log.d("ParallelSaveRequest", "HeifWriter.Builder cost " + (System.currentTimeMillis() - jCurrentTimeMillis7), new Object[0]);
                                long jCurrentTimeMillis8 = System.currentTimeMillis();
                                if (oVar.f7796v) {
                                }
                                int i22 = oVar.f7788r.f7860u;
                                aVar.b(i14);
                                aVar.c(i22);
                                gVarA = aVar.a();
                                gVarA.b(false);
                                gVarA.f3403l = true;
                                gVarA.f3399h.f3348f.start();
                                Log.d("ParallelSaveRequest", "HeifWriter.start cost " + (System.currentTimeMillis() - jCurrentTimeMillis8), new Object[0]);
                                jCurrentTimeMillis = System.currentTimeMillis();
                                gVarA.b(true);
                                i13 = gVarA.f3395a;
                                try {
                                    if (i13 == 0) {
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    obj = str7;
                                    Log.e("ParallelSaveRequest", str + e.getMessage(), e);
                                    Ih.e.a(parcelFileDescriptorOpenFileDescriptor);
                                    if (fileCreateTempFile != null) {
                                    }
                                    bArrL = bArr5;
                                    obj2 = obj;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                file = fileCreateTempFile;
                                Ih.e.a(parcelFileDescriptorOpenFileDescriptor);
                                if (file != null) {
                                    file.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            obj = bArr4;
                        }
                        Log.e("ParallelSaveRequest", str + e.getMessage(), e);
                        Ih.e.a(parcelFileDescriptorOpenFileDescriptor);
                        if (fileCreateTempFile != null) {
                        }
                        bArrL = bArr5;
                        obj2 = obj;
                        Log.d("ParallelSaveRequest", "saveHeif: cost %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis6));
                        Log.d("ParallelSaveRequest", W.a(jCurrentTimeMillis5, "ms", N.j("ParallelSaveRequest", "saveHeif: byte[] length is %d, if 0 use FileDescriptor to storage else temp file", new Object[]{Integer.valueOf(bArrL.length)}, "processCvWatermark to save heif cost=")), new Object[0]);
                        mapB = d.b(c2808a.f23039q, oVar);
                        Heif heif2 = new Heif(bArrL);
                        bVar = c2808a.f23039q;
                        String str9 = "";
                        if (bVar == null) {
                        }
                        if (!mapB.isEmpty()) {
                        }
                        byte[] bytes = heif2.toBytes();
                        heif2.release();
                        hVar = hVar2;
                        bArr3 = bytes;
                        bArr2 = obj2;
                        if (i11 == 0) {
                        }
                        oVar.j(bArr3);
                        hVar.f7705a = bArr == null ? z4 : false;
                    }
                } catch (Exception unused3) {
                    str = "saveHeif exception: ";
                    str2 = "HeifWriter.addExifData cost ";
                    bArr4 = bArr10;
                }
            } catch (Exception unused4) {
                str = "saveHeif exception: ";
                str2 = "HeifWriter.addExifData cost ";
                bArr4 = bArr10;
                str3 = "HeifWriter.close cost ";
                bArr5 = bArr11;
            }
            try {
                Log.d("ParallelSaveRequest", " createParcelFileDescriptor cost " + (System.currentTimeMillis() - jCurrentTimeMillis6), new Object[0]);
                long jCurrentTimeMillis72 = System.currentTimeMillis();
                fileCreateTempFile = File.createTempFile(new File(str8).getName(), ".temp");
                g.a aVar2 = new g.a(fileCreateTempFile.getPath(), null, i20, i21, 0);
                Log.d("ParallelSaveRequest", "HeifWriter.Builder cost " + (System.currentTimeMillis() - jCurrentTimeMillis72), new Object[0]);
                long jCurrentTimeMillis82 = System.currentTimeMillis();
                if (oVar.f7796v) {
                    aVar2.f3388k = 1;
                    aVar2.f3389l = 4;
                }
                int i222 = oVar.f7788r.f7860u;
                aVar2.b(i14);
                aVar2.c(i222);
                gVarA = aVar2.a();
                gVarA.b(false);
                gVarA.f3403l = true;
                gVarA.f3399h.f3348f.start();
                Log.d("ParallelSaveRequest", "HeifWriter.start cost " + (System.currentTimeMillis() - jCurrentTimeMillis82), new Object[0]);
                jCurrentTimeMillis = System.currentTimeMillis();
                gVarA.b(true);
                i13 = gVarA.f3395a;
            } catch (Exception e4) {
                e = e4;
                obj = bArr4;
                fileCreateTempFile = null;
            } catch (Throwable th3) {
                th = th3;
                file = null;
            }
            if (i13 == 0) {
                throw new IllegalStateException("Not valid in input mode " + i13);
            }
            try {
                synchronized (gVarA) {
                    try {
                        Ha.f fVar2 = gVarA.f3399h;
                        if (fVar2 != null) {
                            if (fVar2.f3355j != 0) {
                                throw new IllegalStateException("addYuvBuffer is only allowed in buffer input mode");
                            }
                            if (bArr4 != null) {
                                byte[] bArr12 = bArr4;
                                if (bArr12.length == ((fVar2.f3356k * fVar2.f3357l) * 3) / 2) {
                                    fVar2.a(bArr12);
                                    bArr6 = bArr12;
                                }
                            }
                            throw new IllegalArgumentException("invalid data");
                        }
                        bArr6 = bArr4;
                        Log.d("ParallelSaveRequest", "HeifWriter.addYuvBuffer cost %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        if (bArrE == null || bArrE.length <= 0) {
                            Log.w("ParallelSaveRequest", "saveHeif: no exif data", new Object[0]);
                        } else {
                            long jCurrentTimeMillis9 = System.currentTimeMillis();
                            gVarA.a(bArrE.length, bArrE);
                            Log.d("ParallelSaveRequest", str2 + (System.currentTimeMillis() - jCurrentTimeMillis9), new Object[0]);
                        }
                        long jCurrentTimeMillis10 = System.currentTimeMillis();
                        gVarA.e();
                        Log.d("ParallelSaveRequest", "HeifWriter.stop cost " + (System.currentTimeMillis() - jCurrentTimeMillis10), new Object[0]);
                        long jCurrentTimeMillis11 = System.currentTimeMillis();
                        gVarA.close();
                        Log.d("ParallelSaveRequest", str3 + (System.currentTimeMillis() - jCurrentTimeMillis11), new Object[0]);
                        bArrL = C2712j.L(fileCreateTempFile);
                        Ih.e.a(parcelFileDescriptorOpenFileDescriptor);
                        fileCreateTempFile.delete();
                        obj2 = bArr6;
                        Log.d("ParallelSaveRequest", "saveHeif: cost %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis6));
                        Log.d("ParallelSaveRequest", W.a(jCurrentTimeMillis5, "ms", N.j("ParallelSaveRequest", "saveHeif: byte[] length is %d, if 0 use FileDescriptor to storage else temp file", new Object[]{Integer.valueOf(bArrL.length)}, "processCvWatermark to save heif cost=")), new Object[0]);
                        mapB = d.b(c2808a.f23039q, oVar);
                        Heif heif22 = new Heif(bArrL);
                        bVar = c2808a.f23039q;
                        String str92 = "";
                        if (bVar == null) {
                            z4 = true;
                        } else {
                            p pVar4 = oVar.f7788r;
                            int i23 = pVar4.f7862w;
                            boolean z15 = pVar4.f7863x;
                            int i24 = pVar4.f7837f0;
                            boolean z16 = pVar4.f7833c0;
                            boolean z17 = pVar4.f7834d0;
                            boolean z18 = pVar4.f7841h0;
                            boolean z19 = oVar.f7735D;
                            C2838a c2838a = new C2838a();
                            c2838a.d = null;
                            C3492e c3492eG = r9.f.g(bVar.b, bVar.f18233c, i23);
                            C3490c c3490cD = r9.f.d(z15, bVar);
                            C3493f c3493fH = r9.f.h(z15, bVar);
                            C3491d c3491dE = r9.f.e(i24, bVar.f18232a, z16, z17, z18, z19);
                            if (c3492eG != null) {
                                c2838a.a(c3492eG);
                            }
                            if (c3490cD != null) {
                                c2838a.a(c3490cD);
                            }
                            if (c3493fH != null) {
                                c2838a.a(c3493fH);
                            }
                            if (c3491dE != null) {
                                c2838a.a(c3491dE);
                            }
                            try {
                                interfaceC2662dC = c2838a.c(null);
                            } catch (C2661c | IOException e7) {
                                Log.e("XmpMetaUtil", "getXmpMeta Error", e7);
                                Log.e("XmpMetaUtil", "getXmpMeta Error, return null", new Object[0]);
                                interfaceC2662dC = null;
                            }
                            try {
                                fVar = new k.f();
                                z4 = true;
                            } catch (C2661c e10) {
                                e = e10;
                                z4 = true;
                            }
                            try {
                                fVar.e(64, true);
                                fVar.e(16, true);
                                C2740q c2740q = C2663e.f22296a;
                                if (!(interfaceC2662dC instanceof C2735l)) {
                                    throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
                                }
                                fVar.e(3, false);
                                fVar.e(2, true);
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(2048);
                                r.a((C2735l) interfaceC2662dC, byteArrayOutputStream, fVar);
                                try {
                                    string = byteArrayOutputStream.toString(fVar.f());
                                } catch (UnsupportedEncodingException unused5) {
                                    string = byteArrayOutputStream.toString();
                                }
                                str92 = string;
                            } catch (C2661c e11) {
                                e = e11;
                                Log.w("HeifWatermarkHelper", "Failed to getHeifXmp", e);
                            }
                        }
                        if (!mapB.isEmpty()) {
                            for (Map.Entry entry2 : mapB.entrySet()) {
                                String str10 = (String) entry2.getKey();
                                byte[] bArr13 = (byte[]) entry2.getValue();
                                String str11 = str5;
                                if (str11.equals(entry2.getKey())) {
                                    cls = cls2;
                                    d.a(heif22, (byte[]) entry2.getValue(), cls);
                                } else {
                                    cls = cls2;
                                    if ("subImage".equals(str10)) {
                                        d.a(heif22, bArr13, SubMetaData.class);
                                    } else if ("lensWatermark".equals(str10)) {
                                        d.a(heif22, bArr13, LensMetaData.class);
                                    } else if ("timeWatermark".equals(str10)) {
                                        d.a(heif22, bArr13, TimeMetaData.class);
                                    }
                                }
                                cls2 = cls;
                                str5 = str11;
                            }
                            HeifImage primaryImage = heif22.getPrimaryImage();
                            HeifMetadata xmp = primaryImage.getXMP();
                            if (xmp == null) {
                                xmp = new XmpHeifMetaData();
                                primaryImage.addMetadata(xmp);
                            }
                            if (str92 != null) {
                                xmp.setData(str92.getBytes(StandardCharsets.UTF_8));
                            }
                        }
                        byte[] bytes2 = heif22.toBytes();
                        heif22.release();
                        hVar = hVar2;
                        bArr3 = bytes2;
                        bArr2 = obj2;
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
            Log.e("ParallelSaveRequest", str + e.getMessage(), e);
            Ih.e.a(parcelFileDescriptorOpenFileDescriptor);
            if (fileCreateTempFile != null) {
                fileCreateTempFile.delete();
            }
            bArrL = bArr5;
            obj2 = obj;
            Log.d("ParallelSaveRequest", "saveHeif: cost %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis6));
            Log.d("ParallelSaveRequest", W.a(jCurrentTimeMillis5, "ms", N.j("ParallelSaveRequest", "saveHeif: byte[] length is %d, if 0 use FileDescriptor to storage else temp file", new Object[]{Integer.valueOf(bArrL.length)}, "processCvWatermark to save heif cost=")), new Object[0]);
            mapB = d.b(c2808a.f23039q, oVar);
            Heif heif222 = new Heif(bArrL);
            bVar = c2808a.f23039q;
            String str922 = "";
            if (bVar == null) {
            }
            if (!mapB.isEmpty()) {
            }
            byte[] bytes22 = heif222.toBytes();
            heif222.release();
            hVar = hVar2;
            bArr3 = bytes22;
            bArr2 = obj2;
        } else {
            bArr = bArr9;
            z4 = true;
            i11 = i17;
            byte[] bArr14 = bArr10;
            byte[] bArrA = i11 == 0 ? fVarH.a(i14) : bArr14;
            StringBuilder sbG = Mf.f.g(i14, "processCvWatermark: YUV compressToJpeg quality=", ", has iccData=");
            sbG.append(bArr != null);
            sbG.append(", cost=");
            sbG.append(System.currentTimeMillis() - jCurrentTimeMillis3);
            sbG.append("ms");
            Log.d("ParallelSaveRequest", sbG.toString(), new Object[0]);
            long jCurrentTimeMillis12 = System.currentTimeMillis();
            h hVar3 = hVar2;
            a(hVar3.a(bArrA), totalCaptureResult2, i19, i18, c2808a);
            int i25 = oVar.f7760c;
            if ((i15 != 171 || i25 == 16 || i25 == 102) && !j.L()) {
                i12 = 0;
                Log.d("ParallelSaveRequest", "write XMP", new Object[0]);
            } else {
                i12 = 0;
            }
            Log.w("ParallelSaveRequest", W.a(jCurrentTimeMillis12, "ms", new StringBuilder("processCvWatermark: write exif cost=")), new Object[i12]);
            bArr3 = bArrA;
            hVar = hVar3;
            bArr2 = bArr14;
        }
        if (i11 == 0) {
            C2844b.a.f23291a.c(bArr2);
        }
        oVar.j(bArr3);
        hVar.f7705a = bArr == null ? z4 : false;
    }
}
