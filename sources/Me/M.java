package Me;

import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.GLES20;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class M extends t {
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public FloatBuffer f5337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FloatBuffer f5338o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Fe.h f5340q;
    public int d = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float[] f5339p = {0.0f, 0.0f, 1.0f, 1.0f};

    @Override // Me.t
    public final De.d a() {
        return De.d.f1959j;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) {
        super.b(kVar);
        int iA = ShaderManager.a(13);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(M.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5329f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5330g = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5331h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5332i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        this.f5333j = GLES20.glGetUniformLocation(this.d, "uAlpha");
        this.f5334k = GLES20.glGetUniformLocation(this.d, "uStep");
        this.f5335l = GLES20.glGetUniformLocation(this.d, "uInvertRect");
        this.f5336m = GLES20.glGetUniformLocation(this.d, "uEffectRect");
        if (this.f5337n == null) {
            this.f5337n = Ge.i.b(Ge.i.b);
        }
        if (this.f5338o == null) {
            this.f5338o = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    @WorkerThread
    public final void c(A5.a aVar) {
        this.f5340q = (Fe.h) aVar;
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        MIGL.glDeleteProgram(this.d, "YTiltShiftCircleRenderer");
        this.d = 0;
    }

    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        lVar.f1172j.e();
        lVar.f1172j.b();
        MIGL.glBindFramebuffer(lVar.d.a());
        if (!GLES20.glIsProgram(this.d)) {
            throw new RuntimeException("Invalid shader program. shaderProgram:" + this.d);
        }
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5331h);
        GLES20.glEnableVertexAttribArray(this.f5332i);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        lVar.f1172j.c(rect.width(), rect.height());
        lVar.f1172j.f(rect.width(), rect.height());
        int iC = lVar.f1167c.c();
        Ge.h hVar = lVar.f1172j;
        int iWidth = rect.width();
        int iHeight = rect.height();
        GLES20.glVertexAttribPointer(this.f5331h, 2, 5126, false, 8, (Buffer) this.f5337n);
        GLES20.glVertexAttribPointer(this.f5332i, 2, 5126, false, 8, (Buffer) this.f5338o);
        GLES20.glUniformMatrix4fv(this.e, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5329f, 1, false, hVar.e, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        GLES20.glUniform1i(this.f5330g, 0);
        GLES20.glUniform1f(this.f5333j, hVar.f3138g);
        GLES20.glUniform2f(this.f5334k, 1.0f / iWidth, 1.0f / iHeight);
        GLES20.glUniform1i(this.f5335l, this.f5340q.f2943f);
        int i10 = this.f5336m;
        RectF rectF = this.f5340q.f2942c;
        float[] fArr = this.f5339p;
        if (rectF != null) {
            fArr[0] = rectF.left;
            fArr[1] = rectF.top;
            fArr[2] = rectF.right;
            fArr[3] = rectF.bottom;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = 1.0f;
            fArr[3] = 1.0f;
        }
        GLES20.glUniform4fv(i10, 1, fArr, 0);
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.glBindFramebuffer(0);
        GLES20.glDisableVertexAttribArray(this.f5331h);
        GLES20.glDisableVertexAttribArray(this.f5332i);
        lVar.f1172j.d();
        return lVar.d.c();
    }
}
