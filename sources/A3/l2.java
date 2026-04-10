package A3;

import A.C0644w3;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f748a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f749c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ByteBuffer f752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ByteBuffer f753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SurfaceTexture f754j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float[] f755k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f756l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f757m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f758n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f759o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[] f760p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f761q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f762r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f763s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f764t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f765u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f766v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f767w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int[] f768x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ByteBuffer f769y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final float[] f747z = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final float[] f746A = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    public static int b(String str) {
        int iC = c(35633, "#version 310 es\nlayout (location = 0) in vec4 vertexIn;layout (location = 1) in vec2 textureIn;out vec2 textureOut;uniform mat4 modelViewProjectionMatrix;void main() {gl_Position = modelViewProjectionMatrix*vertexIn ;textureOut = (vec4(textureIn, 0.0, 1.0)).xy;}");
        int iC2 = c(35632, str);
        Log.d("MiGLSurfaceViewRender", C0644w3.i("vertex shader: #version 310 es\nlayout (location = 0) in vec4 vertexIn;layout (location = 1) in vec2 textureIn;out vec2 textureOut;uniform mat4 modelViewProjectionMatrix;void main() {gl_Position = modelViewProjectionMatrix*vertexIn ;textureOut = (vec4(textureIn, 0.0, 1.0)).xy;} -- ", iC), new Object[0]);
        StringBuilder sb2 = new StringBuilder("fragment shader: ");
        sb2.append(str);
        Log.d("MiGLSurfaceViewRender", A.M.g(sb2, " -- ", iC2), new Object[0]);
        int iGlCreateProgram = MIGL.glCreateProgram("MiGLSurfaceViewRender");
        if (iGlCreateProgram != 0) {
            GLES20.glAttachShader(iGlCreateProgram, iC);
            GLES20.glAttachShader(iGlCreateProgram, iC2);
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                Log.i("MiGLSurfaceViewRender", C0644w3.i("Fail to createProgram: ", iGlCreateProgram), new Object[0]);
                MIGL.glDeleteProgram(iGlCreateProgram, "MiGLSurfaceViewRender");
                iGlCreateProgram = 0;
            }
        }
        MIGL.glDeleteShader(iC, "MiGLSurfaceViewRender");
        MIGL.glDeleteShader(iC2, "MiGLSurfaceViewRender");
        Log.d("MiGLSurfaceViewRender", " end if program: " + iGlCreateProgram, new Object[0]);
        return iGlCreateProgram;
    }

    public static int c(int i10, String str) {
        int iGlCreateShader = MIGL.glCreateShader(i10, "MiGLSurfaceViewRender");
        Log.d("MiGLSurfaceViewRender", C0644w3.i("shader: ", iGlCreateShader), new Object[0]);
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] == 0) {
                MIGL.glDeleteShader(iGlCreateShader, "MiGLSurfaceViewRender");
                iGlCreateShader = 0;
            }
        }
        Log.d("MiGLSurfaceViewRender", C0644w3.i("end shader: ", iGlCreateShader), new Object[0]);
        return iGlCreateShader;
    }

    public final void a() {
        GLES20.glViewport(0, 0, 3840, 2160);
        MIGL.glBindFramebuffer(this.f762r);
        GLES20.glUseProgram(this.e);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f756l);
        MIGL.checkGlErrorAndExit();
        GLES20.glUniform1i(this.f757m, 0);
        MIGL.checkGlErrorAndExit();
        GLES20.glUniformMatrix4fv(this.f758n, 1, false, this.f755k, 0);
        MIGL.checkGlErrorAndExit();
        GLES20.glEnableVertexAttribArray(this.f748a);
        MIGL.checkGlErrorAndExit();
        GLES20.glVertexAttribPointer(this.f748a, 2, 5126, false, 0, (Buffer) this.f752h);
        MIGL.checkGlErrorAndExit();
        GLES20.glEnableVertexAttribArray(this.b);
        MIGL.checkGlErrorAndExit();
        GLES20.glVertexAttribPointer(this.b, 2, 5126, false, 0, (Buffer) this.f753i);
        MIGL.checkGlErrorAndExit();
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.checkGlErrorAndExit();
        GLES20.glFinish();
        MIGL.checkGlErrorAndExit();
        GLES20.glDisableVertexAttribArray(this.f748a);
        GLES20.glDisableVertexAttribArray(this.b);
        MIGL.checkGlErrorAndExit();
        MIGL.glBindFramebuffer(0);
    }
}
