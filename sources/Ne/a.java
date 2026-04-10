package Ne;

import Be.k;
import Be.l;
import De.d;
import Fe.f;
import Le.e;
import Le.h;
import Le.i;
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
public final class a extends t {
    public h d;
    public Le.c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f5815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f5816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Le.b f5817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f5818i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f5819j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f5820k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5821l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5822m;

    @Override // Me.t
    public final d a() {
        return d.f1957h;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(k kVar) {
        if (this.b) {
            LogRE.w("BlackSoftRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        f fVar = this.f5818i;
        if (fVar == null || !fVar.f2939c) {
            this.d = new h();
            this.e = new Le.c();
            this.f5815f = new e();
            this.f5816g = new i();
            this.f5817h = new Le.b();
            this.f5819j = new int[7];
            this.f5820k = new int[7];
        }
        this.d.c(this.f5819j, this.f5820k);
        this.e.c(this.f5819j, this.f5820k);
        this.f5815f.c(this.f5819j, this.f5820k);
        this.f5816g.c(this.f5819j, this.f5820k);
        this.f5817h.c(this.f5819j, this.f5820k);
    }

    @Override // Me.t
    @WorkerThread
    public final void c(A5.a aVar) {
        this.f5818i = (f) aVar;
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("BlackSoftRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        this.b = false;
        h hVar = this.d;
        hVar.e();
        hVar.f4964u = null;
        hVar.f4965v = null;
        this.e.e();
        this.f5815f.e();
        this.f5816g.e();
        this.f5817h.e();
        MIGL.glDeleteTextures(this.f5819j, "BlackSoftRenderer");
        MIGL.glDeleteFramebuffers(this.f5820k, "BlackSoftRenderer");
        this.d = null;
        this.e = null;
        this.f5816g = null;
        this.f5815f = null;
        this.f5817h = null;
        this.f5819j = null;
        this.f5820k = null;
    }

    @Override // Me.t
    @WorkerThread
    public final int e(l lVar) {
        Trace.beginSection("BlackSoftRenderer::onRender");
        int i10 = this.f5821l;
        int iWidth = lVar.f1168f.width();
        Rect rect = lVar.f1168f;
        if (i10 != iWidth || this.f5822m != rect.height()) {
            MIGL.glDeleteTextures(this.f5819j, "BlackSoftRenderer");
            MIGL.glDeleteFramebuffers(this.f5820k, "BlackSoftRenderer");
            Arrays.fill(this.f5819j, 0);
            Arrays.fill(this.f5820k, 0);
            this.f5821l = rect.width();
            this.f5822m = rect.height();
        }
        lVar.f1172j.e();
        float f10 = this.d.f(lVar);
        MIGL.glBindFramebuffer(lVar.d.a());
        Le.c cVar = this.e;
        cVar.getClass();
        cVar.b(lVar, rect.width(), rect.height());
        int iC = lVar.f1167c.c();
        GLES20.glEnableVertexAttribArray(cVar.e);
        GLES20.glEnableVertexAttribArray(cVar.f4949f);
        GLES20.glVertexAttribPointer(cVar.e, 2, 5126, false, 8, (Buffer) cVar.f4960q);
        GLES20.glVertexAttribPointer(cVar.f4949f, 2, 5126, false, 8, (Buffer) cVar.f4961r);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        GLES20.glUniform1i(cVar.d, 0);
        GLES20.glUniformMatrix4fv(cVar.b, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(cVar.f4948c, 1, false, lVar.f1172j.e, 0);
        GLES20.glUniform1f(cVar.f4954k, f10);
        GLES20.glUniform1f(cVar.f4958o, 0.5f);
        GLES20.glUniform1i(cVar.f4957n, 1);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(cVar.e);
        GLES20.glDisableVertexAttribArray(cVar.f4949f);
        MIGL.glBindFramebuffer(0);
        this.f5815f.f(lVar);
        this.f5816g.g(lVar);
        MIGL.glBindFramebuffer(lVar.d.a());
        Le.b bVar = this.f5817h;
        int i11 = this.f5819j[6];
        bVar.getClass();
        bVar.b(lVar, rect.width(), rect.height());
        GLES20.glEnableVertexAttribArray(bVar.e);
        GLES20.glEnableVertexAttribArray(bVar.f4949f);
        GLES20.glVertexAttribPointer(bVar.e, 2, 5126, false, 8, (Buffer) bVar.f4960q);
        GLES20.glVertexAttribPointer(bVar.f4949f, 2, 5126, false, 8, (Buffer) bVar.f4961r);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, lVar.f1167c.c());
        GLES20.glUniform1i(bVar.d, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, i11);
        GLES20.glUniform1i(bVar.f4959p, 1);
        GLES20.glUniform1f(bVar.f4955l, 0.2f);
        GLES20.glUniform1f(bVar.f4956m, 2.0f);
        GLES20.glUniformMatrix4fv(bVar.b, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(bVar.f4948c, 1, false, lVar.f1172j.e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(bVar.e);
        GLES20.glDisableVertexAttribArray(bVar.f4949f);
        MIGL.glBindFramebuffer(0);
        lVar.f1172j.d();
        Trace.endSection();
        return lVar.d.c();
    }
}
