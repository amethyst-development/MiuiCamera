package Ne;

import Be.l;
import De.d;
import Fe.f;
import Le.e;
import Le.h;
import Le.i;
import Le.j;
import Le.k;
import Me.t;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Trace;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends t {
    public h d;
    public k e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f5830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f5831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f5832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f5833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f5834j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f5835k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5837m;

    @Override // Me.t
    public final d a() {
        return d.f1958i;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) {
        if (this.b) {
            LogRE.w("WhiteSoftRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        f fVar = this.f5833i;
        if (fVar == null || !fVar.f2939c) {
            this.d = new h();
            this.e = new k();
            this.f5830f = new e();
            this.f5831g = new i();
            this.f5832h = new j();
            this.f5834j = new int[7];
            this.f5835k = new int[7];
        }
        this.d.c(this.f5834j, this.f5835k);
        this.e.c(this.f5834j, this.f5835k);
        this.f5830f.c(this.f5834j, this.f5835k);
        this.f5831g.c(this.f5834j, this.f5835k);
        this.f5832h.c(this.f5834j, this.f5835k);
    }

    @Override // Me.t
    @WorkerThread
    public final void c(A5.a aVar) {
        this.f5833i = (f) aVar;
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("WhiteSoftRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        this.b = false;
        h hVar = this.d;
        hVar.e();
        hVar.f4964u = null;
        hVar.f4965v = null;
        this.e.e();
        this.f5830f.e();
        this.f5831g.e();
        this.f5832h.e();
        MIGL.glDeleteTextures(this.f5834j, "WhiteSoftRenderer");
        MIGL.glDeleteFramebuffers(this.f5835k, "WhiteSoftRenderer");
        this.d = null;
        this.e = null;
        this.f5831g = null;
        this.f5830f = null;
        this.f5832h = null;
        this.f5834j = null;
        this.f5835k = null;
    }

    @Override // Me.t
    @WorkerThread
    public final int e(l lVar) {
        Trace.beginSection("WhiteSoftRenderer::onRender");
        int i10 = this.f5836l;
        int iWidth = lVar.f1168f.width();
        Rect rect = lVar.f1168f;
        if (i10 != iWidth || this.f5837m != rect.height()) {
            MIGL.glDeleteTextures(this.f5834j, "WhiteSoftRenderer");
            MIGL.glDeleteFramebuffers(this.f5835k, "WhiteSoftRenderer");
            Arrays.fill(this.f5834j, 0);
            Arrays.fill(this.f5835k, 0);
            this.f5836l = rect.width();
            this.f5837m = rect.height();
        }
        lVar.f1172j.e();
        float f10 = this.d.f(lVar);
        MIGL.glBindFramebuffer(lVar.d.a());
        k kVar = this.e;
        kVar.getClass();
        kVar.b(lVar, rect.width(), rect.height());
        int iC = lVar.f1167c.c();
        GLES20.glEnableVertexAttribArray(kVar.e);
        GLES20.glEnableVertexAttribArray(kVar.f4949f);
        GLES20.glVertexAttribPointer(kVar.e, 2, 5126, false, 8, (Buffer) kVar.f4960q);
        GLES20.glVertexAttribPointer(kVar.f4949f, 2, 5126, false, 8, (Buffer) kVar.f4961r);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        GLES20.glUniform1i(kVar.d, 0);
        GLES20.glUniformMatrix4fv(kVar.b, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(kVar.f4948c, 1, false, lVar.f1172j.e, 0);
        GLES20.glUniform1f(kVar.f4954k, f10);
        GLES20.glUniform1f(kVar.f4958o, 0.1f);
        GLES20.glUniform1i(kVar.f4957n, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(kVar.e);
        GLES20.glDisableVertexAttribArray(kVar.f4949f);
        MIGL.glBindFramebuffer(0);
        this.f5830f.f(lVar);
        this.f5831g.g(lVar);
        MIGL.glBindFramebuffer(lVar.d.a());
        j jVar = this.f5832h;
        int i11 = this.f5834j[6];
        jVar.getClass();
        jVar.b(lVar, rect.width(), rect.height());
        GLES20.glEnableVertexAttribArray(jVar.e);
        GLES20.glEnableVertexAttribArray(jVar.f4949f);
        GLES20.glVertexAttribPointer(jVar.e, 2, 5126, false, 8, (Buffer) jVar.f4960q);
        GLES20.glVertexAttribPointer(jVar.f4949f, 2, 5126, false, 8, (Buffer) jVar.f4961r);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, lVar.f1167c.c());
        GLES20.glUniform1i(jVar.d, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, i11);
        GLES20.glUniform1i(jVar.f4959p, 1);
        GLES20.glUniform1f(jVar.f4955l, 0.9f);
        GLES20.glUniform1f(jVar.f4956m, 1.1f);
        GLES20.glUniformMatrix4fv(jVar.b, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(jVar.f4948c, 1, false, lVar.f1172j.e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(jVar.e);
        GLES20.glDisableVertexAttribArray(jVar.f4949f);
        MIGL.glBindFramebuffer(0);
        lVar.f1172j.d();
        Trace.endSection();
        return lVar.d.c();
    }
}
