package Me;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Trace;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: Me.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C0935b extends t {
    public int d = 0;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5398j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5399k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FloatBuffer f5400l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FloatBuffer f5401m;

    @Override // Me.t
    public De.d a() {
        return De.d.f1946a;
    }

    @Override // Me.t
    @WorkerThread
    public void b(Be.k kVar) throws Throwable {
        if (this.b) {
            LogRE.w("BaseBlurEffectRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        int iA = ShaderManager.a(6);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(getClass() + ": mProgram = 0");
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5394f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5395g = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5396h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5397i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        this.f5398j = GLES20.glGetUniformLocation(this.d, "uAlpha");
        this.f5399k = GLES20.glGetUniformLocation(this.d, "uStep");
        if (this.f5400l == null) {
            this.f5400l = Ge.i.b(Ge.i.b);
        }
        if (this.f5401m == null) {
            this.f5401m = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    @WorkerThread
    public void d() {
        if (!this.b) {
            LogRE.w("BaseBlurEffectRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        this.b = false;
        MIGL.glDeleteProgram(this.d, "BaseBlurEffectRenderer");
        this.d = 0;
    }

    @Override // Me.t
    @SuppressLint({"ClassSimpleName"})
    @WorkerThread
    public final int e(Be.l lVar) {
        Trace.beginSection(getClass().getSimpleName().concat("::onRender"));
        lVar.f1172j.e();
        lVar.f1172j.b();
        MIGL.glBindFramebuffer(lVar.d.a());
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("Invalid shader program. shaderProgram:" + this.d);
        }
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5396h);
        GLES20.glEnableVertexAttribArray(this.f5397i);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        lVar.f1172j.c(rect.width(), rect.height());
        lVar.f1172j.f(rect.width(), rect.height());
        g(lVar.f1167c.c(), lVar.f1172j, rect.width(), rect.height());
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.glBindFramebuffer(0);
        GLES20.glDisableVertexAttribArray(this.f5396h);
        GLES20.glDisableVertexAttribArray(this.f5397i);
        lVar.f1172j.d();
        Trace.endSection();
        return lVar.d.c();
    }

    public void g(int i10, Ge.h hVar, int i11, int i12) {
        GLES20.glVertexAttribPointer(this.f5396h, 2, 5126, false, 8, (Buffer) this.f5400l);
        GLES20.glVertexAttribPointer(this.f5397i, 2, 5126, false, 8, (Buffer) this.f5401m);
        GLES20.glUniformMatrix4fv(this.e, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5394f, 1, false, hVar.e, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i10);
        GLES20.glUniform1i(this.f5395g, 0);
        GLES20.glUniform1f(this.f5398j, hVar.f3138g);
    }
}
