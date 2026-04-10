package Me;

import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: Me.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0949p extends t {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FloatBuffer f5533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FloatBuffer f5534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f5535l;

    public C0949p(boolean z4) {
        this.f5535l = z4;
    }

    @Override // Me.t
    public final De.d a() {
        return De.d.f1968s;
    }

    @Override // Me.t
    public final void b(Be.k kVar) {
        super.b(kVar);
        if (this.f5535l) {
            this.d = ShaderManager.a(37);
        } else {
            this.d = ShaderManager.a(16);
        }
        int i10 = this.d;
        if (i10 == 0) {
            throw new IllegalArgumentException(K2.j.h(C0949p.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(i10);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5529f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5530g = GLES20.glGetUniformLocation(this.d, "sPreTexture");
        this.f5531h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5532i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        if (!GLES20.glIsProgram(this.d)) {
            LogRE.e("NormalYuvToRgbRenderer", "initShader Invalid shader program. shaderProgram:" + this.d);
        }
        if (this.f5533j == null) {
            this.f5533j = Ge.i.b(Ge.i.b);
        }
        if (this.f5534k == null) {
            this.f5534k = Ge.i.b(Ge.i.f3143c);
        }
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.d, "NormalYuvToRgbRenderer");
        this.d = 0;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        Ce.b bVar = lVar.f1167c;
        if (bVar == null || bVar.c() == 0) {
            LogRE.w("NormalYuvToRgbRenderer", " invalid textureId, normal render fail !!!");
            return -1;
        }
        Ge.h hVar = lVar.f1172j;
        hVar.e();
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("onRender Invalid shader program. shaderProgram:" + this.d);
        }
        MIGL.glBindFramebuffer(lVar.d.a());
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5531h);
        GLES20.glEnableVertexAttribArray(this.f5532i);
        GLES20.glViewport(0, 0, lVar.f1167c.d(), lVar.f1167c.b());
        hVar.c(lVar.f1167c.d(), lVar.f1167c.b());
        hVar.f(lVar.f1167c.d(), lVar.f1167c.b());
        GLES20.glUniformMatrix4fv(this.e, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5529f, 1, false, lVar.f1171i, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, lVar.f1174l);
        GLES20.glUniform1i(this.f5530g, 0);
        GLES20.glVertexAttribPointer(this.f5531h, 2, 5126, false, 8, (Buffer) this.f5533j);
        GLES20.glVertexAttribPointer(this.f5532i, 2, 5126, false, 8, (Buffer) this.f5534k);
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.glBindFramebuffer(0);
        GLES20.glDisableVertexAttribArray(this.f5531h);
        GLES20.glDisableVertexAttribArray(this.f5532i);
        hVar.d();
        Ce.b bVar2 = lVar.d;
        if (bVar2 == null) {
            return 0;
        }
        return bVar2.c();
    }
}
