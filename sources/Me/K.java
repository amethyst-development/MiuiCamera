package Me;

import android.graphics.PointF;
import android.graphics.Rect;
import android.opengl.GLES20;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class K extends t {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5321i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5322j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5323k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5324l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5325m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public FloatBuffer f5326n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FloatBuffer f5327o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Fe.h f5328p;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1960k;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) {
        super.b(kVar);
        int iA = ShaderManager.a(12);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(K.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5318f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5319g = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5320h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5321i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        this.f5322j = GLES20.glGetUniformLocation(this.d, "uAlpha");
        this.f5323k = GLES20.glGetUniformLocation(this.d, "uStep");
        this.f5324l = GLES20.glGetUniformLocation(this.d, "uInvertRect");
        this.f5325m = GLES20.glGetUniformLocation(this.d, "uEffectArray");
        if (this.f5326n == null) {
            this.f5326n = Ge.i.b(Ge.i.b);
        }
        if (this.f5327o == null) {
            this.f5327o = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    @WorkerThread
    public final void c(A5.a aVar) {
        this.f5328p = (Fe.h) aVar;
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        MIGL.glDeleteProgram(this.d, "XTiltShiftParallelRenderer");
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
        GLES20.glEnableVertexAttribArray(this.f5320h);
        GLES20.glEnableVertexAttribArray(this.f5321i);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        lVar.f1172j.c(rect.width(), rect.height());
        lVar.f1172j.f(rect.width(), rect.height());
        int iC = lVar.f1167c.c();
        Ge.h hVar = lVar.f1172j;
        int iWidth = rect.width();
        int iHeight = rect.height();
        GLES20.glVertexAttribPointer(this.f5320h, 2, 5126, false, 8, (Buffer) this.f5326n);
        GLES20.glVertexAttribPointer(this.f5321i, 2, 5126, false, 8, (Buffer) this.f5327o);
        GLES20.glUniformMatrix4fv(this.e, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5318f, 1, false, hVar.e, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        GLES20.glUniform1i(this.f5319g, 0);
        GLES20.glUniform1f(this.f5322j, hVar.f3138g);
        GLES20.glUniform2f(this.f5323k, 1.0f / iWidth, 1.0f / iHeight);
        GLES20.glUniform1i(this.f5324l, this.f5328p.f2943f);
        int i10 = this.f5325m;
        Fe.h hVar2 = this.f5328p;
        PointF pointF = hVar2.d;
        float f10 = pointF.x;
        float f11 = pointF.y;
        PointF pointF2 = hVar2.e;
        GLES20.glUniform1fv(i10, 5, new float[]{f10, f11, pointF2.x, pointF2.y, hVar2.f2944g}, 0);
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.glBindFramebuffer(0);
        GLES20.glDisableVertexAttribArray(this.f5320h);
        GLES20.glDisableVertexAttribArray(this.f5321i);
        lVar.f1172j.d();
        return lVar.d.c();
    }
}
