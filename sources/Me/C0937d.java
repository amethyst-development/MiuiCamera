package Me;

import android.graphics.Color;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Trace;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: Me.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0937d extends t {
    public int d = 0;
    public int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f5402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5409m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public FloatBuffer f5410n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FloatBuffer f5411o;

    @Override // Me.t
    public final De.d a() {
        return De.d.d;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        if (this.b) {
            LogRE.w("ColorRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        int iA = ShaderManager.a(15);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(C0937d.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.f5403g = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5404h = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5405i = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5406j = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5407k = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        this.f5408l = GLES20.glGetUniformLocation(this.d, "uAlpha");
        this.f5409m = GLES20.glGetUniformLocation(this.d, "uPaintColor");
        if (this.f5410n == null) {
            this.f5410n = Ge.i.b(Ge.i.b);
        }
        if (this.f5411o == null) {
            this.f5411o = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("ColorRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        this.b = false;
        MIGL.glDeleteProgram(this.d, "ColorRenderer");
        this.d = 0;
    }

    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        Trace.beginSection("ColorRenderer::onRender");
        lVar.f1172j.e();
        lVar.f1172j.b();
        Ce.b bVar = lVar.d;
        MIGL.glBindFramebuffer(bVar == null ? 0 : bVar.a());
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("Invalid shader program. shaderProgram:" + this.d);
        }
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5406j);
        GLES20.glEnableVertexAttribArray(this.f5407k);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        lVar.f1172j.c(rect.width(), rect.height());
        if (this.f5402f != null) {
            lVar.f1172j.g(r4.left, r4.top);
            lVar.f1172j.f(this.f5402f.width(), this.f5402f.height());
        } else {
            lVar.f1172j.f(rect.width(), rect.height());
        }
        int iC = lVar.f1167c.c();
        Ge.h hVar = lVar.f1172j;
        GLES20.glVertexAttribPointer(this.f5406j, 2, 5126, false, 8, (Buffer) this.f5410n);
        GLES20.glVertexAttribPointer(this.f5407k, 2, 5126, false, 8, (Buffer) this.f5411o);
        GLES20.glUniformMatrix4fv(this.f5403g, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5404h, 1, false, hVar.e, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        GLES20.glUniform1i(this.f5405i, 0);
        GLES20.glUniform1f(this.f5408l, hVar.f3138g);
        GLES20.glUniform4f(this.f5409m, Color.red(this.e) * 0.003921569f, Color.green(this.e) * 0.003921569f, Color.blue(this.e) * 0.003921569f, Color.alpha(this.e) * 0.003921569f);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f5406j);
        GLES20.glDisableVertexAttribArray(this.f5407k);
        lVar.f1172j.d();
        Trace.endSection();
        Ce.b bVar2 = lVar.d;
        if (bVar2 == null) {
            return 0;
        }
        return bVar2.c();
    }
}
