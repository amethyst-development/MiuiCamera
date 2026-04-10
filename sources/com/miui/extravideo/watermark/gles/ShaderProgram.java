package com.miui.extravideo.watermark.gles;

import A.N2;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ShaderProgram {
    private static int INVALID_VALUE = -1;
    private static final String TAG = "ShaderProgram";
    private int programHandle = INVALID_VALUE;
    private HashMap<String, Integer> attributes = new HashMap<>();

    private int loadShader(int i10, String str) {
        int iGlCreateShader = MIGL.glCreateShader(i10, TAG);
        GLES20.glShaderSource(iGlCreateShader, str);
        MIGL.checkGlErrorAndExit("glShaderSource");
        GLES20.glCompileShader(iGlCreateShader);
        MIGL.checkGlErrorAndExit("glCompileShader");
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        MIGL.glDeleteShader(iGlCreateShader, TAG);
        throw new IllegalArgumentException(N2.g("Shader compilation failed with: ", strGlGetShaderInfoLog));
    }

    public void create(String str, String str2) {
        int iLoadShader = INVALID_VALUE;
        if (str != null) {
            iLoadShader = loadShader(35633, str);
        }
        if (iLoadShader == 0) {
            this.programHandle = 0;
            return;
        }
        int iLoadShader2 = INVALID_VALUE;
        if (str2 != null) {
            iLoadShader2 = loadShader(35632, str2);
        }
        if (iLoadShader2 == 0) {
            this.programHandle = 0;
            return;
        }
        int iGlCreateProgram = MIGL.glCreateProgram(TAG);
        this.programHandle = iGlCreateProgram;
        GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
        MIGL.checkGlErrorAndExit("glAttachShader");
        GLES20.glAttachShader(this.programHandle, iLoadShader2);
        MIGL.checkGlErrorAndExit("glAttachShader");
        GLES20.glLinkProgram(this.programHandle);
    }

    public int getAttributeLocation(String str) {
        if (this.attributes.containsKey(str)) {
            return this.attributes.get(str).intValue();
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.programHandle, str);
        MIGL.checkGlErrorAndExit("glGetAttribLocation " + str);
        if (iGlGetAttribLocation == -1) {
            iGlGetAttribLocation = GLES20.glGetUniformLocation(this.programHandle, str);
            MIGL.checkGlErrorAndExit("glGetUniformLocation " + str);
        }
        if (iGlGetAttribLocation == -1) {
            throw new IllegalStateException(N2.g("Can't find a location for attribute ", str));
        }
        this.attributes.put(str, Integer.valueOf(iGlGetAttribLocation));
        return iGlGetAttribLocation;
    }

    public int getProgramHandle() {
        return this.programHandle;
    }

    public void unUse() {
        GLES20.glUseProgram(0);
    }

    public void use() {
        GLES20.glUseProgram(this.programHandle);
    }
}
