package Me;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class P extends t {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5356j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5357k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FloatBuffer f5358l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FloatBuffer f5359m;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1948b0;
    }

    @Override // Me.t
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        int iA = ShaderManager.a(35);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(P.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5352f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5353g = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5356j = GLES20.glGetUniformLocation(this.d, "uSwapUV");
        this.f5357k = GLES20.glGetUniformLocation(this.d, "uSize");
        this.f5354h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5355i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        if (!GLES20.glIsProgram(this.d)) {
            LogRE.e("YuvFillRgbRenderer", "initShader Invalid shader program. shaderProgram:" + this.d);
        }
        if (this.f5358l == null) {
            this.f5358l = Ge.i.b(Ge.i.b);
        }
        if (this.f5359m == null) {
            this.f5359m = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.d, "YuvFillRgbRenderer");
        this.d = 0;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        if (lVar.f1167c.c() == 0) {
            LogRE.w("YuvFillRgbRenderer", " invalid textureId, normal render fail !!!");
            return -1;
        }
        Ge.h hVar = lVar.f1172j;
        hVar.e();
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("onRender Invalid shader program. shaderProgram:" + this.d);
        }
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5354h);
        GLES20.glEnableVertexAttribArray(this.f5355i);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        hVar.c(rect.width(), rect.height());
        hVar.f(rect.width(), rect.height());
        GLES20.glUniformMatrix4fv(this.e, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5352f, 1, false, hVar.e, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, lVar.f1167c.c());
        GLES20.glUniform1i(this.f5353g, 0);
        GLES20.glUniform1i(this.f5356j, 1);
        GLES20.glUniform2f(this.f5357k, rect.width() * 1.0f, rect.height() * 1.0f);
        GLES20.glVertexAttribPointer(this.f5354h, 2, 5126, false, 8, (Buffer) this.f5358l);
        GLES20.glVertexAttribPointer(this.f5355i, 2, 5126, false, 8, (Buffer) this.f5359m);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f5354h);
        GLES20.glDisableVertexAttribArray(this.f5355i);
        hVar.d();
        return 0;
    }
}
