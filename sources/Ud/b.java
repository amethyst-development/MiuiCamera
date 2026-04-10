package Ud;

import android.opengl.GLES20;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8792a;
    public Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b() {
        this.f8792a = 0;
        this.b = null;
    }

    public abstract Td.a a();

    public abstract void b();

    public void c() {
        Log.d("GlUtil", "release: " + this.f8792a, new Object[0]);
        MIGL.glDeleteProgram(this.f8792a, "GlUtil");
        this.f8792a = -1;
    }

    public b(String str) throws Throwable {
        int iB;
        int i10 = 0;
        try {
            int iB2 = a.b(35633, "#version 310 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nlayout (location = 0) in vec4 aPosition;\nlayout (location = 1) in vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n");
            if (iB2 == 0) {
                MIGL.glDeleteShader(iB2, "GlUtil");
                MIGL.glDeleteShader(0, "GlUtil");
            } else {
                try {
                    iB = a.b(35632, str);
                    if (iB != 0) {
                        try {
                            int iGlCreateProgram = MIGL.glCreateProgram("GlUtil");
                            GLES20.glAttachShader(iGlCreateProgram, iB2);
                            MIGL.checkGlError("glAttachShader");
                            GLES20.glAttachShader(iGlCreateProgram, iB);
                            MIGL.checkGlError("glAttachShader");
                            GLES20.glLinkProgram(iGlCreateProgram);
                            int[] iArr = new int[1];
                            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                            if (iArr[0] != 1) {
                                Log.e("GlUtil", "Could not link program: " + iGlCreateProgram, new Object[0]);
                                Log.e("GlUtil", GLES20.glGetProgramInfoLog(iGlCreateProgram), new Object[0]);
                                MIGL.glDeleteProgram(iGlCreateProgram, "GlUtil");
                            } else {
                                i10 = iGlCreateProgram;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i10 = iB2;
                            MIGL.glDeleteShader(i10, "GlUtil");
                            MIGL.glDeleteShader(iB, "GlUtil");
                            throw th;
                        }
                    }
                    MIGL.glDeleteShader(iB2, "GlUtil");
                    MIGL.glDeleteShader(iB, "GlUtil");
                } catch (Throwable th3) {
                    th = th3;
                    iB = 0;
                }
            }
            this.f8792a = i10;
            this.b = a();
            b();
        } catch (Throwable th4) {
            th = th4;
            iB = 0;
        }
    }
}
