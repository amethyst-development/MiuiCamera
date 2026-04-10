package W0;

import android.content.Context;
import android.opengl.GLES20;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import com.xiaomi.utils.OpenGl3dUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList<Runnable> f9753a = new LinkedList<>();
    public final String b = "#version 310 es \nlayout(location = 0) in vec4 position;\nlayout(location = 1) in vec4 inputTextureCoordinate;\n \nout vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9754c = "#version 310 es\n precision mediump float;\n in highp vec2 textureCoordinate;\n out vec4 outColor;\n uniform float strength;\n uniform sampler2D inputImageTexture;\n uniform mediump sampler3D inputImageTexture2;\n void main()\n {\n     vec4 textureColor = texture(inputImageTexture, textureCoordinate);\n     vec4 filterColor = texture(inputImageTexture2, textureColor.rgb);\n     outColor = mix(textureColor, vec4(filterColor.rgb, textureColor.w), strength);\n }";
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9757h;

    public z() {
        ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer().put(A.b).position(0);
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        float[] fArr = A.f9469a;
        floatBufferAsFloatBuffer.put(new float[]{fArr[0], fArr[1] == 0.0f ? 1.0f : 0.0f, fArr[2], fArr[3] == 0.0f ? 1.0f : 0.0f, fArr[4], fArr[5] == 0.0f ? 1.0f : 0.0f, fArr[6], fArr[7] == 0.0f ? 1.0f : 0.0f}).position(0);
    }

    public final void a(Context context) {
        C1110b c1110b = (C1110b) this;
        int[] iArr = new int[1];
        int iD = U0.b.d(c1110b.b, 35633);
        int i10 = 0;
        if (iD == 0) {
            Log.d("Load Program", "Vertex Shader Failed", new Object[0]);
        } else {
            int iD2 = U0.b.d(c1110b.f9754c, 35632);
            if (iD2 == 0) {
                Log.d("Load Program", "Fragment Shader Failed", new Object[0]);
            } else {
                int iGlCreateProgram = MIGL.glCreateProgram("OpenGlUtils");
                GLES20.glAttachShader(iGlCreateProgram, iD);
                GLES20.glAttachShader(iGlCreateProgram, iD2);
                GLES20.glLinkProgram(iGlCreateProgram);
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                if (iArr[0] <= 0) {
                    Log.d("Load Program", "Linking Failed", new Object[0]);
                } else {
                    MIGL.glDeleteShader(iD, "OpenGlUtils");
                    MIGL.glDeleteShader(iD2, "OpenGlUtils");
                    i10 = iGlCreateProgram;
                }
            }
        }
        c1110b.d = i10;
        c1110b.e = GLES20.glGetAttribLocation(i10, "position");
        c1110b.f9755f = GLES20.glGetUniformLocation(c1110b.d, "inputImageTexture");
        c1110b.f9756g = GLES20.glGetAttribLocation(c1110b.d, "inputTextureCoordinate");
        c1110b.f9757h = true;
        c1110b.f9477n = GLES20.glGetUniformLocation(c1110b.d, "inputImageTexture2");
        c1110b.f9478o = GLES20.glGetUniformLocation(c1110b.d, "strength");
        this.f9757h = true;
        RunnableC1109a runnableC1109a = new RunnableC1109a(c1110b, context);
        synchronized (c1110b.f9753a) {
            c1110b.f9753a.addLast(runnableC1109a);
        }
    }

    public final void b(int i10, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, Context context) {
        GLES20.glUseProgram(this.d);
        synchronized (this.f9753a) {
            while (!this.f9753a.isEmpty()) {
                try {
                    this.f9753a.removeFirst().run();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (this.f9757h) {
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.e, 2, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.e);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.f9756g, 2, 5126, false, 0, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.f9756g);
            if (i10 != -1) {
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i10);
                GLES20.glUniform1i(this.f9755f, 0);
            }
            C1110b c1110b = (C1110b) this;
            int i11 = c1110b.f9479p;
            if (i11 != -1) {
                if (!GLES20.glIsTexture(i11)) {
                    c1110b.f9479p = OpenGl3dUtils.c(context, c1110b.f9476m, false, c1110b.f9473j, c1110b.f9472i);
                    Log.d("ColorLookupFilter", "onDrawArraysPre reload Texture " + c1110b.f9479p, new Object[0]);
                }
                GLES20.glActiveTexture(33987);
                GLES20.glBindTexture(32879, c1110b.f9479p);
                GLES20.glUniform1i(c1110b.f9477n, 3);
                GLES20.glUniform1f(c1110b.f9478o, Math.max(0, Math.min(100, c1110b.f9474k)) / 100.0f);
            }
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.e);
            GLES20.glDisableVertexAttribArray(this.f9756g);
            if (c1110b.f9479p != -1) {
                GLES20.glActiveTexture(33987);
                GLES20.glBindTexture(32879, 0);
                GLES20.glActiveTexture(33984);
            }
            GLES20.glBindTexture(3553, 0);
        }
    }
}
