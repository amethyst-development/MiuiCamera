package com.xiaomi.cam.watermark;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.Keep;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import rf.C3247e;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import uc.v;
import ve.C3508a;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 :2\u00020\u0001:\u0002;<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ;\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010'J;\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010(\u001a\u0004\u0018\u00010\u00042\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010.JG\u00103\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u00107R\u0016\u00108\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/xiaomi/cam/watermark/WatermarkRemover;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "srcBitmap", "Lve/a;", "resultPendant", "", "jpegOrientation", "jpegQuality", "", "iccData", "Lcom/xiaomi/cam/watermark/WatermarkRemover$b;", "processInternal", "(Landroid/graphics/Bitmap;Lve/a;II[B)Lcom/xiaomi/cam/watermark/WatermarkRemover$b;", "Landroid/graphics/Rect;", "rect", "maxWidth", "maxHeight", "makeRectSafe", "(Landroid/graphics/Rect;II)Landroid/graphics/Rect;", "processExternal", "(Lve/a;)Lcom/xiaomi/cam/watermark/WatermarkRemover$b;", "processWith", "()Lcom/xiaomi/cam/watermark/WatermarkRemover$b;", "pendant", "findPendantRect", "(Lve/a;)Landroid/graphics/Rect;", "bitmap", "Landroid/graphics/Bitmap$CompressFormat;", IjkMediaMeta.IJKM_KEY_FORMAT, "quality", "bitmapToByteArray", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$CompressFormat;I[B)[B", "jpegData", "insertIccProfileIntoJpeg", "([B[B)[B", "createIccMarkerSegment", "([B)[B", "source", "x", "y", "width", "height", "safeCropBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;", "Luc/v;", "watermarkConfig", "", "wmDec", "getWatermarkData", "(Landroid/graphics/Bitmap;Lve/a;Luc/v;Ljava/lang/String;II[B)Lcom/xiaomi/cam/watermark/WatermarkRemover$b;", "degrees", "rotateBitmap", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "mWmDec", "Ljava/lang/String;", "Companion", "a", "b", "watermark-manager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WatermarkRemover {
    private static final String TAG = "WatermarkRemover";
    private String mWmDec;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f18232a;
        public final byte[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f18233c;
        public final byte[] d;
        public final Rect e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f18234f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Rect f18235g;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b() {
            this(127, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.a(this.f18232a, bVar.f18232a) && l.a(this.b, bVar.b) && l.a(this.f18233c, bVar.f18233c) && l.a(this.d, bVar.d) && l.a(this.e, bVar.e) && l.a(this.f18234f, bVar.f18234f) && l.a(this.f18235g, bVar.f18235g);
        }

        public final int hashCode() {
            Rect rect = this.f18232a;
            int iHashCode = (rect == null ? 0 : rect.hashCode()) * 31;
            byte[] bArr = this.b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            Rect rect2 = this.f18233c;
            int iHashCode3 = (iHashCode2 + (rect2 == null ? 0 : rect2.hashCode())) * 31;
            byte[] bArr2 = this.d;
            int iHashCode4 = (iHashCode3 + (bArr2 == null ? 0 : Arrays.hashCode(bArr2))) * 31;
            Rect rect3 = this.e;
            int iHashCode5 = (iHashCode4 + (rect3 == null ? 0 : rect3.hashCode())) * 31;
            byte[] bArr3 = this.f18234f;
            int iHashCode6 = (iHashCode5 + (bArr3 == null ? 0 : Arrays.hashCode(bArr3))) * 31;
            Rect rect4 = this.f18235g;
            return iHashCode6 + (rect4 != null ? rect4.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("WatermarkData(");
            sb2.append("srcBitmapRect=" + this.f18232a + ", ");
            byte[] bArr = this.b;
            sb2.append("subimageByte=" + (bArr != null ? Integer.valueOf(bArr.length) : "null") + ", ");
            sb2.append("subimageRect=" + this.f18233c + ", ");
            byte[] bArr2 = this.d;
            sb2.append("moveBitmap1Byte=" + (bArr2 != null ? Integer.valueOf(bArr2.length) : "null") + ", ");
            sb2.append("moveBitmap1Rect=" + this.e + ", ");
            byte[] bArr3 = this.f18234f;
            sb2.append("moveBitmap2Byte=" + (bArr3 != null ? Integer.valueOf(bArr3.length) : "null") + ", ");
            StringBuilder sb3 = new StringBuilder("moveBitmap2Rect=");
            sb3.append(this.f18235g);
            sb2.append(sb3.toString());
            sb2.append(")");
            String string = sb2.toString();
            l.e(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000d: CONSTRUCTOR 
          (wrap:android.graphics.Rect:?: TERNARY null = ((wrap:int:0x0000: ARITH (r9v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (null android.graphics.Rect) : (r10v0 android.graphics.Rect))
          (null byte[])
          (null android.graphics.Rect)
          (null byte[])
          (null android.graphics.Rect)
          (null byte[])
          (null android.graphics.Rect)
         A[MD:(android.graphics.Rect, byte[], android.graphics.Rect, byte[], android.graphics.Rect, byte[], android.graphics.Rect):void (m)] (LINE:2) call: com.xiaomi.cam.watermark.WatermarkRemover.b.<init>(android.graphics.Rect, byte[], android.graphics.Rect, byte[], android.graphics.Rect, byte[], android.graphics.Rect):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ b(int i10, Rect rect) {
            this((i10 & 1) != 0 ? null : rect, null, null, null, null, null, null);
        }

        public b(Rect rect, byte[] bArr, Rect rect2, byte[] bArr2, Rect rect3, byte[] bArr3, Rect rect4) {
            this.f18232a = rect;
            this.b = bArr;
            this.f18233c = rect2;
            this.d = bArr2;
            this.e = rect3;
            this.f18234f = bArr3;
            this.f18235g = rect4;
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18236a;

        static {
            int[] iArr = new int[Bitmap.CompressFormat.values().length];
            try {
                iArr[Bitmap.CompressFormat.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f18236a = iArr;
        }
    }

    private final byte[] bitmapToByteArray(Bitmap bitmap, Bitmap.CompressFormat format, int quality, byte[] iccData) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            boolean zCompress = bitmap.compress(format, c.f18236a[format.ordinal()] == 1 ? C3247e.s(quality, 0, 100) : 100, byteArrayOutputStream);
            byteArrayOutputStream.close();
            if (!zCompress) {
                return null;
            }
            byte[] jpegData = byteArrayOutputStream.toByteArray();
            if (iccData == null) {
                return jpegData;
            }
            String str = this.mWmDec;
            if (str == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l(TAG, str + " write iccData:" + iccData.length);
            l.e(jpegData, "jpegData");
            return insertIccProfileIntoJpeg(jpegData, iccData);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ byte[] bitmapToByteArray$default(WatermarkRemover watermarkRemover, Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i10, byte[] bArr, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        if ((i11 & 4) != 0) {
            i10 = 90;
        }
        if ((i11 & 8) != 0) {
            bArr = null;
        }
        return watermarkRemover.bitmapToByteArray(bitmap, compressFormat, i10, bArr);
    }

    private final byte[] createIccMarkerSegment(byte[] iccData) {
        byte[] bytes = "ICC_PROFILE".getBytes(Cg.a.f1784c);
        l.e(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        byte[] bArrCopyOf = Arrays.copyOf(bytes, length + 1);
        bArrCopyOf[length] = 0;
        int length2 = bArrCopyOf.length + 2 + iccData.length;
        int i10 = length2 + 2;
        byte[] bArr = new byte[length2 + 4];
        bArr[0] = -1;
        bArr[1] = -30;
        bArr[2] = (byte) ((i10 >> 8) & 255);
        bArr[3] = (byte) (i10 & 255);
        System.arraycopy(bArrCopyOf, 0, bArr, 4, bArrCopyOf.length);
        int length3 = bArrCopyOf.length;
        bArr[4 + length3] = 1;
        bArr[length3 + 5] = 1;
        System.arraycopy(iccData, 0, bArr, length3 + 6, iccData.length);
        return bArr;
    }

    private final Rect findPendantRect(C3508a pendant) {
        return pendant != null ? pendant.e() : new Rect();
    }

    private final byte[] insertIccProfileIntoJpeg(byte[] jpegData, byte[] iccData) {
        try {
            if (jpegData.length >= 2 && jpegData[0] == -1 && jpegData[1] == -40) {
                byte[] bArrCreateIccMarkerSegment = createIccMarkerSegment(iccData);
                byte[] bArr = new byte[jpegData.length + bArrCreateIccMarkerSegment.length];
                bArr[0] = jpegData[0];
                bArr[1] = jpegData[1];
                System.arraycopy(bArrCreateIccMarkerSegment, 0, bArr, 2, bArrCreateIccMarkerSegment.length);
                System.arraycopy(jpegData, 2, bArr, bArrCreateIccMarkerSegment.length + 2, jpegData.length - 2);
                return bArr;
            }
            return jpegData;
        } catch (Exception unused) {
            return jpegData;
        }
    }

    private final Rect makeRectSafe(Rect rect, int maxWidth, int maxHeight) {
        Rect rect2 = new Rect(C3247e.s(rect.left, 0, maxWidth), C3247e.s(rect.top, 0, maxHeight), C3247e.s(rect.right, 0, maxWidth), C3247e.s(rect.bottom, 0, maxHeight));
        Ag.a.l(TAG, "makeRectSafe rect: " + rect + " maxWidth:" + maxWidth + " maxHeight:" + maxHeight + " safeRect:" + rect2);
        return rect2;
    }

    private final b processExternal(C3508a resultPendant) {
        String str = this.mWmDec;
        if (str == null) {
            l.n("mWmDec");
            throw null;
        }
        Ag.a.l(TAG, str.concat(" processExternal"));
        Rect rectFindPendantRect = findPendantRect(resultPendant.c("src_image_view"));
        Rect rect = new Rect(rectFindPendantRect.left, rectFindPendantRect.top, rectFindPendantRect.width(), rectFindPendantRect.height());
        String str2 = this.mWmDec;
        if (str2 == null) {
            l.n("mWmDec");
            throw null;
        }
        Ag.a.l(TAG, str2 + " processExternal srcImageRect:" + rect);
        return new b(126, rect);
    }

    private final b processInternal(Bitmap srcBitmap, C3508a resultPendant, int jpegOrientation, int jpegQuality, byte[] iccData) {
        int i10;
        byte[] bArr;
        Rect rect;
        int i11;
        int i12;
        Rect rectMakeRectSafe;
        byte[] bArr2;
        Rect rect2;
        byte[] bArr3;
        byte[] bArrBitmapToByteArray$default;
        Rect rect3;
        byte[] bArr4;
        Rect rect4;
        byte[] bArrBitmapToByteArray$default2;
        byte[] bArrBitmapToByteArray$default3;
        Rect rectMakeRectSafe2;
        int iWidth;
        int iWidth2;
        int iHeight;
        int iWidth3;
        String str = this.mWmDec;
        if (str == null) {
            l.n("mWmDec");
            throw null;
        }
        Ag.a.l(TAG, str.concat(" processInternal"));
        C3508a c3508aC = resultPendant.c("watermark_container");
        Rect rectFindPendantRect = findPendantRect(c3508aC);
        Rect rect5 = new Rect(rectFindPendantRect.left - 4, rectFindPendantRect.top - 4, rectFindPendantRect.right + 4, rectFindPendantRect.bottom + 4);
        C3508a c3508aC2 = resultPendant.c("move_group_1");
        Rect rectFindPendantRect2 = findPendantRect(c3508aC2);
        C3508a c3508aC3 = resultPendant.c("move_group_2");
        Rect rectFindPendantRect3 = findPendantRect(c3508aC3);
        String str2 = this.mWmDec;
        if (str2 == null) {
            l.n("mWmDec");
            throw null;
        }
        Ag.a.l(TAG, str2 + " jpegOrientation:" + jpegOrientation + " subimagePendantRect:" + rect5 + " movePendant1Rect:" + rectFindPendantRect2 + " movePendant2Rect:" + rectFindPendantRect3);
        int i13 = resultPendant.f29379g;
        int i14 = resultPendant.f29380h;
        Bitmap bitmapSafeCropBitmap = safeCropBitmap(srcBitmap, rect5.left, rect5.top, rect5.width(), rect5.height());
        if (bitmapSafeCropBitmap != null) {
            String str3 = this.mWmDec;
            if (str3 == null) {
                l.n("mWmDec");
                throw null;
            }
            String msg = str3.concat(" safeCropBitmap success");
            l.f(msg, "msg");
            Log.i("CCW_".concat(TAG), msg, (Throwable) null);
            byte[] bArrBitmapToByteArray = bitmapToByteArray(rotateBitmap(bitmapSafeCropBitmap, 360 - jpegOrientation), Bitmap.CompressFormat.JPEG, jpegQuality, iccData);
            if (jpegOrientation != 90) {
                if (jpegOrientation == 180) {
                    i10 = i13;
                    iWidth = (i10 - rect5.width()) - rect5.left;
                    iWidth2 = (i14 - rect5.height()) - rect5.top;
                } else if (jpegOrientation != 270) {
                    iWidth = rect5.left;
                    iWidth2 = rect5.top;
                    i10 = i13;
                } else {
                    iWidth = (i14 - rect5.height()) - rect5.top;
                    iWidth2 = rect5.left;
                    iHeight = rect5.height();
                    iWidth3 = rect5.width();
                    i10 = i13;
                }
                iHeight = 0;
                iWidth3 = 0;
            } else {
                i10 = i13;
                iWidth = rect5.top;
                iWidth2 = (i10 - rect5.width()) - rect5.left;
                iHeight = rect5.height();
                iWidth3 = rect5.width();
            }
            Rect rectMakeRectSafe3 = jpegOrientation % 180 == 0 ? makeRectSafe(new Rect(iWidth, iWidth2, iHeight, iWidth3), i10, i14) : makeRectSafe(new Rect(iWidth, iWidth2, iHeight, iWidth3), i14, i10);
            bArr = bArrBitmapToByteArray;
            rect = rectMakeRectSafe3;
        } else {
            i10 = i13;
            bArr = null;
            rect = null;
        }
        boolean z4 = rectFindPendantRect2.width() > 0 && rectFindPendantRect2.height() > 0;
        boolean z7 = rectFindPendantRect3.width() > 0 && rectFindPendantRect3.height() > 0;
        if (z4 || z7) {
            String str4 = this.mWmDec;
            if (str4 == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l(TAG, str4.concat(" Need to move two watermarks"));
            if (z4) {
                if (c3508aC2 != null) {
                    Bitmap bitmapJ = C3508a.j(c3508aC2, null, srcBitmap.getColorSpace(), i10, i14, 17);
                    rectMakeRectSafe = makeRectSafe(new Rect(rectFindPendantRect2.left, (i14 - rectFindPendantRect2.top) - rectFindPendantRect2.height(), rectFindPendantRect2.width(), rectFindPendantRect2.height()), i10, i14);
                    i11 = i10;
                    i12 = i14;
                    bArrBitmapToByteArray$default2 = bitmapToByteArray$default(this, bitmapJ, Bitmap.CompressFormat.PNG, 0, null, 12, null);
                } else {
                    i11 = i10;
                    i12 = i14;
                    bArrBitmapToByteArray$default2 = null;
                    rectMakeRectSafe = null;
                }
                bArr2 = bArrBitmapToByteArray$default2;
            } else {
                i11 = i10;
                i12 = i14;
                String str5 = this.mWmDec;
                if (str5 == null) {
                    l.n("mWmDec");
                    throw null;
                }
                Ag.a.l(TAG, str5.concat(" moveBitmap1 has no content "));
                rectMakeRectSafe = null;
                bArr2 = null;
            }
            if (z7) {
                if (c3508aC3 != null) {
                    Bitmap bitmapJ2 = C3508a.j(c3508aC3, null, srcBitmap.getColorSpace(), i11, i12, 17);
                    Rect rectMakeRectSafe4 = makeRectSafe(new Rect((i11 - rectFindPendantRect3.left) - rectFindPendantRect3.width(), (i12 - rectFindPendantRect3.top) - rectFindPendantRect3.height(), rectFindPendantRect3.width(), rectFindPendantRect3.height()), i11, i12);
                    bArrBitmapToByteArray$default = bitmapToByteArray$default(this, bitmapJ2, Bitmap.CompressFormat.PNG, 0, null, 12, null);
                    rect3 = rectMakeRectSafe4;
                } else {
                    bArrBitmapToByteArray$default = null;
                    rect3 = null;
                }
                bArr4 = bArrBitmapToByteArray$default;
                rect2 = rectMakeRectSafe;
                bArr3 = bArr2;
                rect4 = rect3;
                return new b(null, bArr, rect, bArr3, rect2, bArr4, rect4);
            }
            String str6 = this.mWmDec;
            if (str6 == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l(TAG, str6.concat(" movePendant2 has no content "));
            rect2 = rectMakeRectSafe;
            bArr3 = bArr2;
        } else {
            String str7 = this.mWmDec;
            if (str7 == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l(TAG, str7.concat(" Need to move a watermark"));
            if (rect5.width() <= 0 || rect5.height() <= 0) {
                String str8 = this.mWmDec;
                if (str8 == null) {
                    l.n("mWmDec");
                    throw null;
                }
                Ag.a.l(TAG, str8.concat(" subimagePendant has no content "));
                bArr3 = null;
                rect2 = null;
            } else {
                if (c3508aC != null) {
                    Bitmap bitmapJ3 = C3508a.j(c3508aC, null, srcBitmap.getColorSpace(), i10, i14, 17);
                    rectMakeRectSafe2 = makeRectSafe(new Rect(rect5.left, (i14 - rect5.top) - rect5.height(), rect5.width(), rect5.height()), i10, i14);
                    bArrBitmapToByteArray$default3 = bitmapToByteArray$default(this, bitmapJ3, Bitmap.CompressFormat.PNG, 0, null, 12, null);
                } else {
                    bArrBitmapToByteArray$default3 = null;
                    rectMakeRectSafe2 = null;
                }
                bArr3 = bArrBitmapToByteArray$default3;
                rect2 = rectMakeRectSafe2;
            }
        }
        bArr4 = null;
        rect4 = null;
        return new b(null, bArr, rect, bArr3, rect2, bArr4, rect4);
    }

    private final b processWith() {
        String str = this.mWmDec;
        Rect rect = null;
        if (str != null) {
            Ag.a.l(TAG, str.concat(" processWith"));
            return new b(127, rect);
        }
        l.n("mWmDec");
        throw null;
    }

    private final Bitmap safeCropBitmap(Bitmap source, int x2, int y10, int width, int height) {
        if (source == null || source.isRecycled()) {
            String str = this.mWmDec;
            if (str != null) {
                Ag.a.l(TAG, str.concat(" safeCropBitmap Bitmap is recycled"));
                return null;
            }
            l.n("mWmDec");
            throw null;
        }
        if (width <= 0 || height <= 0) {
            String str2 = this.mWmDec;
            if (str2 == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l(TAG, str2 + " safeCropBitmap Invalid Rect:(" + x2 + ", " + y10 + ", " + width + ", " + height + ")");
            return null;
        }
        int width2 = source.getWidth();
        int height2 = source.getHeight();
        int iS = C3247e.s(x2, 0, width2 - 1);
        int iS2 = C3247e.s(y10, 0, height2 - 1);
        int i10 = width2 - iS;
        int i11 = height2 - iS2;
        if (width <= i10) {
            i10 = width;
        }
        if (height <= i11) {
            i11 = height;
        }
        if (i10 <= 0 || i11 <= 0) {
            String str3 = this.mWmDec;
            if (str3 == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l(TAG, str3 + " safeCropBitmap Invalid width and height：" + i10 + "x" + i11);
            return null;
        }
        if (iS != x2 || iS2 != y10 || i10 != width || i11 != height) {
            String str4 = this.mWmDec;
            if (str4 == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l(TAG, str4 + " safeCropBitmap Region has been adjusted: from(" + x2 + ab.b + y10 + ab.b + width + ab.b + height + ") to(" + iS + ab.b + iS2 + ab.b + i10 + ab.b + i11 + ")");
        }
        try {
            return Bitmap.createBitmap(source, iS, iS2, i10, i11);
        } catch (IllegalArgumentException e) {
            String str5 = this.mWmDec;
            if (str5 == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l(TAG, str5 + " safeCropBitmap Failed to copy bitmap: " + e.getMessage());
            return null;
        }
    }

    public final b getWatermarkData(Bitmap srcBitmap, C3508a resultPendant, v watermarkConfig, String wmDec, int jpegOrientation, int jpegQuality, byte[] iccData) {
        l.f(srcBitmap, "srcBitmap");
        l.f(resultPendant, "resultPendant");
        l.f(watermarkConfig, "watermarkConfig");
        l.f(wmDec, "wmDec");
        this.mWmDec = wmDec;
        String str = watermarkConfig.f28812c.f30047m;
        Rect rect = null;
        if (str == null) {
            l.n("position");
            throw null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 3365) {
            if (iHashCode != 110414) {
                if (iHashCode == 3649734 && lowerCase.equals("with")) {
                    return processWith();
                }
            } else if (lowerCase.equals("out")) {
                return processExternal(resultPendant);
            }
        } else if (lowerCase.equals("in")) {
            return processInternal(srcBitmap, resultPendant, jpegOrientation, jpegQuality, iccData);
        }
        String str2 = this.mWmDec;
        if (str2 == null) {
            l.n("mWmDec");
            throw null;
        }
        Ag.a.l(TAG, str2 + " Exception positionTypeStr:" + str);
        return new b(127, rect);
    }

    public final Bitmap rotateBitmap(Bitmap bitmap, int degrees) {
        l.f(bitmap, "bitmap");
        if (degrees == 0 || degrees == 360) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(degrees);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        l.e(bitmapCreateBitmap, "createBitmap(\n          …           true\n        )");
        return bitmapCreateBitmap;
    }
}
