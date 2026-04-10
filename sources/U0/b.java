package U0;

import A.C0644w3;
import A.N;
import V1.A;
import Wb.f;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Environment;
import androidx.work.Data;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.gl.MIGL;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8729a = Environment.getExternalStorageDirectory().toString();
    public static final int b = f.e("camera.debug.lut", 0);

    public static void a(String str, String str2) {
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus != 36053) {
            Log.w(str, A.b(iGlCheckFramebufferStatus, N.i("CameraGLWarning:", str2, " status 0x")), new Throwable());
        }
    }

    public static void b(String str, String str2) {
        MIGL.checkGlError(str + str2);
    }

    public static Bitmap c(Context context, String str) {
        Bitmap bitmapDecodeStream = null;
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(context.getResources().getIdentifier(str, "raw", context.getPackageName()));
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenRawResource);
            inputStreamOpenRawResource.close();
            return bitmapDecodeStream;
        } catch (IOException e) {
            Log.w("OpenGlUtils", e);
            return bitmapDecodeStream;
        }
    }

    public static int d(String str, int i10) {
        int[] iArr = new int[1];
        int iGlCreateShader = MIGL.glCreateShader(i10, "OpenGlUtils");
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e("Load Shader Failed", "Compilation\n" + GLES20.glGetShaderInfoLog(iGlCreateShader), new Object[0]);
        return 0;
    }

    public static int e(Context context, String str) {
        int iGlGenTextures = MIGL.glGenTextures("OpenGlUtils loadTexture@4");
        if (iGlGenTextures != 0) {
            Bitmap bitmapC = null;
            int i10 = b;
            if (i10 == 1) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(f8729a);
                try {
                    InputStream inputStreamNewInputStream = Files.newInputStream(Paths.get(C0644w3.l(sb2, File.separator, "res/raw/", str, FUMediaConstants.IMAGE_FORMAT_PNG), new String[0]), new OpenOption[0]);
                    try {
                        bitmapC = BitmapFactory.decodeStream(inputStreamNewInputStream);
                        if (inputStreamNewInputStream != null) {
                            inputStreamNewInputStream.close();
                        }
                    } finally {
                    }
                } catch (IOException e) {
                    Log.w("OpenGlUtils", e);
                }
                Log.d("OpenGlUtils", "LUT debug mode, find in sdcard/" + str + ", bitmap=" + bitmapC, new Object[0]);
            } else if (i10 == 2) {
                bitmapC = c(context, "lut_debug_blank_lut");
                Log.d("OpenGlUtils", "LUT debug mode,blank lut.", new Object[0]);
            }
            if (bitmapC == null) {
                bitmapC = c(context, str);
            }
            GLES20.glBindTexture(3553, iGlGenTextures);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLUtils.texImage2D(3553, 0, bitmapC, 0);
            bitmapC.recycle();
        }
        if (iGlGenTextures != 0) {
            return iGlGenTextures;
        }
        throw new RuntimeException("Error loading texture.");
    }
}
