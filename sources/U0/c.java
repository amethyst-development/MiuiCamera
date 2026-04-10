package U0;

import A.N2;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8730a = -1;
    public Serializable b = new HashMap();

    public static int c(int i10, String str) {
        int iGlCreateShader = MIGL.glCreateShader(i10, "ShaderProgram");
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        MIGL.glDeleteShader(iGlCreateShader, "ShaderProgram");
        throw new IllegalArgumentException(N2.g("Shader compilation failed with: ", strGlGetShaderInfoLog));
    }

    public void a(String str) {
        int iC = c(35633, "#version 310 es\nuniform mat4 uOrientationM;\nuniform mat4 uTransformM;\nlayout (location = 0) in vec2 aPosition;\nout vec2 vTextureCoord;\nvoid main() {\ngl_Position = vec4(aPosition, 0.0, 1.0);\nvTextureCoord = (uTransformM * ((uOrientationM * gl_Position + 1.0) * 0.5)).xy;}");
        if (iC == 0) {
            this.f8730a = 0;
            return;
        }
        int iC2 = c(35632, str);
        if (iC2 == 0) {
            this.f8730a = 0;
            return;
        }
        int iGlCreateProgram = MIGL.glCreateProgram("ShaderProgram");
        this.f8730a = iGlCreateProgram;
        GLES20.glAttachShader(iGlCreateProgram, iC);
        GLES20.glAttachShader(this.f8730a, iC2);
        GLES20.glLinkProgram(this.f8730a);
    }

    public int b(String str) {
        HashMap map = (HashMap) this.b;
        if (map.containsKey(str)) {
            return ((Integer) map.get(str)).intValue();
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f8730a, str);
        if (iGlGetAttribLocation == -1) {
            iGlGetAttribLocation = GLES20.glGetUniformLocation(this.f8730a, str);
        }
        if (iGlGetAttribLocation == -1) {
            throw new IllegalStateException("Can't find a location for attribute ".concat(str));
        }
        map.put(str, Integer.valueOf(iGlGetAttribLocation));
        return iGlGetAttribLocation;
    }
}
