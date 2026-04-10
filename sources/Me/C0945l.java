package Me;

import android.graphics.RectF;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: Me.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0945l extends t {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5500o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5501p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public FloatBuffer f5502q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public FloatBuffer f5503r;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1966q;
    }

    @Override // Me.t
    public final void b(Be.k kVar) {
        super.b(kVar);
        int iA = ShaderManager.a(34);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(C0945l.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5491f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5492g = GLES20.glGetUniformLocation(this.d, "sPreTexture");
        this.f5493h = GLES20.glGetUniformLocation(this.d, "sWmTexture");
        this.f5494i = GLES20.glGetUniformLocation(this.d, "scale");
        this.f5495j = GLES20.glGetUniformLocation(this.d, "useBaseMap");
        this.f5496k = GLES20.glGetUniformLocation(this.d, "left_offset");
        this.f5497l = GLES20.glGetUniformLocation(this.d, "top_offset");
        this.f5498m = GLES20.glGetUniformLocation(this.d, "uDisplayP3ToSrgb");
        this.f5499n = GLES20.glGetUniformLocation(this.d, "uCinematicRadio");
        this.f5500o = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5501p = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        if (!GLES20.glIsProgram(this.d)) {
            LogRE.e("MergeWaterMarkRenderer", "initShader Invalid shader program. shaderProgram:" + this.d);
        }
        if (this.f5502q == null) {
            this.f5502q = Ge.i.b(Ge.i.b);
        }
        if (this.f5503r == null) {
            this.f5503r = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.d, "MergeWaterMarkRenderer");
        this.d = 0;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        Ce.b bVar;
        Ce.a aVar = lVar.f1175m;
        if (aVar == null || (bVar = aVar.f1717a) == null || bVar.b[0] == 0) {
            LogRE.w("MergeWaterMarkRenderer", " invalid textureId, normal render fail !!!");
            return -1;
        }
        Ge.h hVar = lVar.f1172j;
        hVar.e();
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("onRender Invalid shader program. shaderProgram:" + this.d);
        }
        if (lVar.f1177o) {
            MIGL.glBindFramebuffer(lVar.f1175m.b.f1719c[0]);
        }
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5500o);
        GLES20.glEnableVertexAttribArray(this.f5501p);
        GLES20.glViewport(0, 0, lVar.f1175m.f1717a.d.getWidth(), lVar.f1175m.f1717a.d.getHeight());
        hVar.c(lVar.f1175m.f1717a.d.getWidth(), lVar.f1175m.f1717a.d.getHeight());
        hVar.f(lVar.f1175m.f1717a.d.getWidth(), lVar.f1175m.f1717a.d.getHeight());
        GLES20.glUniformMatrix4fv(this.e, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5491f, 1, false, lVar.f1172j.e, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, lVar.f1167c.c());
        GLES20.glUniform1i(this.f5492g, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, lVar.f1175m.f1717a.b[0]);
        GLES20.glUniform1i(this.f5493h, 1);
        GLES20.glUniform2f(this.f5494i, (lVar.f1175m.f1717a.d.getWidth() * 1.0f) / lVar.f1167c.d(), (lVar.f1175m.f1717a.d.getHeight() * 1.0f) / lVar.f1167c.b());
        GLES20.glUniform1i(this.f5495j, lVar.f1178p ? 1 : 0);
        GLES20.glUniform1i(this.f5499n, lVar.f1173k ? 1 : 0);
        RectF rectF = lVar.f1176n;
        float f10 = rectF.left;
        float f11 = rectF.top;
        GLES20.glUniform1f(this.f5496k, f10 / lVar.f1175m.f1717a.d.getWidth());
        GLES20.glUniform1f(this.f5497l, f11 / lVar.f1175m.f1717a.d.getHeight());
        GLES20.glVertexAttribPointer(this.f5500o, 2, 5126, false, 8, (Buffer) this.f5502q);
        GLES20.glVertexAttribPointer(this.f5501p, 2, 5126, false, 8, (Buffer) this.f5503r);
        int i10 = this.f5498m;
        if (i10 != -1) {
            if (lVar.b == Ge.a.b && lVar.e == Ge.a.f3097a) {
                GLES20.glUniform1f(i10, 1.0f);
            } else {
                GLES20.glUniform1f(i10, 0.0f);
            }
        }
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.glBindFramebuffer(0);
        GLES20.glDisableVertexAttribArray(this.f5500o);
        GLES20.glDisableVertexAttribArray(this.f5501p);
        hVar.d();
        Ce.b bVar2 = lVar.f1175m.b;
        if (bVar2 == null) {
            return 0;
        }
        return bVar2.b[0];
    }
}
