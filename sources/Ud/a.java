package Ud;

import A.Q;
import K2.j;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f8791a;

    static {
        float[] fArr = new float[16];
        f8791a = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    public static void a(int i10, String str) {
        if (i10 < 0) {
            Log.e("GlUtil", Q.e("Unable to locate '", str, "' in program"), new Object[0]);
        }
    }

    public static int b(int i10, String str) {
        int iGlCreateShader = MIGL.glCreateShader(i10, "GlUtil");
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e("GlUtil", j.g(i10, "Could not compile shader ", ":"), new Object[0]);
        Log.e("GlUtil", " " + GLES20.glGetShaderInfoLog(iGlCreateShader), new Object[0]);
        MIGL.glDeleteShader(iGlCreateShader, "GlUtil");
        return 0;
    }
}
