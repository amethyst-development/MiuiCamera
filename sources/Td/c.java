package Td;

import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends Ud.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8626c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8627f;

    public c() {
        super("#version 310 es\n#extension GL_OES_EGL_image_external_essl3 : enable \nprecision mediump float;\nin vec2 vTextureCoord;\nout vec4 outColor;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    outColor = texture(sTexture, vTextureCoord);\n}\n");
    }

    @Override // Ud.b
    public final a a() {
        return new a();
    }

    @Override // Ud.b
    public final void b() {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f8792a, "aPosition");
        this.e = iGlGetAttribLocation;
        Ud.a.a(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f8792a, "aTextureCoord");
        this.f8627f = iGlGetAttribLocation2;
        Ud.a.a(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f8792a, "uMVPMatrix");
        this.f8626c = iGlGetUniformLocation;
        Ud.a.a(iGlGetUniformLocation, "uMVPMatrix");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f8792a, "uTexMatrix");
        this.d = iGlGetUniformLocation2;
        Ud.a.a(iGlGetUniformLocation2, "uTexMatrix");
    }

    public final void d(int i10, float[] fArr, float[] fArr2) {
        MIGL.checkGlError("draw start");
        GLES20.glUseProgram(this.f8792a);
        MIGL.checkGlError("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniformMatrix4fv(this.f8626c, 1, false, fArr2, 0);
        MIGL.checkGlError("glUniformMatrix4fv");
        GLES20.glUniformMatrix4fv(this.d, 1, false, fArr, 0);
        MIGL.checkGlError("glUniformMatrix4fv");
        GLES20.glEnableVertexAttribArray(this.e);
        MIGL.checkGlError("glEnableVertexAttribArray");
        int i11 = this.e;
        a aVar = (a) this.b;
        GLES20.glVertexAttribPointer(i11, 2, 5126, false, 8, (Buffer) aVar.b);
        MIGL.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.f8627f);
        MIGL.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.f8627f, 2, 5126, false, 8, (Buffer) aVar.f8622a);
        MIGL.checkGlError("glVertexAttribPointer");
        GLES20.glDrawArrays(5, 0, aVar.f8623c);
        MIGL.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(this.e);
        GLES20.glDisableVertexAttribArray(this.f8627f);
        GLES20.glBindTexture(36197, 0);
        GLES20.glUseProgram(0);
    }
}
