package Ha;

import A.Q;
import A3.H2;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[] f3390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float[] f3391h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3392a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3393c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3394f;

    static {
        float[] fArr = new float[16];
        f3390g = fArr;
        Matrix.setIdentityM(fArr, 0);
        float[] fArr2 = new float[16];
        f3391h = fArr2;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.translateM(fArr2, 0, 0.0f, 1.0f, 0.0f);
        Matrix.scaleM(fArr2, 0, 1.0f, -1.0f, 1.0f);
    }

    public static void a(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 1285) {
            Log.i("Texture2dProgram", str + " GL_OUT_OF_MEMORY");
        }
        if (iGlGetError == 0 || iGlGetError == 1285) {
            return;
        }
        StringBuilder sbI = H2.i(str, ": glError 0x");
        sbI.append(Integer.toHexString(iGlGetError));
        String string = sbI.toString();
        Log.e("Texture2dProgram", string);
        throw new RuntimeException(string);
    }

    public static void b(int i10, String str) {
        if (i10 < 0) {
            throw new RuntimeException(Q.e("Unable to locate '", str, "' in program"));
        }
    }

    public static int c(String str) {
        int iD;
        int iD2 = d(35633, "#version 310 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nlayout (location = 0) in vec4 aPosition;\nlayout (location = 1) in vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n");
        if (iD2 == 0 || (iD = d(35632, str)) == 0) {
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        a("glCreateProgram");
        if (iGlCreateProgram == 0) {
            Log.e("Texture2dProgram", "Could not create program");
        }
        GLES20.glAttachShader(iGlCreateProgram, iD2);
        a("glAttachShader");
        GLES20.glAttachShader(iGlCreateProgram, iD);
        a("glAttachShader");
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return iGlCreateProgram;
        }
        Log.e("Texture2dProgram", "Could not link program: ");
        Log.e("Texture2dProgram", GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }

    public static int d(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        a("glCreateShader type=" + i10);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e("Texture2dProgram", "Could not compile shader " + i10 + ":");
        StringBuilder sb2 = new StringBuilder(" ");
        sb2.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
        Log.e("Texture2dProgram", sb2.toString());
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }
}
