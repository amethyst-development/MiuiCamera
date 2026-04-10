package Me;

import android.content.Context;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Trace;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class B extends t {
    public Context e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FloatBuffer f5273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FloatBuffer f5274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Fe.g f5275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5276i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5277j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5278k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5280m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5281n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5282o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5283p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5284q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5285r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f5287t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5288u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public De.a f5289v;
    public int d = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f5286s = new int[1];

    @Override // Me.t
    public final De.d a() {
        return De.d.f1954f0;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        int iA = ShaderManager.a(24);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(B.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.f5276i = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5277j = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5282o = GLES20.glGetUniformLocation(this.d, "inputImageTexture");
        this.f5283p = GLES20.glGetUniformLocation(this.d, "inputImageTexture2");
        this.f5284q = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5285r = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        this.f5278k = GLES20.glGetUniformLocation(this.d, "needFlip");
        this.f5279l = GLES20.glGetUniformLocation(this.d, "previewHeight");
        this.f5280m = GLES20.glGetUniformLocation(this.d, "screenHeight");
        this.f5281n = GLES20.glGetUniformLocation(this.d, "offset");
        if (this.f5273f == null) {
            this.f5273f = Ge.i.b(Ge.i.b);
        }
        if (this.f5274g == null) {
            this.f5274g = Ge.i.b(Ge.i.d);
        }
        Be.k kVar2 = this.f5556c;
        Context context = kVar2 == null ? this.e : kVar2.f1142a;
        this.e = context;
        String str = this.f5287t;
        if (str != null) {
            int[] iArr = this.f5286s;
            if (iArr[0] == 0) {
                iArr[0] = U0.b.e(context, str);
            }
        }
        LogRE.w("SoftLightRingRenderer", "start onAttach");
    }

    @Override // Me.t
    @WorkerThread
    public final void c(A5.a aVar) {
        this.f5275h = (Fe.g) aVar;
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.d, "SoftLightRingRenderer");
        int[] iArr = this.f5286s;
        MIGL.glDeleteTexture(iArr[0], "SoftLightRingRenderer");
        this.d = 0;
        iArr[0] = 0;
        this.f5275h = null;
        LogRE.w("SoftLightRingRenderer", "start onDetach");
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        Trace.beginSection("SoftLightRingRenderer::onRender");
        Fe.g gVar = this.f5275h;
        if (gVar == null || gVar.f2940c == null) {
            LogRE.w("SoftLightRingRenderer", "skip render because attribute not ready yet!");
            return -1;
        }
        this.f5288u = lVar.f1168f.height();
        this.f5289v = lVar.f1170h;
        lVar.f1172j.e();
        lVar.f1172j.b();
        MIGL.glBindFramebuffer(lVar.d.a());
        if (!GLES20.glIsProgram(this.d)) {
            return -1;
        }
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5284q);
        GLES20.glEnableVertexAttribArray(this.f5285r);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        lVar.f1172j.c(rect.width(), rect.height());
        lVar.f1172j.f(rect.width(), rect.height());
        int iC = lVar.f1167c.c();
        Ge.h hVar = lVar.f1172j;
        GLES20.glVertexAttribPointer(this.f5284q, 2, 5126, false, 8, (Buffer) this.f5273f);
        GLES20.glVertexAttribPointer(this.f5285r, 2, 5126, false, 8, (Buffer) this.f5274g);
        GLES20.glUniformMatrix4fv(this.f5276i, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5277j, 1, false, hVar.e, 0);
        String str = this.f5275h.f2940c;
        int[] iArr = this.f5286s;
        if (str != null && !str.equals(this.f5287t)) {
            MIGL.glDeleteTexture(iArr[0], "SoftLightRingRenderer");
            String str2 = this.f5275h.f2940c;
            this.f5287t = str2;
            iArr[0] = U0.b.e(this.e, str2);
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        GLES20.glUniform1i(this.f5282o, 0);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glUniform1i(this.f5283p, 2);
        GLES20.glUniform1i(this.f5278k, (!this.f5275h.d || this.f5289v == De.a.b) ? 0 : 1);
        GLES20.glUniform1f(this.f5279l, this.f5275h.f2941f);
        GLES20.glUniform1f(this.f5281n, this.f5275h.e);
        GLES20.glUniform1f(this.f5280m, this.f5288u);
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.glBindFramebuffer(0);
        GLES20.glDisableVertexAttribArray(this.f5284q);
        GLES20.glDisableVertexAttribArray(this.f5285r);
        lVar.f1172j.d();
        Trace.endSection();
        return lVar.d.c();
    }
}
