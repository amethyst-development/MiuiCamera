package l4;

import A.W;
import android.app.Application;
import android.content.ContentValues;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.DngCreator;
import android.location.Location;
import android.net.Uri;
import android.util.Size;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import f8.C2346a;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import l4.AbstractC2875b;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends AbstractC2875b {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public long f23585V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f23586W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f23587Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f23588Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f23589a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f23590b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public CameraCharacteristics f23591c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public CaptureResult f23592d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f23593e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f23594f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public j f23595g0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte[] f23596u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ByteBuffer f23597w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f23598x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Size f23599y;

    public static class a extends AbstractC2875b.a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public CameraCharacteristics f23600A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public CaptureResult f23601B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public long f23602C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f23603D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public j f23604E;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public byte[] f23605r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public ByteBuffer f23606s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f23607t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Size f23608u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public long f23609v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f23610w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f23611x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f23612y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f23613z;
    }

    @Override // l4.t
    public final int getSize() {
        return this.f23589a0;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:106:0x00bd */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:118:0x00f3 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:122:0x00b8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x01f5 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x01f7 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x01fa */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0133 A[Catch: all -> 0x0190, TryCatch #7 {all -> 0x0190, blocks: (B:31:0x011e, B:36:0x012b, B:38:0x0133, B:49:0x014d, B:51:0x0168, B:52:0x0177, B:59:0x01a3, B:61:0x01bb, B:55:0x018a, B:58:0x0192, B:26:0x00fd), top: B:118:0x00f3, inners: #3, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0168 A[Catch: all -> 0x0190, TRY_LEAVE, TryCatch #7 {all -> 0x0190, blocks: (B:31:0x011e, B:36:0x012b, B:38:0x0133, B:49:0x014d, B:51:0x0168, B:52:0x0177, B:59:0x01a3, B:61:0x01bb, B:55:0x018a, B:58:0x0192, B:26:0x00fd), top: B:118:0x00f3, inners: #3, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0192 A[Catch: all -> 0x0190, TryCatch #7 {all -> 0x0190, blocks: (B:31:0x011e, B:36:0x012b, B:38:0x0133, B:49:0x014d, B:51:0x0168, B:52:0x0177, B:59:0x01a3, B:61:0x01bb, B:55:0x018a, B:58:0x0192, B:26:0x00fd), top: B:118:0x00f3, inners: #3, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01bb A[Catch: all -> 0x0190, TRY_LEAVE, TryCatch #7 {all -> 0x0190, blocks: (B:31:0x011e, B:36:0x012b, B:38:0x0133, B:49:0x014d, B:51:0x0168, B:52:0x0177, B:59:0x01a3, B:61:0x01bb, B:55:0x018a, B:58:0x0192, B:26:0x00fd), top: B:118:0x00f3, inners: #3, #12 }] */
    /* JADX WARN: Type inference failed for: r12v0, types: [int] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15, types: [l4.s] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [l4.b, l4.s] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i10;
        String str;
        String str2;
        int i11;
        CaptureResult captureResult;
        String str3;
        boolean z4;
        int i12;
        ?? r24;
        Size size;
        byte[] bArr;
        Application application;
        Uri uriM;
        ?? r15;
        ?? r13;
        ?? r152;
        DngCreator dngCreator;
        Throwable th2;
        Throwable th3;
        BufferedOutputStream bufferedOutputStream;
        OutputStream fileOutputStream;
        ByteBuffer byteBuffer;
        Throwable th4;
        int i13;
        boolean z7;
        Application application2 = this.f23492a;
        CameraCharacteristics cameraCharacteristics = this.f23591c0;
        byte[] bArr2 = this.f23596u;
        Size size2 = this.f23599y;
        boolean z10 = this.f23598x;
        String str4 = C.f23450a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C.f23453g);
        sb2.append("/");
        String str5 = this.f23586W;
        String strH = W.h(sb2, str5, ".dng");
        CaptureResult.Key key = CaptureResult.JPEG_GPS_LOCATION;
        CaptureResult captureResult2 = this.f23592d0;
        Location location = (Location) captureResult2.get(key);
        boolean z11 = C.B(strH) && !C.t(str5);
        String name = new File(strH).getName();
        int i14 = this.f23587Y;
        int i15 = this.f23588Z;
        ?? r12 = this.f23590b0;
        int i16 = this.f23594f0;
        if (z11) {
            ?? r242 = r12;
            i10 = i16;
            i12 = i15;
            i11 = i14;
            captureResult = captureResult2;
            str2 = "addRawImage : useRGB16ForUltraRaw = ";
            str = strH;
            str3 = "Storage";
            z4 = z10;
            size = size2;
            int i17 = i11;
            bArr = bArr2;
            application = application2;
            Location location2 = location;
            uriM = C.m(application2, str5, name, this.f23585V, "image/x-adobe-dng", r242 == true ? 1 : 0, str, new File(strH).length(), i17, i12, location2, false, false, 0L);
            r13 = i17;
            r15 = location2;
            r24 = r242;
        } else {
            i10 = i16;
            str = strH;
            str2 = "addRawImage : useRGB16ForUltraRaw = ";
            i11 = i14;
            captureResult = captureResult2;
            str3 = "Storage";
            z4 = z10;
            i12 = i15;
            r24 = r12;
            size = size2;
            bArr = bArr2;
            application = application2;
            uriM = null;
            r13 = size2;
            r15 = application2;
        }
        try {
            try {
                dngCreator = new DngCreator(cameraCharacteristics, captureResult);
            } catch (Throwable th5) {
                th = th5;
                r15 = this;
                r12 = str;
                r13 = str3;
                Log.w((String) r13, "addRawImage failed, path " + r12, th);
                r152 = r15;
                C.g(r152.f23492a);
                LogK.i("RawImageSaveRequest", "image save onFinish");
                L3.l lVarG = L3.l.g();
                StringBuilder sb3 = new StringBuilder("algo_capture_total_");
                long j10 = r152.f23593e0;
                sb3.append(j10);
                lVarG.d(sb3.toString(), "algo_image_save_" + r152.f23585V, V1.A.c(j10, "shot_2_view_"));
                r152.f23596u = null;
                ((j) r152.b).q(r152.f23589a0);
            }
        } catch (Throwable th6) {
            th = th6;
            Log.w((String) r13, "addRawImage failed, path " + r12, th);
            r152 = r15;
            C.g(r152.f23492a);
            LogK.i("RawImageSaveRequest", "image save onFinish");
            L3.l lVarG2 = L3.l.g();
            StringBuilder sb32 = new StringBuilder("algo_capture_total_");
            long j102 = r152.f23593e0;
            sb32.append(j102);
            lVarG2.d(sb32.toString(), "algo_image_save_" + r152.f23585V, V1.A.c(j102, "shot_2_view_"));
            r152.f23596u = null;
            ((j) r152.b).q(r152.f23589a0);
        }
        try {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(bArr));
                try {
                    try {
                        if (uriM != null) {
                            fileOutputStream = application.getContentResolver().openOutputStream(uriM.normalizeScheme());
                            r12 = str;
                        } else {
                            String str6 = str;
                            try {
                                fileOutputStream = new FileOutputStream(str6);
                                r12 = str6;
                            } catch (Throwable th7) {
                                th = th7;
                                r15 = this;
                                r12 = str6;
                                r13 = str3;
                                th3 = th;
                                try {
                                    bufferedInputStream.close();
                                    throw th3;
                                } catch (Throwable th8) {
                                    th3.addSuppressed(th8);
                                    throw th3;
                                }
                            }
                        }
                        try {
                            bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                            r15 = this;
                            byteBuffer = r15.f23597w;
                        } catch (Throwable th9) {
                            th = th9;
                            r15 = this;
                            r12 = r12;
                            r13 = str3;
                            th3 = th;
                            bufferedInputStream.close();
                            throw th3;
                        }
                        try {
                            try {
                                if (byteBuffer != null) {
                                    try {
                                        int width = size.getWidth();
                                        int height = size.getHeight();
                                        try {
                                            Class cls = Integer.TYPE;
                                            DngCreator.class.getDeclaredMethod("writeJpeg", cls, cls, ByteBuffer.class).invoke(dngCreator, Integer.valueOf(width), Integer.valueOf(height), byteBuffer);
                                            r13 = str3;
                                        } catch (Exception e) {
                                            String str7 = str3;
                                            Log.e(str7, "Failed to call method: writeJpeg , ", e);
                                            r13 = str7;
                                        }
                                        Charset charset = C2346a.f22044a;
                                        i13 = (r24 == true ? 1 : 0) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                                        if (i13 < 0) {
                                            i13 += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                                        }
                                        dngCreator.setOrientation(i13 >= 90 ? i13 < 180 ? 6 : i13 < 270 ? 3 : 8 : 1);
                                        StringBuilder sb4 = new StringBuilder(str2);
                                        z7 = z4;
                                        sb4.append(z7);
                                        Log.d((String) r13, sb4.toString(), new Object[0]);
                                        if (z7) {
                                            dngCreator.writeInputStream(bufferedOutputStream, new Size(i11, i12), bufferedInputStream, 0L);
                                        } else {
                                            int length = bArr.length;
                                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length);
                                            byteBufferAllocateDirect.put(bArr, 0, length);
                                            Log.d((String) r13, "writeLossLessJpeg", new Object[0]);
                                            try {
                                                DngCreator.class.getDeclaredMethod("writeLossLessJpeg", OutputStream.class, ByteBuffer.class).invoke(dngCreator, bufferedOutputStream, byteBufferAllocateDirect);
                                            } catch (Exception e2) {
                                                Log.e((String) r13, "Failed to call method: writeLossLessJpeg , ", e2);
                                            }
                                        }
                                        Log.d((String) r13, "addRawImage path %s, uri = %s, size = %s", r12, uriM, Long.valueOf(new File((String) r12).length()));
                                        if (z11) {
                                            ContentValues contentValues = new ContentValues();
                                            contentValues.put("is_pending", (Integer) 0);
                                            application.getContentResolver().update(uriM, contentValues, null, null);
                                            application.getContentResolver().notifyChange(uriM, null);
                                        }
                                        bufferedOutputStream.close();
                                        bufferedInputStream.close();
                                        dngCreator.close();
                                        C.y(i10, -1L, -1L, 0L, application, location, r12, false, false);
                                        r152 = r15;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        r13 = str3;
                                        th4 = th;
                                        try {
                                            bufferedOutputStream.close();
                                            throw th4;
                                        } catch (Throwable th11) {
                                            th4.addSuppressed(th11);
                                            throw th4;
                                        }
                                    }
                                } else {
                                    r13 = str3;
                                    Charset charset2 = C2346a.f22044a;
                                    i13 = (r24 == true ? 1 : 0) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                                    if (i13 < 0) {
                                    }
                                    dngCreator.setOrientation(i13 >= 90 ? i13 < 180 ? 6 : i13 < 270 ? 3 : 8 : 1);
                                    StringBuilder sb42 = new StringBuilder(str2);
                                    z7 = z4;
                                    sb42.append(z7);
                                    Log.d((String) r13, sb42.toString(), new Object[0]);
                                    if (z7) {
                                    }
                                    Log.d((String) r13, "addRawImage path %s, uri = %s, size = %s", r12, uriM, Long.valueOf(new File((String) r12).length()));
                                    if (z11) {
                                    }
                                    bufferedOutputStream.close();
                                    bufferedInputStream.close();
                                    dngCreator.close();
                                    C.y(i10, -1L, -1L, 0L, application, location, r12, false, false);
                                    r152 = r15;
                                }
                                C.g(r152.f23492a);
                                LogK.i("RawImageSaveRequest", "image save onFinish");
                                L3.l lVarG22 = L3.l.g();
                                StringBuilder sb322 = new StringBuilder("algo_capture_total_");
                                long j1022 = r152.f23593e0;
                                sb322.append(j1022);
                                lVarG22.d(sb322.toString(), "algo_image_save_" + r152.f23585V, V1.A.c(j1022, "shot_2_view_"));
                                r152.f23596u = null;
                                ((j) r152.b).q(r152.f23589a0);
                            } catch (Throwable th12) {
                                th = th12;
                                r13 = r13;
                                th4 = th;
                                bufferedOutputStream.close();
                                throw th4;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            th3 = th;
                            bufferedInputStream.close();
                            throw th3;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        r15 = this;
                        r12 = str;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    r15 = this;
                    r12 = str;
                }
            } catch (Throwable th16) {
                th = th16;
                r15 = this;
                r12 = str;
                r13 = str3;
                th2 = th;
                try {
                    dngCreator.close();
                    throw th2;
                } catch (Throwable th17) {
                    th2.addSuppressed(th17);
                    throw th2;
                }
            }
        } catch (Throwable th18) {
            th = th18;
            th2 = th;
            dngCreator.close();
            throw th2;
        }
    }
}
