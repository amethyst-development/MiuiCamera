package l4;

import A.C0594m2;
import A.N2;
import A.P;
import A.W3;
import Ha.g;
import android.app.Application;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.Image;
import android.media.ImageWriter;
import android.net.Uri;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Size;
import com.android.camera.b;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.imagecodec.ImagePool;
import f8.C2346a;
import f8.C2347b;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import l0.C2862b;
import l4.AbstractC2875b;
import l4.C2877d;
import m0.C2940b;
import o0.C3074b;
import q0.C3170a;
import q4.C3177a;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends AbstractC2875b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TotalCaptureResult f23557u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ImageWriter f23558w;

    @JacocoForceIgnore
    public static class a extends AbstractC2875b.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public TotalCaptureResult f23559r;

        @Override // l4.AbstractC2875b.a
        public final String toString() {
            return "Builder{mUri=" + this.f23509a + ", mCaptureResult=" + this.f23559r + ", mImageWriter=null, mData=" + Arrays.toString(this.f23510c) + ", mNeedThumbnail=" + this.d + ", mYuvImage=" + this.e + ", mSize=" + this.f23511f + ", mWidth=" + this.f23512g + ", mHeight=" + this.f23513h + ", mOrientation=" + this.f23514i + ", mIsHeic=" + this.f23515j + ", mLocation=" + this.f23517l + ", mInfo=" + this.f23518m + ", mDate=" + this.f23519n + ", mAlgorithmName='" + this.f23520o + "', mParallelTaskData=" + this.b + '}';
        }
    }

    public static byte[] d(Image image, Size size) {
        Image.Plane[] planes = image.getPlanes();
        if (planes == null || planes.length < 3) {
            Log.e("HeifSaveRequest", "imageToBuffer: require 3 planes yuv image", new Object[0]);
            return null;
        }
        int width = image.getWidth();
        int height = image.getHeight();
        if (size.getWidth() != size.getHeight()) {
            int i10 = width * height;
            int i11 = (3 * i10) / 2;
            int i12 = i11 - i10;
            byte[] bArr = new byte[i11];
            i.a(planes[0], width, height).get(bArr, 0, i10);
            ByteBuffer byteBufferA = i.a(planes[2], width / 2, height / 2);
            byteBufferA.get(bArr, i10, Math.min(byteBufferA.limit(), i12));
            return bArr;
        }
        int[] iArr = {((width - size.getWidth()) / 2) & (-4), ((height - size.getHeight()) / 2) & (-4), size.getWidth(), size.getHeight()};
        String str = r9.e.f27879a;
        Log.d("ImageUtil", V1.A.g(new StringBuilder("getSubYuvImage: range = "), iArr), new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArr2 = new byte[((iArr[2] * iArr[3]) * 3) / 2];
        Image.Plane[] planes2 = image.getPlanes();
        int rowStride = planes2[0].getRowStride();
        int rowStride2 = planes2[2].getRowStride();
        int i13 = (iArr[1] * rowStride) + iArr[0];
        ByteBuffer buffer = planes2[0].getBuffer();
        int i14 = 0;
        for (int i15 = 0; i15 < iArr[3]; i15++) {
            buffer.position(i13);
            buffer.get(bArr2, i14, iArr[2]);
            i13 += rowStride;
            i14 += iArr[2];
        }
        int i16 = ((iArr[1] / 2) * rowStride2) + iArr[0];
        Log.d("ImageUtil", "getSubYuvImage: srcCursor = %d, dstCursor = %d", Integer.valueOf(i16), Integer.valueOf(i14));
        ByteBuffer buffer2 = planes2[2].getBuffer();
        int i17 = iArr[3] / 2;
        for (int i18 = 0; i18 < i17; i18++) {
            buffer2.position(i16);
            if (i18 == i17 - 1) {
                int iMin = Math.min(iArr[2], buffer2.remaining());
                StringBuilder sbG = Mf.f.g(iMin, "getSubYuvImage: length = ", "|");
                sbG.append(buffer2.remaining());
                Log.d("ImageUtil", sbG.toString(), new Object[0]);
                buffer2.get(bArr2, i14, iMin);
            } else {
                buffer2.get(bArr2, i14, iArr[2]);
            }
            i16 += rowStride2;
            i14 += iArr[2];
        }
        Log.d("ImageUtil", "getSubYuvImage: cost %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return bArr2;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:107:0x0225 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:116:0x009c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:96:0x0390 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0208  */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v10 */
    /* JADX WARN: Type inference failed for: r31v11 */
    /* JADX WARN: Type inference failed for: r31v12 */
    /* JADX WARN: Type inference failed for: r31v13 */
    /* JADX WARN: Type inference failed for: r31v14 */
    /* JADX WARN: Type inference failed for: r31v15 */
    /* JADX WARN: Type inference failed for: r31v16 */
    /* JADX WARN: Type inference failed for: r31v17 */
    /* JADX WARN: Type inference failed for: r31v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r31v6 */
    /* JADX WARN: Type inference failed for: r31v7 */
    /* JADX WARN: Type inference failed for: r31v8 */
    /* JADX WARN: Type inference failed for: r31v9 */
    /* JADX WARN: Type inference failed for: r35v0, types: [int] */
    /* JADX WARN: Type inference failed for: r35v1 */
    /* JADX WARN: Type inference failed for: r35v10 */
    /* JADX WARN: Type inference failed for: r35v2 */
    /* JADX WARN: Type inference failed for: r35v3 */
    /* JADX WARN: Type inference failed for: r35v4 */
    /* JADX WARN: Type inference failed for: r35v5 */
    /* JADX WARN: Type inference failed for: r35v6 */
    /* JADX WARN: Type inference failed for: r35v7 */
    /* JADX WARN: Type inference failed for: r35v8 */
    /* JADX WARN: Type inference failed for: r35v9 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [l4.f] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [l4.b, l4.f] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v10, types: [android.net.Uri, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Uri e(Image image, byte[] bArr, boolean z4, String str, long j10, int i10, String str2, int i11, int i12, Location location, int i13) throws FileNotFoundException {
        String str3;
        Uri uri;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ?? r32;
        String str4;
        FileDescriptor fileDescriptor;
        ?? r19;
        ?? r31;
        String str5;
        ?? r35;
        String str6;
        Uri uri2;
        boolean z7;
        String str7;
        String str8;
        g.a aVar;
        Size size;
        String str9;
        String str10;
        Ha.g gVarA;
        String str11;
        ?? r72;
        ?? r15;
        ?? r192;
        ?? r312;
        ?? r33;
        ?? r313;
        ?? r193;
        ?? r152;
        ?? r34;
        ImageWriter imageWriter;
        Uri uri3;
        ?? r314;
        ?? r194;
        ?? r36;
        g.a aVar2;
        ?? r195;
        int i14;
        String str12;
        String str13;
        int i15;
        Ha.g gVarA2;
        int i16;
        Log.d("HeifSaveRequest", N2.g("writeHeifFile: E.  ", str), new Object[0]);
        if (z4 != 0) {
            Application application = this.f23492a;
            String strG = androidx.concurrent.futures.a.g(str, ".HEIC");
            long length = new File(str2).length();
            r9.d.b();
            str3 = "HeifSaveRequest";
            Uri uriM = C.m(application, str, strG, j10, "image/heic", i10, str2, length, i11, i12, location, true, false, 0L);
            try {
                parcelFileDescriptorOpenFileDescriptor = Global.getApplication().getContentResolver().openFileDescriptor(uriM, "rw");
                r32 = uriM;
            } catch (FileNotFoundException unused) {
                Log.e(str3, "insert heif image uri failed on R", new Object[0]);
                uri = uriM;
                parcelFileDescriptorOpenFileDescriptor = null;
                r32 = uri;
            }
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                str4 = str2;
                fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
            } else {
                str4 = null;
                fileDescriptor = null;
            }
            if (i11 == i12) {
                Handler handler = this.f23501m;
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        if (TextUtils.isEmpty(str4)) {
                            try {
                                r195 = r32;
                                z4 = parcelFileDescriptorOpenFileDescriptor;
                                r32 = this;
                                i14 = 2;
                                str12 = "HeifWriter.close cost ";
                                int i17 = i11;
                                aVar2 = new g.a(null, fileDescriptor, i17 == true ? 1 : 0, i12, 1);
                                str13 = "HeifWriter.stop cost ";
                                i15 = i17;
                            } catch (Exception e) {
                                e = e;
                                r194 = r32;
                                r314 = parcelFileDescriptorOpenFileDescriptor;
                                r36 = this;
                                r15 = str3;
                                r33 = r36;
                                r192 = r194;
                                r312 = r314;
                            }
                        } else {
                            r195 = r32;
                            z4 = parcelFileDescriptorOpenFileDescriptor;
                            r32 = this;
                            str12 = "HeifWriter.close cost ";
                            i14 = 2;
                            i15 = 1;
                            str13 = "HeifWriter.stop cost ";
                            aVar2 = new g.a(str4, null, i11, i12, 1);
                        }
                        int i18 = r32.d.f7788r.f7862w;
                        aVar2.f3387j = handler;
                        aVar2.b(i13);
                        aVar2.c(i18);
                        gVarA2 = aVar2.a();
                        gVarA2.b(false);
                        i16 = gVarA2.f3395a;
                        try {
                        } catch (Exception e2) {
                            e = e2;
                            r33 = r32;
                            r15 = i15;
                            r192 = r195;
                            r312 = z4;
                            Log.e((String) r15, "saveHeif exception: " + e.getMessage(), e);
                            z7 = false;
                            r34 = r33;
                            r152 = r15;
                            r193 = r192;
                            r313 = r312;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        r36 = r32;
                        r194 = r195;
                        r314 = z4;
                    }
                } catch (Exception e7) {
                    e = e7;
                    r15 = str3;
                    r192 = r32;
                    r312 = parcelFileDescriptorOpenFileDescriptor;
                    r33 = this;
                }
                if (i16 != 1) {
                    throw new IllegalStateException("Not valid in input mode " + i16);
                }
                Ha.f fVar = gVarA2.f3399h;
                if (fVar.f3355j != 1) {
                    throw new IllegalStateException("getInputSurface is only allowed in surface input mode");
                }
                r32.f23558w = ImageWriter.newInstance(fVar.f3343b0, i14, image.getFormat());
                gVarA2.b(false);
                gVarA2.f3403l = true;
                gVarA2.f3399h.f3348f.start();
                LogC.v(str3, "HeifWriter.start cost " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                r32.f23558w.queueInputImage(image);
                String str14 = str3;
                if (bArr == null || bArr.length <= 0) {
                    Log.w(str14, "saveHeif: no exif data", new Object[0]);
                } else {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    gVarA2.a(bArr.length, bArr);
                    LogC.v(str14, "HeifWriter.addExifData cost " + (System.currentTimeMillis() - jCurrentTimeMillis2), new Object[0]);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                gVarA2.e();
                LogC.v(str14, str13 + (System.currentTimeMillis() - jCurrentTimeMillis3), new Object[0]);
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                gVarA2.close();
                LogC.v(str14, str12 + (System.currentTimeMillis() - jCurrentTimeMillis4), new Object[0]);
                z7 = true;
                r34 = r32;
                r152 = str14;
                r193 = r195;
                r313 = z4;
                imageWriter = r34.f23558w;
                if (imageWriter == null) {
                    imageWriter.close();
                    uri3 = null;
                    r34.f23558w = null;
                } else {
                    uri3 = null;
                }
                Log.d((String) r152, "saveHeif: cost %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                uri2 = uri3;
                r72 = r152;
                r19 = r193;
                r31 = r313;
                r15 = str3;
                r33 = r36;
                r192 = r194;
                r312 = r314;
                Log.e((String) r15, "saveHeif exception: " + e.getMessage(), e);
                z7 = false;
                r34 = r33;
                r152 = r15;
                r193 = r192;
                r313 = r312;
                imageWriter = r34.f23558w;
                if (imageWriter == null) {
                }
                Log.d((String) r152, "saveHeif: cost %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                uri2 = uri3;
                r72 = r152;
                r19 = r193;
                r31 = r313;
            } else {
                r19 = r32;
                r31 = parcelFileDescriptorOpenFileDescriptor;
                String str15 = str3;
                Size size2 = this.d.f7788r.f7812I;
                Handler handler2 = this.f23501m;
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                try {
                    try {
                        if (TextUtils.isEmpty(str4)) {
                            try {
                                str5 = "saveHeif: cost %dms";
                                size = size2;
                                uri2 = null;
                                i10 = "saveHeif exception: ";
                                str9 = "HeifWriter.close cost ";
                                str8 = str15;
                                aVar = new g.a(null, fileDescriptor, i11, i12, 0);
                                str10 = "HeifWriter.stop cost ";
                            } catch (Exception e10) {
                                e = e10;
                                str5 = "saveHeif: cost %dms";
                                i10 = "saveHeif exception: ";
                                str8 = str15;
                                uri2 = null;
                                str6 = str8;
                                r35 = i10;
                                Log.e(str6, ((String) r35) + e.getMessage(), e);
                                z7 = false;
                                str7 = str6;
                                Log.d(str7, str5, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis5));
                                r72 = str7;
                                Ih.e.a(r31);
                                ?? sb2 = new StringBuilder("writeHeifFile: X.  ");
                                sb2.append(str);
                                sb2.append("|");
                                ?? r92 = r19;
                                sb2.append(r92);
                                Log.d((String) r72, sb2.toString(), new Object[0]);
                                if (z7) {
                                }
                            }
                        } else {
                            str5 = "saveHeif: cost %dms";
                            i10 = "saveHeif exception: ";
                            size = size2;
                            str9 = "HeifWriter.close cost ";
                            str8 = str15;
                            uri2 = null;
                            str10 = "HeifWriter.stop cost ";
                            aVar = new g.a(str4, null, i11, i12, 0);
                        }
                        int i19 = this.d.f7788r.f7862w;
                        aVar.f3387j = handler2;
                        aVar.b(i13);
                        aVar.c(i19);
                        gVarA = aVar.a();
                        gVarA.b(false);
                        gVarA.f3403l = true;
                        gVarA.f3399h.f3348f.start();
                        str11 = str8;
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Exception e12) {
                    e = e12;
                    str5 = "saveHeif: cost %dms";
                    r35 = "saveHeif exception: ";
                    str6 = str15;
                    uri2 = null;
                }
                try {
                    LogC.v(str11, "HeifWriter.start cost " + (System.currentTimeMillis() - jCurrentTimeMillis5), new Object[0]);
                    long jCurrentTimeMillis6 = System.currentTimeMillis();
                    byte[] bArrD = d(image, size);
                    Log.d(str11, "prepare buffer cost %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis6));
                    long jCurrentTimeMillis7 = System.currentTimeMillis();
                    gVarA.b(true);
                    int i20 = gVarA.f3395a;
                    if (i20 != 0) {
                        throw new IllegalStateException("Not valid in input mode " + i20);
                    }
                    synchronized (gVarA) {
                        Ha.f fVar2 = gVarA.f3399h;
                        if (fVar2 != null) {
                            if (fVar2.f3355j != 0) {
                                throw new IllegalStateException("addYuvBuffer is only allowed in buffer input mode");
                            }
                            if (bArrD == null || bArrD.length != ((fVar2.f3356k * fVar2.f3357l) * 3) / 2) {
                                throw new IllegalArgumentException("invalid data");
                            }
                            fVar2.a(bArrD);
                        }
                    }
                    Log.d(str11, "HeifWriter.addYuvBuffer cost %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis7));
                    if (bArr == null || bArr.length <= 0) {
                        Log.w(str11, "saveHeif: no exif data", new Object[0]);
                    } else {
                        long jCurrentTimeMillis8 = System.currentTimeMillis();
                        gVarA.a(bArr.length, bArr);
                        LogC.v(str11, "HeifWriter.addExifData cost " + (System.currentTimeMillis() - jCurrentTimeMillis8), new Object[0]);
                    }
                    long jCurrentTimeMillis9 = System.currentTimeMillis();
                    gVarA.e();
                    LogC.v(str11, str10 + (System.currentTimeMillis() - jCurrentTimeMillis9), new Object[0]);
                    long jCurrentTimeMillis10 = System.currentTimeMillis();
                    gVarA.close();
                    LogC.v(str11, str9 + (System.currentTimeMillis() - jCurrentTimeMillis10), new Object[0]);
                    z7 = true;
                    str7 = str11;
                } catch (Exception e13) {
                    e = e13;
                    str6 = str11;
                    r35 = i10;
                    Log.e(str6, ((String) r35) + e.getMessage(), e);
                    z7 = false;
                    str7 = str6;
                }
                Log.d(str7, str5, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis5));
                r72 = str7;
            }
            Ih.e.a(r31);
            ?? sb22 = new StringBuilder("writeHeifFile: X.  ");
            sb22.append(str);
            sb22.append("|");
            ?? r922 = r19;
            sb22.append(r922);
            Log.d((String) r72, sb22.toString(), new Object[0]);
            return z7 ? r922 : uri2;
        }
        str3 = "HeifSaveRequest";
        uri = null;
        parcelFileDescriptorOpenFileDescriptor = null;
        r32 = uri;
        if (parcelFileDescriptorOpenFileDescriptor == null) {
        }
        if (i11 == i12) {
        }
        Ih.e.a(r31);
        ?? sb222 = new StringBuilder("writeHeifFile: X.  ");
        sb222.append(str);
        sb222.append("|");
        ?? r9222 = r19;
        sb222.append(r9222);
        Log.d((String) r72, sb222.toString(), new Object[0]);
        if (z7) {
        }
    }

    @Override // l4.t
    public final int getSize() {
        return this.f23496h;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0251 A[Catch: all -> 0x024e, TryCatch #4 {all -> 0x024e, blocks: (B:43:0x0224, B:45:0x022a, B:49:0x0273, B:48:0x0251), top: B:96:0x0224 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0224 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        f fVar;
        String str;
        b.a aVar;
        String strF;
        Cursor cursor;
        String str2;
        Uri uri;
        Cursor cursor2;
        Cursor cursorQuery;
        Uri uriInsert;
        f fVar2;
        String str3;
        String str4 = this.d.f7786q;
        String strG = Xb.t.g(new File(str4));
        P9.o oVar = this.d;
        long j10 = oVar.f7740I;
        P9.p pVar = oVar.f7788r;
        int i10 = pVar.f7819Q;
        int i11 = pVar.f7862w;
        Location location = pVar.f7805B;
        int i12 = pVar.f7853n0;
        Log.d("HeifSaveRequest", "save: E. path=%s quality=%d jpegRotation=%d", str4, Integer.valueOf(i10), Integer.valueOf(i11));
        long jCurrentTimeMillis = System.currentTimeMillis();
        TotalCaptureResult totalCaptureResult = this.f23557u;
        int i13 = this.f23497i;
        int i14 = this.f23498j;
        Charset charset = C2346a.f22044a;
        C2347b c2347b = new C2347b();
        if (totalCaptureResult != null) {
            C2877d.a aVarG = C2877d.g(c2347b);
            aVarG.b(i11, i13, i14);
            aVarG.f23530c = j10;
            aVarG.f23535j = location;
            aVarG.d = 0L;
            aVarG.a(totalCaptureResult);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            aVarG.f23540o = bool;
            aVarG.f23541p = bool2;
            aVarG.c();
        }
        byte[] bArrE = C2346a.e(c2347b);
        LogC.v("HeifSaveRequest", C0594m2.d(jCurrentTimeMillis, new StringBuilder("prepare exif cost ")), new Object[0]);
        C2862b.b().getClass();
        C2940b c2940bG = C3074b.G(str4);
        Log.d("HeifSaveRequest", "saveHeifInfo: E. update ".concat(strG), new Object[0]);
        if (c2940bG == null || !c2940bG.b()) {
            fVar = this;
            Uri uriE = e(this.f23495g, bArrE, C.B(str4), strG, j10, i11, str4, this.f23497i, this.f23498j, location, i10);
            if (uriE != null) {
                if (fVar.d.f7734C) {
                    W3 w3E = W3.e(fVar.f23492a, uriE);
                    if (w3E != null) {
                        ((j) fVar.b).u(w3E, true);
                    } else {
                        ((j) fVar.b).t();
                    }
                }
                ((j) fVar.b).o(2, uriE, strG, true, false);
                if (c2940bG != null) {
                    str = "HeifSaveRequest";
                    Log.d(str, "algo mark: " + uriE.toString(), new Object[0]);
                    c2940bG.f24000c = Long.valueOf(ContentUris.parseId(uriE));
                    C3170a.c(fVar.f23492a, c2940bG);
                } else {
                    str = "HeifSaveRequest";
                }
                Log.d(str, "saveHeifInfo: X. added " + strG + "|" + uriE, new Object[0]);
            } else {
                str = "HeifSaveRequest";
            }
        } else {
            if (C.n(strG) || C.o(strG)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C.f23455i);
                strF = P.f(sb2, File.separator, strG, ".tmp.HEIC");
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(C.f23452f);
                strF = P.f(sb3, File.separator, strG, ".tmp.HEIC");
            }
            String strConcat = strG.concat(".tmp");
            Uri uriWithAppendedId = ContentUris.withAppendedId(C.i(this.f23492a, str4, false), c2940bG.f24000c.longValue());
            Uri uriE2 = e(this.f23495g, bArrE, C.B(str4), strConcat, j10, i11, strF, this.f23497i, this.f23498j, location, i10);
            File file = new File(strF);
            if (uriE2 != null) {
                try {
                    C3177a.c(strF, str4);
                } catch (IOException e) {
                    Log.e("HeifSaveRequest", "renameFile failed", e);
                }
                Application application = this.f23492a;
                int i15 = this.f23497i;
                int i16 = this.f23498j;
                long length = new File(str4).length();
                ContentValues contentValues = new ContentValues();
                try {
                    Cursor cursorQuery2 = application.getContentResolver().query(uriWithAppendedId, new String[]{"datetaken"}, null, null);
                    if (cursorQuery2 == null) {
                        uri = uriE2;
                        str2 = "HeifSaveRequest";
                        if (cursorQuery2 != null) {
                            cursorQuery2.close();
                        }
                        ContentValues contentValues2 = new ContentValues();
                        if (C.B(str4)) {
                            contentValues2.put("is_pending", (Integer) 0);
                        } else {
                            contentValues2.put("_data", str4);
                        }
                        contentValues2.put("title", strG);
                        contentValues2.put("_display_name", strG.concat(".HEIC"));
                        contentValues2.put("mime_type", "image/heic");
                        contentValues2.put("orientation", Integer.valueOf(i11));
                        contentValues2.put("_size", Long.valueOf(length));
                        contentValues2.put("width", Integer.valueOf(i15));
                        contentValues2.put("height", Integer.valueOf(i16));
                        contentValues2.put("relative_path", "DCIM/Camera/");
                        if (location != null) {
                            contentValues2.put("latitude", Double.valueOf(location.getLatitude()));
                            contentValues2.put("longitude", Double.valueOf(location.getLongitude()));
                        }
                        try {
                            cursorQuery = application.getContentResolver().query(uriWithAppendedId, new String[]{"datetaken"}, null, null);
                            if (cursorQuery != null) {
                                try {
                                    if (cursorQuery.getCount() > 0) {
                                        Log.d("Storage", "updateHeifInfo update uri " + uriWithAppendedId + ", ret->" + application.getContentResolver().update(uriWithAppendedId, contentValues2, null, null), new Object[0]);
                                        uriInsert = uriWithAppendedId;
                                    } else {
                                        contentValues.putAll(contentValues2);
                                        uriInsert = application.getContentResolver().insert(C.i(application, str4, false), contentValues);
                                        Log.d("Storage", "updateHeifInfo create new uri " + uriInsert, new Object[0]);
                                    }
                                    application.getContentResolver().notifyChange(uriInsert, null);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    fVar2 = this;
                                    C.y(i12, length, -1L, 0L, application, location, str4, false, false);
                                    str3 = str2;
                                    Log.d(str3, "saveHeifInfo: X. update " + strG + "|" + uri, new Object[0]);
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursorQuery;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cursor2 = null;
                        }
                    } else {
                        try {
                            if (cursorQuery2.moveToFirst()) {
                                contentValues.put("datetaken", Long.valueOf(cursorQuery2.getLong(cursorQuery2.getColumnIndexOrThrow("datetaken"))));
                                str2 = "HeifSaveRequest";
                                uri = uriE2;
                                Log.d("Storage", "extractDateTaken " + contentValues, new Object[0]);
                                if (cursorQuery2 != null) {
                                }
                                ContentValues contentValues22 = new ContentValues();
                                if (C.B(str4)) {
                                }
                                contentValues22.put("title", strG);
                                contentValues22.put("_display_name", strG.concat(".HEIC"));
                                contentValues22.put("mime_type", "image/heic");
                                contentValues22.put("orientation", Integer.valueOf(i11));
                                contentValues22.put("_size", Long.valueOf(length));
                                contentValues22.put("width", Integer.valueOf(i15));
                                contentValues22.put("height", Integer.valueOf(i16));
                                contentValues22.put("relative_path", "DCIM/Camera/");
                                if (location != null) {
                                }
                                cursorQuery = application.getContentResolver().query(uriWithAppendedId, new String[]{"datetaken"}, null, null);
                                if (cursorQuery != null) {
                                }
                            } else {
                                uri = uriE2;
                                str2 = "HeifSaveRequest";
                                if (cursorQuery2 != null) {
                                }
                                ContentValues contentValues222 = new ContentValues();
                                if (C.B(str4)) {
                                }
                                contentValues222.put("title", strG);
                                contentValues222.put("_display_name", strG.concat(".HEIC"));
                                contentValues222.put("mime_type", "image/heic");
                                contentValues222.put("orientation", Integer.valueOf(i11));
                                contentValues222.put("_size", Long.valueOf(length));
                                contentValues222.put("width", Integer.valueOf(i15));
                                contentValues222.put("height", Integer.valueOf(i16));
                                contentValues222.put("relative_path", "DCIM/Camera/");
                                if (location != null) {
                                }
                                cursorQuery = application.getContentResolver().query(uriWithAppendedId, new String[]{"datetaken"}, null, null);
                                if (cursorQuery != null) {
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            cursor = cursorQuery2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cursor = null;
                }
            } else {
                fVar2 = this;
                str3 = "HeifSaveRequest";
                Log.w(str3, N2.g("failed to save heif: ", str4), new Object[0]);
                file.delete();
            }
            C3170a.c(fVar2.f23492a, c2940bG);
            Log.d(str3, "save: X. path=%s quality=%d jpegRotation=%d", str4, Integer.valueOf(i10), Integer.valueOf(i11));
            str = str3;
            fVar = fVar2;
        }
        Ja.a aVar2 = fVar.f23507s;
        Image image = fVar.f23495g;
        P9.o oVar2 = fVar.d;
        aVar2.getClass();
        image.close();
        P9.r rVar = (P9.r) aVar2.b;
        rVar.f7869C.b(image);
        ImagePool.getInstance().releaseImage(image);
        P9.r.b(rVar, oVar2.f7742K);
        oVar2.k();
        if (P9.r.d(rVar, oVar2) && (aVar = rVar.f7877h) != null) {
            aVar.a(oVar2);
        }
        long j11 = oVar2.e;
        rVar.y(j11);
        LogK.i("PostProcessor", "[HEIF] onSaveFinish: parallelTaskHashMap remove " + j11);
        long j12 = fVar.d.e;
        LogK.i(str, "image save onFinish");
        L3.l.g().d("algo_capture_total_" + fVar.d.f7764f, V1.A.c(j12, "algo_image_save_"), "shot_2_view_" + fVar.d.f7764f);
        fVar.f23495g = null;
        fVar.d = null;
        fVar.f23507s = null;
        fVar.f23557u = null;
        fVar.f23501m = null;
        ((j) fVar.b).q(fVar.f23496h);
    }
}
