package A3;

import A.C0644w3;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.work.Data;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import com.xiaomi.inceptionmediaprocess.OpenGlRender;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: A3.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0703k2 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final float[] f710H = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final float[] f711I = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f712A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int[] f714C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int[] f715D;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f724i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SurfaceTexture f727l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f729n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f730o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f734s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f735t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f736u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f737v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f738w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f739x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f741z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f719a = 0;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f720c = 0;
    public int d = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ByteBuffer f725j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ByteBuffer f726k = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float[] f728m = new float[16];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f731p = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f740y = new int[1];

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f713B = 0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f716E = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int[] f717F = new int[1];

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int[] f718G = new int[1];

    public C0703k2(OpenGlRender openGlRender) {
    }

    public static int b(String str) {
        int iC = c(35633, "#version 310 es\nlayout (location = 0) in vec4 vertexIn;\nlayout (location = 1) in vec2 textureIn;\nout vec2 textureOut;uniform mat4 modelViewProjectionMatrix;void main() {gl_Position = modelViewProjectionMatrix*vertexIn ;textureOut = (vec4(textureIn.x ,  textureIn.y , 0.0, 1.0)).xy;}");
        int iC2 = c(35632, str);
        Log.d("MiFilmDreamGLSurfaceViewRender", C0644w3.i("vertex shader: #version 310 es\nlayout (location = 0) in vec4 vertexIn;\nlayout (location = 1) in vec2 textureIn;\nout vec2 textureOut;uniform mat4 modelViewProjectionMatrix;void main() {gl_Position = modelViewProjectionMatrix*vertexIn ;textureOut = (vec4(textureIn.x ,  textureIn.y , 0.0, 1.0)).xy;} -- ", iC), new Object[0]);
        StringBuilder sb2 = new StringBuilder("fragment shader: ");
        sb2.append(str);
        Log.d("MiFilmDreamGLSurfaceViewRender", A.M.g(sb2, " -- ", iC2), new Object[0]);
        int iGlCreateProgram = MIGL.glCreateProgram("MiFilmDreamGLSurfaceViewRender");
        if (iGlCreateProgram != 0) {
            GLES20.glAttachShader(iGlCreateProgram, iC);
            GLES20.glAttachShader(iGlCreateProgram, iC2);
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                Log.d("MiFilmDreamGLSurfaceViewRender", C0644w3.i("Fail to createProgram: ", iGlCreateProgram), new Object[0]);
                MIGL.glDeleteProgram(iGlCreateProgram, "MiFilmDreamGLSurfaceViewRender");
                iGlCreateProgram = 0;
            }
        }
        MIGL.glDeleteShader(iC, "MiFilmDreamGLSurfaceViewRender");
        MIGL.glDeleteShader(iC2, "MiFilmDreamGLSurfaceViewRender");
        Log.d("MiFilmDreamGLSurfaceViewRender", " end if program: " + iGlCreateProgram, new Object[0]);
        return iGlCreateProgram;
    }

    public static int c(int i10, String str) {
        int iGlCreateShader = MIGL.glCreateShader(i10, "MiFilmDreamGLSurfaceViewRender");
        Log.d("MiFilmDreamGLSurfaceViewRender", C0644w3.i("shader: ", iGlCreateShader), new Object[0]);
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] == 0) {
                MIGL.glDeleteShader(iGlCreateShader, "MiFilmDreamGLSurfaceViewRender");
                iGlCreateShader = 0;
            }
        }
        Log.d("MiFilmDreamGLSurfaceViewRender", C0644w3.i("end shader: ", iGlCreateShader), new Object[0]);
        return iGlCreateShader;
    }

    public final void a(int i10, int i11, int i12, int i13, int i14) {
        GLES20.glViewport(i10, i11, i12, i13);
        GLES20.glUseProgram(this.f723h);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f729n);
        MIGL.checkGlErrorAndExit();
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.f740y[0]);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glUniform1i(this.f741z, 1);
        GLES20.glTexImage2D(3553, 0, 6408, 512, 512, 0, 6408, 5121, null);
        GLES20.glUniform1i(this.f712A, 0);
        MIGL.checkGlErrorAndExit();
        GLES20.glUniform1i(this.f722g, this.f713B);
        MIGL.checkGlErrorAndExit();
        GLES20.glUniform1i(this.f733r, this.f716E ? 1 : 0);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f723h, "tex_rgb"), 0);
        MIGL.checkGlErrorAndExit();
        if (this.f731p) {
            this.f731p = false;
        }
        GLES20.glUniform1i(this.f732q, 0);
        MIGL.checkGlErrorAndExit();
        float[] fArr = this.f728m;
        Matrix.setIdentityM(fArr, 0);
        Matrix.rotateM(this.f728m, 0, i14, 0.0f, 0.0f, 1.0f);
        GLES20.glUniformMatrix4fv(this.f736u, 1, false, fArr, 0);
        MIGL.checkGlErrorAndExit();
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f723h, "vertexIn");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        MIGL.checkGlErrorAndExit();
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) this.f725j);
        MIGL.checkGlErrorAndExit();
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f723h, "textureIn");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        MIGL.checkGlErrorAndExit();
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) this.f726k);
        MIGL.checkGlErrorAndExit();
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.checkGlErrorAndExit();
        GLES20.glFlush();
        MIGL.checkGlErrorAndExit();
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        MIGL.checkGlErrorAndExit();
    }
}
