package com.xiaomi.mediacodec;

import A.P;
import A.Q;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.Build;
import androidx.work.Data;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class GlUtil {
    public static float[] location = null;
    public static String locationString = null;
    public static int mHeight = 4320;
    public static int mPictureRotation = 0;
    public static int mWidht = 7680;

    public static void checkGlError(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            throw new RuntimeException(P.c(iGlGetError, str, " :0x"));
        }
    }

    public static void checkLocation(int i10, String str) {
        if (i10 < 0) {
            throw new RuntimeException(Q.e("Unable to locate '", str, "' in program"));
        }
    }

    public static int createProgram(String str, String str2) {
        int iGlCreateProgram = GLES20.glCreateProgram();
        checkGlError("glCreateProgram fail");
        int iLoadShader = loadShader(35633, str);
        int iLoadShader2 = loadShader(35632, str2);
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
        checkGlError("glAttachVertexShader fail");
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
        checkGlError("glAttachFragmentShader fail");
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            GLES20.glDeleteProgram(iGlCreateProgram);
            throw new RuntimeException("Could not link program");
        }
        GLES20.glDeleteShader(iLoadShader);
        GLES20.glDeleteShader(iLoadShader2);
        return iGlCreateProgram;
    }

    public static int genTextureId(int i10) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        checkGlError("glGenTextures");
        int i11 = iArr[0];
        GLES20.glBindTexture(i10, i11);
        checkGlError("glBindTexture");
        StringBuilder sb2 = new StringBuilder("android.os.Build.MODEL ");
        String str = Build.MODEL;
        sb2.append(str);
        Logg.LogI(sb2.toString());
        if (str.toLowerCase().equals("redmi note 5a")) {
            Logg.LogI("in " + str + " we use gl_linear");
            GLES20.glTexParameterf(i10, 10241, 9729.0f);
        } else {
            GLES20.glTexParameterf(i10, 10241, 9987.0f);
        }
        GLES20.glTexParameterf(i10, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameteri(i10, 10242, 33071);
        GLES20.glTexParameteri(i10, 10243, 33071);
        checkGlError("glTexParameter");
        GLES20.glBindTexture(i10, 0);
        return i11;
    }

    public static int loadShader(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        checkGlError("glCreateShader fail, type = " + i10);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        GLES20.glDeleteShader(iGlCreateShader);
        throw new RuntimeException("glCompileShader fail");
    }

    public static File saveFile(Bitmap bitmap, String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(str, str2);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return file2;
    }
}
