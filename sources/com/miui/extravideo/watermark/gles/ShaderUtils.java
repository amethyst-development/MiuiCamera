package com.miui.extravideo.watermark.gles;

import A.C0644w3;
import K2.j;
import android.opengl.GLES20;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;

/* JADX INFO: loaded from: classes4.dex */
public class ShaderUtils {
    private static final String TAG = "ShaderUtils";

    public static int createProgram(String str, String str2) {
        int iLoadShader;
        int iLoadShader2 = loadShader(35633, str);
        if (iLoadShader2 == 0 || (iLoadShader = loadShader(35632, str2)) == 0) {
            return 0;
        }
        int iGlCreateProgram = MIGL.glCreateProgram(TAG);
        if (iGlCreateProgram != 0) {
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
            MIGL.checkGlErrorAndExit("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
            MIGL.checkGlErrorAndExit("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                Log.e(TAG, C0644w3.i("Could not link program: ", iGlCreateProgram), new Object[0]);
                Log.e(TAG, GLES20.glGetProgramInfoLog(iGlCreateProgram), new Object[0]);
                MIGL.glDeleteProgram(iGlCreateProgram, TAG);
                return 0;
            }
        }
        return iGlCreateProgram;
    }

    public static int loadShader(int i10, String str) {
        int iGlCreateShader = MIGL.glCreateShader(i10, TAG);
        if (iGlCreateShader == 0) {
            return iGlCreateShader;
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e(TAG, j.g(i10, "Could not compile shader ", ":"), new Object[0]);
        Log.e(TAG, GLES20.glGetShaderInfoLog(iGlCreateShader), new Object[0]);
        MIGL.glDeleteShader(iGlCreateShader, TAG);
        return 0;
    }
}
