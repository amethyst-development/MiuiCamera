package Me;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class H extends t {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5303i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FloatBuffer f5304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FloatBuffer f5305k;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1965p;
    }

    @Override // Me.t
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        int iA = ShaderManager.a(33);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(H.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5300f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5301g = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5302h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5303i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        if (!GLES20.glIsProgram(this.d)) {
            LogRE.e("WaterMarkRenderer", "initShader Invalid shader program. shaderProgram:" + this.d);
        }
        if (this.f5304j == null) {
            this.f5304j = Ge.i.b(Ge.i.b);
        }
        if (this.f5305k == null) {
            this.f5305k = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.d, "WaterMarkRenderer");
        this.d = 0;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        Ce.b bVar = lVar.f1167c;
        if (bVar == null || bVar.c() == 0 || lVar.f1174l == 0) {
            LogRE.w("WaterMarkRenderer", " invalid textureId, normal render fail !!!");
            return -1;
        }
        Ge.h hVar = lVar.f1172j;
        hVar.e();
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("onRender Invalid shader program. shaderProgram:" + this.d);
        }
        MIGL.glBindFramebuffer(lVar.f1167c.a());
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5302h);
        GLES20.glEnableVertexAttribArray(this.f5303i);
        float[] fArr = lVar.f1171i;
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        hVar.c(rect.width(), rect.height());
        hVar.f(rect.width(), rect.height());
        int i10 = lVar.f1174l;
        GLES20.glUniformMatrix4fv(this.e, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5300f, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i10);
        GLES20.glUniform1i(this.f5301g, 0);
        GLES20.glVertexAttribPointer(this.f5302h, 2, 5126, false, 8, (Buffer) this.f5304j);
        GLES20.glVertexAttribPointer(this.f5303i, 2, 5126, false, 8, (Buffer) this.f5305k);
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.glBindFramebuffer(0);
        GLES20.glDisableVertexAttribArray(this.f5302h);
        GLES20.glDisableVertexAttribArray(this.f5303i);
        hVar.d();
        return 0;
    }
}
