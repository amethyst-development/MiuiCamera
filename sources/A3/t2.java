package A3;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import androidx.work.Data;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f816a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FloatBuffer f817c;
    public SurfaceTexture d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Ge.a f823k;

    public static int c(int i10, String str) {
        int iGlCreateShader = MIGL.glCreateShader(i10, "OESRenderer");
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
        Log.e("OESRenderer", K2.j.g(i10, "Could not compile shader ", ":"), new Object[0]);
        Log.e("OESRenderer", GLES20.glGetShaderInfoLog(iGlCreateShader), new Object[0]);
        MIGL.glDeleteShader(iGlCreateShader, "OESRenderer");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int iGlCreateProgram;
        int iC = c(35633, "#version 310 es\nlayout (location = 0) in vec4 aPosition;\nout vec2 vTexCoord;\nvoid main() {\n    gl_Position =    aPosition;\n    vTexCoord =  (((gl_Position + 1.0) * 0.5)).xy;\n}");
        this.e = iC;
        if (iC == 0) {
            iGlCreateProgram = 0;
        } else {
            int iC2 = c(35632, "#version 310 es\n#extension GL_OES_EGL_image_external_essl3 : enable \nprecision mediump float;\nin vec2 vTexCoord;\nout vec4 outColor;\nuniform mat4 uSTMatrix;\nuniform samplerExternalOES sTexture;\nuniform float uSrgbToDisplayP3;\nconst mat3 CSC_SRGB_TO_XYZ = mat3(\n    0.4123907992659595, 0.2126390058715103,  0.01933081871559185,\n    0.3575843393838779, 0.7151686787677559,  0.1191947797946259,\n    0.1804807884018343, 0.07219231536073372, 0.9505321522496606\n);\nconst mat3 CSC_XYZ_TO_DISPLAY_P3 = mat3(\n    2.493496911941424, -0.829488969561575,   0.03584583024378433,\n   -0.9313836179191236, 1.762664060318346,  -0.07617238926804171,\n   -0.4027107844507168, 0.02362468584194359, 0.9568845240076873\n);\nfloat oetf_sRGB(float linear) {\n    return linear <= 0.0031308 ? 12.92 * linear : 1.055 * pow(linear, 1.0 / 2.4) - 0.055;\n}\nfloat oetf_inverse_sRGB(float rgb) {\n    return rgb <= 0.04045 ? rgb / 12.92 : pow((rgb + 0.055) / 1.055, 2.4);\n}\nvoid main() {\n    vec2 uv = vTexCoord;\n    vec4 uvuv = vec4(uv.x,uv.y,0.0,1.0);\n    uvuv = uSTMatrix * uvuv;\n    vec3 color = texture(sTexture, uvuv.xy).rgb;\n    if (uSrgbToDisplayP3 > 0.5) {\n        color.r = oetf_inverse_sRGB(color.r);\n        color.g = oetf_inverse_sRGB(color.g);\n        color.b = oetf_inverse_sRGB(color.b);\n        vec3 xyz = CSC_SRGB_TO_XYZ * color.rgb;\n        vec3 rgb = CSC_XYZ_TO_DISPLAY_P3 * xyz;\n        color.r = oetf_sRGB(rgb.r);\n        color.g = oetf_sRGB(rgb.g);\n        color.b = oetf_sRGB(rgb.b);\n    }\n    outColor = vec4(color, 1.0);\n}");
            this.f818f = iC2;
            if (iC2 != 0) {
                iGlCreateProgram = MIGL.glCreateProgram("OESRenderer");
                if (iGlCreateProgram != 0) {
                    GLES20.glAttachShader(iGlCreateProgram, this.e);
                    U0.b.b("OESRenderer", "glAttachShader");
                    GLES20.glAttachShader(iGlCreateProgram, this.f818f);
                    U0.b.b("OESRenderer", "glAttachShader");
                    GLES20.glLinkProgram(iGlCreateProgram);
                    int[] iArr = new int[1];
                    GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                    if (iArr[0] != 1) {
                        Log.e("OESRenderer", "Could not link program: ", new Object[0]);
                        Log.e("OESRenderer", GLES20.glGetProgramInfoLog(iGlCreateProgram), new Object[0]);
                        MIGL.glDeleteProgram(iGlCreateProgram, "OESRenderer");
                        iGlCreateProgram = 0;
                    }
                }
                MIGL.glDeleteShader(this.e, "OESRenderer");
                MIGL.glDeleteShader(this.f818f, "OESRenderer");
            }
        }
        this.b = iGlCreateProgram;
        U0.b.b("OESRenderer", "createProgram");
        this.f819g = GLES20.glGetAttribLocation(this.b, "aPosition");
        this.f820h = GLES20.glGetUniformLocation(this.b, "sTexture");
        this.f821i = GLES20.glGetUniformLocation(this.b, "uSTMatrix");
        this.f822j = GLES20.glGetUniformLocation(this.b, "uSrgbToDisplayP3");
        U0.b.b("OESRenderer", "glGetUniformLocation");
        GLES20.glActiveTexture(33985);
        int iGlGenTextures = MIGL.glGenTextures("OESRenderer");
        int[] iArr2 = this.f816a;
        iArr2[0] = iGlGenTextures;
        GLES20.glBindTexture(36197, iGlGenTextures);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        U0.b.b("OESRenderer", "initOESTexture");
        Log.d("OESRenderer", "initOESTexture OESTexture: " + iArr2[0], new Object[0]);
    }

    public final void b(int i10, int i11, float[] fArr) {
        GLES20.glViewport(0, 0, i10, i11);
        GLES20.glUseProgram(this.b);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f816a[0]);
        GLES20.glUniform1i(this.f820h, 0);
        Ge.a aVar = this.f823k;
        if (aVar == Ge.a.b || aVar == Ge.a.f3098c) {
            Log.d("OESRenderer", "enable srgb to display p3 gamut mapping", new Object[0]);
            GLES20.glUniform1f(this.f822j, 1.0f);
        } else {
            GLES20.glUniform1f(this.f822j, 0.0f);
        }
        GLES20.glUniformMatrix4fv(this.f821i, 1, false, fArr, 0);
        GLES20.glVertexAttribPointer(this.f819g, 2, 5126, false, 0, (Buffer) this.f817c);
        GLES20.glEnableVertexAttribArray(this.f819g);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f819g);
    }
}
