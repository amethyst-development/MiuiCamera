package Le;

import Be.l;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ByteBuffer f4964u = ByteBuffer.allocate(1024);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f4965v = new byte[1024];

    @Override // Le.a
    public final void d() throws Throwable {
        int iA = ShaderManager.a(19);
        this.f4947a = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(h.class, "SamplingProgram: mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.b = GLES20.glGetUniformLocation(this.f4947a, "uMVPMatrix");
        this.f4948c = GLES20.glGetUniformLocation(this.f4947a, "uSTMatrix");
        this.d = GLES20.glGetUniformLocation(this.f4947a, "sTexture");
        this.e = GLES20.glGetAttribLocation(this.f4947a, "aPosition");
        this.f4949f = GLES20.glGetAttribLocation(this.f4947a, "aTexCoord");
    }

    public final float f(l lVar) {
        a(16, 16, 0);
        b(lVar, 16, 16);
        int iC = lVar.f1167c.c();
        GLES20.glEnableVertexAttribArray(this.e);
        GLES20.glEnableVertexAttribArray(this.f4949f);
        GLES20.glVertexAttribPointer(this.e, 2, 5126, false, 8, (Buffer) this.f4960q);
        GLES20.glVertexAttribPointer(this.f4949f, 2, 5126, false, 8, (Buffer) this.f4961r);
        GLES20.glUniformMatrix4fv(this.b, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(this.f4948c, 1, false, lVar.f1172j.e, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        GLES20.glUniform1i(this.d, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.e);
        GLES20.glDisableVertexAttribArray(this.f4949f);
        this.f4964u.rewind();
        GLES20.glReadPixels(0, 0, 16, 16, 6408, 5121, this.f4964u);
        this.f4964u.get(this.f4965v);
        float f10 = 0.0f;
        for (int i10 = 0; i10 < 256; i10++) {
            float f11 = r4[r5 + 1] * 0.7152f;
            f10 += (r4[r5 + 2] * 0.0722f) + f11 + (this.f4965v[i10 * 4] * 0.2126f);
        }
        MIGL.glBindFramebuffer(0);
        return (f10 / 256.0f) / 255.0f;
    }
}
