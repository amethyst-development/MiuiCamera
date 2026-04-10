package Me;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: Me.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0946m extends t {
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5509k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FloatBuffer f5510l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FloatBuffer f5511m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f5512n;
    public int d = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f5513o = false;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1952e0;
    }

    @Override // Me.t
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        int iA = ShaderManager.a(1);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(C0946m.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5504f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5505g = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5508j = GLES20.glGetUniformLocation(this.d, "uAlpha");
        this.f5509k = GLES20.glGetUniformLocation(this.d, "uMixAlpha");
        this.f5506h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5507i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        if (!GLES20.glIsProgram(this.d)) {
            LogRE.e("NormalRenderer", "Invalid shader program. shaderProgram:" + this.d);
        }
        if (this.f5510l == null) {
            this.f5510l = Ge.i.b(Ge.i.b);
        }
        if (this.f5511m == null) {
            this.f5511m = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.d, "NormalRenderer");
        this.f5512n = null;
        this.d = 0;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        if (lVar.f1167c.c() == 0) {
            LogRE.w("NormalRenderer", " invalid textureId, normal render fail !!!");
            return -1;
        }
        Ge.h hVar = lVar.f1172j;
        hVar.e();
        MIGL.glBindFramebuffer(lVar.d.a());
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("Invalid shader program. shaderProgram:" + this.d);
        }
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5506h);
        GLES20.glEnableVertexAttribArray(this.f5507i);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        hVar.c(rect.width(), rect.height());
        if (this.f5512n != null) {
            hVar.g(r4.left, r4.top);
            hVar.f(this.f5512n.width(), this.f5512n.height());
        } else {
            hVar.f(rect.width(), rect.height());
        }
        int iC = lVar.f1167c.c();
        float f10 = hVar.f3138g;
        float f11 = hVar.f3139h;
        float[] fArr = hVar.e;
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        boolean z4 = f10 < 0.95f || f11 >= 0.0f;
        boolean z7 = this.f5513o;
        if (z4) {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(z7 ? 1 : 770, 771);
        } else {
            GLES20.glDisable(3042);
        }
        GLES20.glUniformMatrix4fv(this.e, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5504f, 1, false, fArr, 0);
        GLES20.glUniform1i(this.f5505g, 0);
        GLES20.glUniform1f(this.f5508j, 1.0f);
        GLES20.glUniform1f(this.f5509k, f11);
        GLES20.glVertexAttribPointer(this.f5506h, 2, 5126, false, 8, (Buffer) this.f5510l);
        GLES20.glVertexAttribPointer(this.f5507i, 2, 5126, false, 8, (Buffer) this.f5511m);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f5506h);
        GLES20.glDisableVertexAttribArray(this.f5507i);
        hVar.d();
        return lVar.d.c();
    }
}
