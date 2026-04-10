package Me;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: Me.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0948o extends t {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5524i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5526k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FloatBuffer f5527l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FloatBuffer f5528m;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1969t;
    }

    @Override // Me.t
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        int iA = ShaderManager.a(32);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(C0948o.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5521f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5522g = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5525j = GLES20.glGetUniformLocation(this.d, "uCinematicRadio");
        this.f5526k = GLES20.glGetUniformLocation(this.d, "uDisplayP3ToSrgb");
        this.f5523h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5524i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        if (!GLES20.glIsProgram(this.d)) {
            LogRE.e("NormalRgbRenderer", "initShader Invalid shader program. shaderProgram:" + this.d);
        }
        if (this.f5527l == null) {
            this.f5527l = Ge.i.b(Ge.i.b);
        }
        if (this.f5528m == null) {
            this.f5528m = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.d, "NormalRgbRenderer");
        this.d = 0;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        if (lVar.f1167c.c() == 0) {
            LogRE.w("NormalRgbRenderer", " invalid textureId, normal render fail !!!");
            return -1;
        }
        Ge.h hVar = lVar.f1172j;
        hVar.e();
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("onRender Invalid shader program. shaderProgram:" + this.d);
        }
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5523h);
        GLES20.glEnableVertexAttribArray(this.f5524i);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        hVar.c(rect.width(), rect.height());
        hVar.f(rect.width(), rect.height());
        int iC = lVar.f1167c.c();
        boolean z4 = lVar.f1173k;
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        GLES20.glUniformMatrix4fv(this.e, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5521f, 1, false, hVar.e, 0);
        GLES20.glUniform1i(this.f5522g, 0);
        GLES20.glUniform1i(this.f5525j, z4 ? 1 : 0);
        GLES20.glVertexAttribPointer(this.f5523h, 2, 5126, false, 8, (Buffer) this.f5527l);
        GLES20.glVertexAttribPointer(this.f5524i, 2, 5126, false, 8, (Buffer) this.f5528m);
        int i10 = this.f5526k;
        if (i10 != -1) {
            if (lVar.b == Ge.a.b && lVar.e == Ge.a.f3097a) {
                GLES20.glUniform1f(i10, 1.0f);
            } else {
                GLES20.glUniform1f(i10, 0.0f);
            }
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f5523h);
        GLES20.glDisableVertexAttribArray(this.f5524i);
        hVar.d();
        return 0;
    }
}
