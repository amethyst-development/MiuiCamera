package Me;

import android.graphics.RectF;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: Me.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0939f extends t {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5430j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5431k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5433m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5434n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FloatBuffer f5435o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public FloatBuffer f5436p;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1967r;
    }

    @Override // Me.t
    public final void b(Be.k kVar) {
        super.b(kVar);
        int iA = ShaderManager.a(36);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(C0939f.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5426f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5427g = GLES20.glGetUniformLocation(this.d, "sPreTexture");
        this.f5428h = GLES20.glGetUniformLocation(this.d, "sTextureArray");
        this.f5429i = GLES20.glGetUniformLocation(this.d, "layerIndex");
        this.f5430j = GLES20.glGetUniformLocation(this.d, "scale");
        this.f5431k = GLES20.glGetUniformLocation(this.d, "left_offset");
        this.f5432l = GLES20.glGetUniformLocation(this.d, "top_offset");
        this.f5433m = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5434n = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        if (!GLES20.glIsProgram(this.d)) {
            LogRE.e("DynamicWatermarkRenderer", "initShader Invalid shader program. shaderProgram:" + this.d);
        }
        if (this.f5435o == null) {
            this.f5435o = Ge.i.b(Ge.i.b);
        }
        if (this.f5436p == null) {
            this.f5436p = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.d, "DynamicWatermarkRenderer");
        this.d = 0;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        Ce.b bVar = lVar.f1167c;
        if (bVar == null || bVar.c() == 0) {
            LogRE.w("DynamicWatermarkRenderer", " invalid textureId, normal render fail !!!");
            return -1;
        }
        Ge.h hVar = lVar.f1172j;
        hVar.e();
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("onRender Invalid shader program. shaderProgram:" + this.d);
        }
        if (lVar.f1177o) {
            MIGL.glBindFramebuffer(lVar.d.a());
        }
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5433m);
        GLES20.glEnableVertexAttribArray(this.f5434n);
        GLES20.glViewport(0, 0, lVar.f1167c.d(), lVar.f1167c.b());
        hVar.c(lVar.f1167c.d(), lVar.f1167c.b());
        hVar.f(lVar.f1167c.d(), lVar.f1167c.b());
        GLES20.glUniformMatrix4fv(this.e, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5426f, 1, false, lVar.f1172j.e, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, lVar.f1167c.c());
        GLES20.glUniform1i(this.f5427g, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(35866, lVar.f1174l);
        GLES20.glUniform1i(this.f5428h, 1);
        GLES20.glUniform2f(this.f5430j, 1.0f / lVar.f1179q.f3502c.width(), 1.0f / lVar.f1179q.f3502c.height());
        He.a aVar = lVar.f1179q;
        int i10 = aVar.f3501a;
        GLES20.glUniform1i(this.f5429i, i10 % aVar.b);
        He.a aVar2 = lVar.f1179q;
        aVar2.f3501a = i10 + 1;
        RectF rectF = aVar2.f3502c;
        float f10 = rectF.left;
        float f11 = rectF.top;
        GLES20.glUniform1f(this.f5431k, f10);
        GLES20.glUniform1f(this.f5432l, f11);
        GLES20.glVertexAttribPointer(this.f5433m, 2, 5126, false, 8, (Buffer) this.f5435o);
        GLES20.glVertexAttribPointer(this.f5434n, 2, 5126, false, 8, (Buffer) this.f5436p);
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.glBindFramebuffer(0);
        GLES20.glDisableVertexAttribArray(this.f5433m);
        GLES20.glDisableVertexAttribArray(this.f5434n);
        hVar.d();
        Ce.b bVar2 = lVar.d;
        if (bVar2 == null) {
            return 0;
        }
        return bVar2.c();
    }
}
