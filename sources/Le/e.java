package Le;

import Be.l;
import android.graphics.Rect;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends a {
    @Override // Le.a
    public final void d() throws Throwable {
        int iA = ShaderManager.a(26);
        this.f4947a = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(e.class, "DownBlurProgram: mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.b = GLES20.glGetUniformLocation(this.f4947a, "uMVPMatrix");
        this.f4948c = GLES20.glGetUniformLocation(this.f4947a, "uSTMatrix");
        this.d = GLES20.glGetUniformLocation(this.f4947a, "sTexture");
        this.e = GLES20.glGetAttribLocation(this.f4947a, "aPosition");
        this.f4949f = GLES20.glGetAttribLocation(this.f4947a, "aTexCoord");
        this.f4950g = GLES20.glGetUniformLocation(this.f4947a, "width");
        this.f4951h = GLES20.glGetUniformLocation(this.f4947a, "height");
        this.f4952i = GLES20.glGetUniformLocation(this.f4947a, "radius");
        this.f4953j = GLES20.glGetUniformLocation(this.f4947a, "scale");
    }

    public final void f(l lVar) {
        int iWidth = lVar.f1168f.width() / 2;
        Rect rect = lVar.f1168f;
        g(lVar, 0.5f, iWidth, rect.height() / 2, 1, lVar.d.c());
        g(lVar, 0.25f, rect.width() / 4, rect.height() / 4, 2, this.f4962s[1]);
        g(lVar, 0.125f, rect.width() / 8, rect.height() / 8, 3, this.f4962s[2]);
        g(lVar, 0.0625f, rect.width() / 16, rect.height() / 16, 4, this.f4962s[3]);
        g(lVar, 0.03125f, rect.width() / 32, rect.height() / 32, 5, this.f4962s[4]);
    }

    public final void g(l lVar, float f10, int i10, int i11, int i12, int i13) {
        a(i10, i11, i12);
        b(lVar, i10, i11);
        GLES20.glEnableVertexAttribArray(this.e);
        GLES20.glEnableVertexAttribArray(this.f4949f);
        GLES20.glVertexAttribPointer(this.e, 2, 5126, false, 8, (Buffer) this.f4960q);
        GLES20.glVertexAttribPointer(this.f4949f, 2, 5126, false, 8, (Buffer) this.f4961r);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i13);
        GLES20.glUniform1i(this.d, 0);
        GLES20.glUniformMatrix4fv(this.b, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(this.f4948c, 1, false, lVar.f1172j.e, 0);
        GLES20.glUniform1f(this.f4953j, f10);
        int i14 = this.f4950g;
        Rect rect = lVar.f1168f;
        GLES20.glUniform1f(i14, rect.width());
        GLES20.glUniform1f(this.f4951h, rect.height());
        GLES20.glUniform1f(this.f4952i, 4.0f);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.e);
        GLES20.glDisableVertexAttribArray(this.f4949f);
        MIGL.glBindFramebuffer(0);
    }
}
