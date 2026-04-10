package com.xiaomi.mediacodec;

import Mf.f;
import V1.A;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import android.util.Log;
import androidx.work.Data;

/* JADX INFO: loaded from: classes6.dex */
public class GlesUtil {
    private static String TAG = "GlesUtil";

    public static void DestoryProgram(int i10) {
        GLES20.glDeleteProgram(i10);
    }

    public static void bindFrameBuffer(int i10, int i11) {
        GLES20.glBindFramebuffer(36160, i10);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i11, 0);
    }

    public static void bindFrameRender(int i10, int i11, int i12, int i13) {
        GLES20.glBindFramebuffer(36160, i10);
        GLES20.glBindRenderbuffer(36161, i11);
        GLES20.glRenderbufferStorage(36161, 33189, i12, i13);
        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, i11);
        GLES20.glBindRenderbuffer(36161, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public static void bindFrameTexture(int i10, int i11) {
        GLES20.glBindFramebuffer(36160, i10);
        GLES20.glBindTexture(3553, i11);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i11, 0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        checkError();
    }

    public static void checkError() {
        if (GLES20.glGetError() != 0) {
            Log.e("checkError", "elg error: " + GLES20.glGetError());
        }
    }

    public static void checkFrameBufferError() {
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus == 36053) {
            return;
        }
        Logg.LogE("checkFrameBuffer error: " + iGlCheckFramebufferStatus);
        throw new RuntimeException(A.b(iGlCheckFramebufferStatus, f.g(iGlCheckFramebufferStatus, "status:", ", hex:")));
    }

    public static int createCameraTexture(boolean z4) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        StringBuilder sb2 = new StringBuilder("android.os.Build.MODEL ");
        String str = Build.MODEL;
        sb2.append(str);
        Logg.LogI(sb2.toString());
        if (z4) {
            GLES20.glTexParameterf(36197, 10241, 9728.0f);
        } else if (str.toLowerCase().equals("redmi note 5a")) {
            Logg.LogI("in " + str + " we use gl_linear");
            GLES20.glTexParameterf(36197, 10241, 9729.0f);
        } else {
            GLES20.glTexParameterf(36197, 10241, 9987.0f);
        }
        GLES20.glTexParameterf(36197, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        GLES20.glBindTexture(36197, 0);
        return iArr[0];
    }

    public static int createFrameBuffer() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        checkError();
        return iArr[0];
    }

    public static int createFrameTexture(int i10, int i11, boolean z4) {
        if (i10 <= 0 || i11 <= 0) {
            Logg.LogE("createOutputTexture: width or height is 0");
            return -1;
        }
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        if (iArr[0] == 0) {
            Logg.LogE("createFrameTexture: glGenTextures is 0");
            return -1;
        }
        StringBuilder sb2 = new StringBuilder("android.os.Build.MODEL ");
        String str = Build.MODEL;
        sb2.append(str);
        Logg.LogI(sb2.toString());
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexImage2D(3553, 0, 6408, i10, i11, 0, 6408, 5121, null);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        if (z4) {
            GLES20.glTexParameteri(3553, 10241, 9728);
        } else if (str.toLowerCase().equals("redmi note 5a")) {
            Logg.LogI("in " + str + " we use gl_linear");
            GLES20.glTexParameteri(3553, 10241, 9729);
        } else {
            GLES20.glTexParameteri(3553, 10241, 9987);
        }
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
        checkError();
        return iArr[0];
    }

    public static int createPixelsBuffer(int i10, int i11) {
        int[] iArr = new int[1];
        GLES20.glGenBuffers(1, iArr, 0);
        checkError();
        return iArr[0];
    }

    public static void createPixelsBuffers(int[] iArr, int i10, int i11) {
        GLES20.glGenBuffers(iArr.length, iArr, 0);
        for (int i12 : iArr) {
            GLES20.glBindBuffer(35051, i12);
            GLES20.glBufferData(35051, i10 * i11 * 4, null, 35049);
        }
        GLES20.glBindBuffer(35051, 0);
    }

    public static int createProgram(String str, String str2) {
        int iLoadShader = loadShader(35633, str);
        int iLoadShader2 = loadShader(35632, str2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            GLES20.glDeleteShader(iLoadShader);
            GLES20.glDeleteShader(iLoadShader2);
            return iGlCreateProgram;
        }
        Logg.LogE("createProgam: link error");
        Logg.LogE("createProgam: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }

    public static int createRenderBuffer() {
        int[] iArr = new int[1];
        GLES20.glGenRenderbuffers(1, iArr, 0);
        checkError();
        return iArr[0];
    }

    public static void deleteFrameBuffer(int i10, int i11) {
        GLES20.glDeleteFramebuffers(1, new int[]{i10}, 0);
        GLES20.glDeleteTextures(1, new int[]{i11}, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int loadBitmapTexture(Bitmap bitmap) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i10 = iArr[0];
        if (i10 == 0) {
            Logg.LogE("loadBitmapTexture: glGenTextures is 0");
            return -1;
        }
        GLES20.glBindTexture(3553, i10);
        String str = Build.MODEL;
        if (str.toLowerCase().equals("redmi note 5a")) {
            Logg.LogI("in " + str + " we use gl_linear");
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
        } else {
            GLES20.glTexParameterf(3553, 10241, 9987.0f);
        }
        GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glGenerateMipmap(3553);
        GLES20.glBindTexture(3553, 0);
        return iArr[0];
    }

    public static int loadShader(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Logg.LogE("loadShader: compiler error");
        Logg.LogE("loadShader: " + GLES20.glGetShaderInfoLog(iGlCreateShader));
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    public static void unBindFrameBuffer() {
        GLES20.glBindFramebuffer(36160, 0);
    }

    public static int loadBitmapTexture(Context context, int i10) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i10);
        if (bitmapDecodeResource == null) {
            Logg.LogE("loadBitmapTexture:bitmap is null");
            return -1;
        }
        int iLoadBitmapTexture = loadBitmapTexture(bitmapDecodeResource);
        bitmapDecodeResource.recycle();
        return iLoadBitmapTexture;
    }
}
