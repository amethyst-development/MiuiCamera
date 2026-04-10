package Me;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: Me.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0947n extends t {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FloatBuffer f5519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FloatBuffer f5520l;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1964o;
    }

    @Override // Me.t
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        int iA = ShaderManager.a(31);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(C0947n.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5514f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5515g = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5518j = GLES20.glGetUniformLocation(this.d, "uSwapUV");
        this.f5516h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5517i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        if (!GLES20.glIsProgram(this.d)) {
            LogRE.e("NormalRgb2YuvRenderer", "initShader Invalid shader program. shaderProgram:" + this.d);
        }
        if (this.f5519k == null) {
            this.f5519k = Ge.i.b(Ge.i.b);
        }
        if (this.f5520l == null) {
            this.f5520l = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.d, "NormalRgb2YuvRenderer");
        this.d = 0;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        if (lVar.f1167c.c() == 0) {
            LogRE.w("NormalRgb2YuvRenderer", " invalid textureId, normal render fail !!!");
            return -1;
        }
        Ge.h hVar = lVar.f1172j;
        hVar.e();
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("onRender Invalid shader program. shaderProgram:" + this.d);
        }
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5516h);
        GLES20.glEnableVertexAttribArray(this.f5517i);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        hVar.c(rect.width(), rect.height());
        hVar.f(rect.width(), rect.height());
        GLES20.glUniformMatrix4fv(this.e, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5514f, 1, false, hVar.e, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, lVar.f1167c.c());
        GLES20.glUniform1i(this.f5515g, 0);
        GLES20.glUniform1i(this.f5518j, 0);
        GLES20.glVertexAttribPointer(this.f5516h, 2, 5126, false, 8, (Buffer) this.f5519k);
        GLES20.glVertexAttribPointer(this.f5517i, 2, 5126, false, 8, (Buffer) this.f5520l);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f5516h);
        GLES20.glDisableVertexAttribArray(this.f5517i);
        hVar.d();
        return 0;
    }
}
