package rc;

import A.X;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES20;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.renderengine.log.LogRE;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p9.C3148b;

/* JADX INFO: renamed from: rc.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3240f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f27956a;

    public static Bitmap a(int i10, Rect rect) {
        int currentFboId;
        if (i10 != -1) {
            currentFboId = MIGLUtil.getCurrentFboId();
            MIGL.glBindFramebuffer(i10);
        } else {
            currentFboId = -1;
        }
        ByteBuffer byteBufferE = e(rect.left, rect.top, rect.width(), rect.height());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
        byteBufferE.rewind();
        byteBufferE.position(0);
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferE);
        if (i10 != -1) {
            MIGL.glBindFramebuffer(currentFboId);
        }
        return bitmapCreateBitmap;
    }

    public static void b(int i10, int i11, int i12, String str) {
        int currentFboId;
        if (i10 != -1) {
            currentFboId = MIGLUtil.getCurrentFboId();
            MIGL.glBindFramebuffer(i10);
        } else {
            currentFboId = -1;
        }
        f(str, e(0, 0, i11, i12), i11, i12);
        if (i10 != -1) {
            MIGL.glBindFramebuffer(currentFboId);
        }
    }

    @NonNull
    public static String c(int i10, int i11, String str, String str2) {
        if (d() == null) {
            throw new RuntimeException("dump root dir is null!");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(d());
        sb2.append(File.separator);
        sb2.append(new SimpleDateFormat("HH_mm_ss_SSS_", Locale.getDefault()).format(new Date()));
        sb2.append(str);
        sb2.append("_");
        androidx.concurrent.futures.a.h(sb2, i10, "x", i11, "_");
        sb2.append(str2);
        String string = sb2.toString();
        LogRE.d("MIGLDump", "generate file path: " + string);
        return string;
    }

    public static String d() {
        File externalFilesDir;
        if (f27956a == null && (externalFilesDir = C3148b.f27472a.getExternalFilesDir("dump_files")) != null) {
            String absolutePath = externalFilesDir.getAbsolutePath();
            f27956a = absolutePath;
            LogRE.d("MIGLDump", "setDumpRootDir:  " + absolutePath);
        }
        return f27956a;
    }

    @NonNull
    public static ByteBuffer e(int i10, int i11, int i12, int i13) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i12 * i13 * 4).order(ByteOrder.nativeOrder());
        GLES20.glReadPixels(i10, i11, i12, i13, 6408, 5121, byteBufferOrder);
        return byteBufferOrder;
    }

    public static void f(String str, ByteBuffer byteBuffer, int i10, int i11) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            byteBuffer.rewind();
            byteBuffer.position(0);
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
            bitmapCreateBitmap.recycle();
            try {
                bufferedOutputStream.close();
            } catch (IOException e2) {
                Log.e("MIGLDump", X.h(e2, new StringBuilder("saveRgbToSdcard: ")), new Object[0]);
            }
        } catch (IOException e4) {
            e = e4;
            bufferedOutputStream2 = bufferedOutputStream;
            Log.e("MIGLDump", "saveRgbToSdcard: " + e.getMessage(), new Object[0]);
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e7) {
                    Log.e("MIGLDump", X.h(e7, new StringBuilder("saveRgbToSdcard: ")), new Object[0]);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e10) {
                    Log.e("MIGLDump", X.h(e10, new StringBuilder("saveRgbToSdcard: ")), new Object[0]);
                }
            }
            throw th;
        }
    }
}
