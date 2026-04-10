package Xa;

import A.B2;
import A.C0589l2;
import A.C0627t1;
import A.O;
import A.R2;
import A.S;
import Bb.b;
import Bb.c;
import Jg.i;
import P9.o;
import P9.p;
import Ta.d;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ba.h;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.ocr.sdk.imgprocess.DocumentProcessJNI;
import com.xiaomi.onetrack.util.ab;
import f8.C2346a;
import f8.C2347b;
import h.C2663e;
import ha.C2696a;
import he.C2702a;
import i.C2735l;
import i.C2740q;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Optional;
import k6.C2839b;
import kotlin.jvm.internal.l;
import l4.C2877d;
import org.xmlpull.v1.XmlSerializer;
import v9.f;

/* JADX INFO: loaded from: classes5.dex */
@JacocoIgnore(ignore = false, key = "isSupportDocumentMode2", type = 0)
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f10101a;
    public final Ua.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public cb.c f10102c;

    public a(d dVar, Ua.a aVar) {
        this.f10101a = dVar;
        this.b = aVar;
    }

    @Override // Bb.e
    @NonNull
    public final Bb.d<byte[], b> a(@NonNull Bb.d<byte[], b> dVar) throws Throwable {
        byte[] bArr = dVar.f1093a;
        U u10 = dVar.b;
        o<?> oVar = u10.f1092h;
        p pVar = (p) Optional.ofNullable(oVar).map(new C0627t1(9)).orElse(null);
        if (oVar != null && pVar != null) {
            try {
                C2347b c2347bC = C2346a.c(bArr);
                if (c2347bC != null) {
                    int iR = oVar.f7789r0.a(bArr).r();
                    c2347bC.V(null);
                    c2347bC.R("docPhoto", String.valueOf(1));
                    if (!u10.e) {
                        f fVar = u10.f1091g;
                        C2877d.a aVarH = C2877d.h(c2347bC, bArr);
                        aVarH.f23530c = u10.f1089c;
                        aVarH.f23539n = u10.f1090f;
                        aVarH.f23531f = fVar;
                        aVarH.b(iR, u10.f1088a, u10.b);
                        aVarH.f23535j = u10.d;
                        aVarH.f23538m = oVar.f7739H;
                        aVarH.c();
                    }
                    C2877d.c(c2347bC, i.k());
                    byte[] bArrB = b(bArr, pVar.f7865z, iR, c2347bC);
                    if (bArrB != null) {
                        return new Bb.d<>(bArrB, u10, true, true, false);
                    }
                } else {
                    Log.w("DocPhotoInterceptor", "intercept: create ExifInterface error", new Object[0]);
                }
            } catch (Exception e) {
                Log.w("DocPhotoInterceptor", S.h(e, new StringBuilder("intercept: error ")), new Object[0]);
            }
        }
        return dVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:121:0x0292 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Nullable
    public final byte[] b(byte[] bArr, int i10, int i11, C2347b c2347b) throws Throwable {
        int i12;
        float[] fArr;
        Bitmap bitmap;
        int i13;
        String str;
        String str2;
        String string;
        int i14;
        String string2;
        Bitmap bitmapNativeCropAndEnhanceBitmap;
        Ua.a aVar = this.b;
        h hVar = aVar.f8782a;
        int i15 = hVar.b;
        int i16 = hVar.f11476c;
        byte[] bArr2 = hVar.f11475a;
        float[] fArr2 = aVar.b;
        String str3 = aVar.f8783c;
        String str4 = aVar.d;
        StringBuilder sbB = C0589l2.b(i15, i16, "processDocPhoto: previewSize=", "x", ", previewDataLength=");
        sbB.append(bArr2.length);
        sbB.append(", previewPoints=");
        sbB.append(Arrays.toString(fArr2));
        sbB.append(", docEffect=");
        sbB.append(str3);
        sbB.append(", shootOrientation=");
        sbB.append(i10);
        sbB.append(", orientation=");
        sbB.append(i11);
        Log.d("DocPhotoInterceptor", sbB.toString(), new Object[0]);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        C2702a c2702a = this.f10101a.f8522a.f22393a.get();
        if (c2702a == null) {
            fArr = new float[0];
            i12 = 0;
        } else {
            Log.i("DocumentProcess", B2.e(i10, i11, "sensorOrient:", ", bitmapOrient:"), new Object[0]);
            int i17 = -((i10 + 90) - i11);
            ?? r22 = (i17 == -90 || i17 == 270) ? C2702a.c.d : (i17 == 90 || i17 == -270) ? C2702a.c.b : (i17 == 180 || i17 == -180) ? C2702a.c.f22488c : C2702a.c.f22487a;
            float[] fArr3 = new float[8];
            Object obj = c2702a.b;
            synchronized (obj) {
                try {
                    try {
                        i12 = 0;
                        DocumentProcessJNI.nativeAlignDocumentBitmap(c2702a.f22483a, bArr2, bitmapDecodeByteArray, i15, i16, fArr2, fArr3, r22.ordinal());
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r22 = obj;
                    throw th;
                }
            }
            fArr = fArr3;
        }
        Log.d("DocPhotoInterceptor", O.d(new StringBuilder("processDocPhoto: alignPoints="), fArr), new Object[i12]);
        C2702a c2702a2 = this.f10101a.f8522a.f22393a.get();
        byte[] byteArray = null;
        if (c2702a2 == null || fArr.length != 8) {
            bitmap = null;
        } else {
            C2702a.EnumC0309a enumC0309aA = C2696a.a(str3);
            synchronized (c2702a2.b) {
                bitmapNativeCropAndEnhanceBitmap = DocumentProcessJNI.nativeCropAndEnhanceBitmap(c2702a2.f22483a, bitmapDecodeByteArray, fArr, enumC0309aA.ordinal(), 2, false);
            }
            bitmap = bitmapNativeCropAndEnhanceBitmap;
        }
        d dVar = this.f10101a;
        if (dVar.b.getAndUpdate(new Ta.b()) == 1 && dVar.f8524f) {
            dVar.a();
        }
        if (bitmap == null || bitmap.isRecycled() || bitmap.getAllocationByteCount() <= 0) {
            Log.w("DocPhotoInterceptor", "processDocPhoto: doCropAndEnhance bitmap is null!!!", new Object[i12]);
            return null;
        }
        if (TextUtils.isEmpty(str4)) {
            i13 = 8;
            str = str4;
            str2 = str3;
        } else {
            Log.d("DocPhotoInterceptor", "processDocPhoto: drawing privacy watermark started", new Object[i12]);
            if (this.f10102c == null) {
                this.f10102c = new cb.c();
            }
            i13 = 8;
            str = str4;
            str2 = str3;
            this.f10102c.a(new Canvas(bitmap), str4, bitmap.getWidth(), bitmap.getHeight(), i11);
            Log.d("DocPhotoInterceptor", "processDocPhoto: drawing privacy watermark end", new Object[i12]);
        }
        R2 r23 = R2.NORMAL;
        byte[] bArrF = C2346a.f(c2347b, C1115e.f(96, bitmap));
        long length = bArr.length;
        try {
            StringWriter stringWriter = new StringWriter();
            try {
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                xmlSerializerNewSerializer.setOutput(stringWriter);
                xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                xmlSerializerNewSerializer.startTag(null, "docPhoto");
                xmlSerializerNewSerializer.attribute(null, "version", String.valueOf(1));
                xmlSerializerNewSerializer.attribute(null, "enhanceType", str2);
                if (fArr.length != i13) {
                    string2 = null;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    for (float f10 : fArr) {
                        sb2.append(f10);
                        sb2.append(ab.b);
                    }
                    sb2.deleteCharAt(sb2.length() - 1);
                    string2 = sb2.toString();
                }
                xmlSerializerNewSerializer.attribute(null, "cropPoints", string2);
                xmlSerializerNewSerializer.attribute(null, "rawLength", String.valueOf(length));
                xmlSerializerNewSerializer.attribute(null, "privacyWatermark", str);
                xmlSerializerNewSerializer.endTag(null, "docPhoto");
                xmlSerializerNewSerializer.endDocument();
                string = stringWriter.toString();
                try {
                    stringWriter.close();
                } catch (IOException e) {
                    e = e;
                    Log.w("XmpTool", e);
                    Log.d("XmpTool", "build xmp string error", new Object[0]);
                }
            } catch (Throwable th4) {
                try {
                    stringWriter.close();
                    throw th4;
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                    throw th4;
                }
            }
        } catch (IOException e2) {
            e = e2;
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            byteArray = bArrF;
        } else {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrF);
                    try {
                        int i18 = C2839b.f23279a;
                        C2740q c2740q = C2663e.f22296a;
                        C2735l c2735l = new C2735l();
                        c2735l.o("http://ns.xiaomi.com/photos/1.0/camera/", "XMPMeta", string);
                        C2839b.e(byteArrayInputStream, byteArrayOutputStream, c2735l);
                        byteArray = byteArrayOutputStream.toByteArray();
                        Log.d("XmpTool", " built xmp data complete", new Object[0]);
                        byteArrayInputStream.close();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e4) {
                Log.w("XmpTool", e4);
                i14 = 0;
                Log.e("XmpTool", "build xmp bytes error", new Object[0]);
            }
        }
        i14 = 0;
        l.f(byteArray, "<this>");
        byte[] bArr3 = new byte[byteArray.length + bArr.length];
        i.e(byteArray, bArr3, i14, i14, byteArray.length);
        i.e(bArr, bArr3, byteArray.length, i14, bArr.length);
        Log.d("DocPhotoInterceptor", "processDocPhoto: parse document X", new Object[i14]);
        return bArr3;
    }
}
