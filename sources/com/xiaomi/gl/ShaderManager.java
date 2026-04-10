package com.xiaomi.gl;

import A.P;
import android.opengl.GLES20;
import android.opengl.GLES30;
import androidx.annotation.NonNull;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class ShaderManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<Integer, a> f18694a = new HashMap<>(50);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f18695a;
        public final int b;

        public a(ByteBuffer byteBuffer, int i10) {
            this.f18695a = byteBuffer;
            this.b = i10;
        }
    }

    static {
        System.loadLibrary("render_engine");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(int i10) throws Throwable {
        int iB;
        LogRE.d("ShaderManager", "createProgram type : " + i10);
        HashMap<Integer, a> map = f18694a;
        int i11 = 0;
        if (map.containsKey(Integer.valueOf(i10))) {
            LogRE.d("ShaderManager", "ExistProgramCache in map , type : " + i10);
            int iGlCreateProgram = MIGL.glCreateProgram("ShaderManager");
            a aVar = map.get(Integer.valueOf(i10));
            if (aVar == null) {
                LogRE.w("ShaderManager", "type : " + i10 + " getBuffer is null !!! ");
                map.remove(Integer.valueOf(i10));
                MIGL.glDeleteProgram(iGlCreateProgram, "getProgramFromCache");
            } else {
                if (!GLES20.glIsProgram(iGlCreateProgram)) {
                    LogRE.e("ShaderManager", "Invalid shaderProgram:" + iGlCreateProgram);
                }
                ByteBuffer byteBuffer = aVar.f18695a;
                int iCapacity = byteBuffer.capacity();
                int i12 = aVar.b;
                GLES30.glProgramBinary(iGlCreateProgram, i12, byteBuffer, iCapacity);
                IntBuffer intBufferAllocate = IntBuffer.allocate(1);
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, intBufferAllocate);
                if (intBufferAllocate.get(0) == 0 || MIGL.checkGlError("glProgramBinary") != 0) {
                    LogRE.w("ShaderManager", "getProgramFromCache  type : " + i10 + " Link program fail!!! deleteInvalidBuffer");
                    MIGL.glDeleteProgram(iGlCreateProgram, "ShaderManager");
                    map.remove(Integer.valueOf(i10));
                } else {
                    MIGL.addProgram(iGlCreateProgram);
                    LogRE.d("ShaderManager", " getProgramFromCache type : " + i10 + " Link program success size = " + byteBuffer.capacity() + " format = " + i12 + "  programID : " + iGlCreateProgram);
                    if (iGlCreateProgram > -1) {
                        LogRE.d("ShaderManager", "addProgramBinaryFromCache  type : " + i10);
                        return iGlCreateProgram;
                    }
                }
            }
            iGlCreateProgram = -1;
            if (iGlCreateProgram > -1) {
            }
        }
        String shaderByType = getShaderByType(0);
        String shaderByType2 = getShaderByType(i10);
        try {
            int iB2 = b(35633, shaderByType);
            try {
                iB = b(35632, shaderByType2);
                try {
                    int iGlCreateProgram2 = MIGL.glCreateProgram("ShaderManager");
                    GLES20.glAttachShader(iGlCreateProgram2, iB2);
                    GLES20.glAttachShader(iGlCreateProgram2, iB);
                    GLES20.glLinkProgram(iGlCreateProgram2);
                    int[] iArr = new int[1];
                    c(iGlCreateProgram2, i10);
                    GLES20.glGetProgramiv(iGlCreateProgram2, 35714, iArr, 0);
                    if (iArr[0] != 0) {
                        MIGL.glDeleteShader(iB2, "ShaderManager");
                        MIGL.glDeleteShader(iB, "ShaderManager");
                        return iGlCreateProgram2;
                    }
                    String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(iGlCreateProgram2);
                    MIGL.glDeleteProgram(iGlCreateProgram2, "ShaderManager");
                    throw new RuntimeException("Failed to create shader program: " + strGlGetProgramInfoLog);
                } catch (Throwable th2) {
                    th = th2;
                    i11 = iB2;
                    MIGL.glDeleteShader(i11, "ShaderManager");
                    MIGL.glDeleteShader(iB, "ShaderManager");
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                iB = 0;
            }
        } catch (Throwable th4) {
            th = th4;
            iB = 0;
        }
    }

    public static int b(int i10, @NonNull String str) {
        int iGlCreateShader = MIGL.glCreateShader(i10, "ShaderManager");
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        MIGL.glDeleteShader(iGlCreateShader, "ShaderManager");
        throw new RuntimeException(P.e(i10, "Failed to create shader(", "): ", strGlGetShaderInfoLog));
    }

    public static void c(int i10, int i11) {
        IntBuffer intBufferAllocate = IntBuffer.allocate(1);
        GLES20.glGetIntegerv(34814, intBufferAllocate);
        if (intBufferAllocate.get(0) < 1) {
            LogRE.w("ShaderManager", " Current Device dose not support any binary formats ");
            return;
        }
        IntBuffer intBufferAllocate2 = IntBuffer.allocate(1);
        GLES20.glGetProgramiv(i10, 34625, intBufferAllocate2);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(intBufferAllocate2.get(0));
        GLES30.glGetProgramBinary(i10, intBufferAllocate2.get(0), null, intBufferAllocate, byteBufferAllocate);
        f18694a.put(Integer.valueOf(i11), new a(byteBufferAllocate, intBufferAllocate.get(0)));
        LogRE.d("ShaderManager", "addProgramBinary  format = " + intBufferAllocate.get(0) + "  bufsize = " + intBufferAllocate2.get(0));
    }

    public static native String getShaderByType(int i10);
}
