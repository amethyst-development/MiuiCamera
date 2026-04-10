package Le;

import android.opengl.GLES20;
import com.xiaomi.gl.ShaderManager;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends a {
    @Override // Le.a
    public final void d() throws Throwable {
        int iA = ShaderManager.a(25);
        this.f4947a = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(c.class, "BlackHighLightProgram: mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.b = GLES20.glGetUniformLocation(this.f4947a, "uMVPMatrix");
        this.f4948c = GLES20.glGetUniformLocation(this.f4947a, "uSTMatrix");
        this.d = GLES20.glGetUniformLocation(this.f4947a, "sTexture");
        this.e = GLES20.glGetAttribLocation(this.f4947a, "aPosition");
        this.f4949f = GLES20.glGetAttribLocation(this.f4947a, "aTexCoord");
        this.f4954k = GLES20.glGetUniformLocation(this.f4947a, "avg");
        this.f4958o = GLES20.glGetUniformLocation(this.f4947a, "lumThresh");
        this.f4957n = GLES20.glGetUniformLocation(this.f4947a, "excludeMaxLumArea");
    }
}
