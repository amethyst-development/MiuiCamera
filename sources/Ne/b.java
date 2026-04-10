package Ne;

import Be.k;
import Be.l;
import Le.d;
import Le.f;
import Le.g;
import Le.h;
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
public final class b extends t {
    public h d;
    public g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f5823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f5824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Fe.f f5825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f5826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f5827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5828k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5829l;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1955g;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(k kVar) {
        if (this.b) {
            LogRE.w("SoftFocusRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        Fe.f fVar = this.f5825h;
        if (fVar == null || !fVar.f2939c) {
            this.d = new h();
            this.e = new g();
            this.f5823f = new d();
            this.f5824g = new f();
            this.f5826i = new int[4];
            this.f5827j = new int[4];
        }
        this.d.c(this.f5826i, this.f5827j);
        this.e.c(this.f5826i, this.f5827j);
        this.f5823f.c(this.f5826i, this.f5827j);
        this.f5824g.c(this.f5826i, this.f5827j);
    }

    @Override // Me.t
    @WorkerThread
    public final void c(A5.a aVar) {
        this.f5825h = (Fe.f) aVar;
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("SoftFocusRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        this.b = false;
        h hVar = this.d;
        hVar.e();
        hVar.f4964u = null;
        hVar.f4965v = null;
        this.e.e();
        this.f5823f.e();
        this.f5824g.e();
        MIGL.glDeleteTextures(this.f5826i, "SoftFocusRenderer");
        MIGL.glDeleteFramebuffers(this.f5827j, "SoftFocusRenderer");
        this.d = null;
        this.e = null;
        this.f5823f = null;
        this.f5824g = null;
        this.f5826i = null;
        this.f5827j = null;
    }

    @Override // Me.t
    @WorkerThread
    public final int e(l lVar) {
        Trace.beginSection("SoftFocusRenderer::onRender");
        int i10 = this.f5828k;
        int iWidth = lVar.f1168f.width();
        Rect rect = lVar.f1168f;
        if (i10 != iWidth || this.f5829l != rect.height()) {
            MIGL.glDeleteTextures(this.f5826i, "SoftFocusRenderer");
            MIGL.glDeleteFramebuffers(this.f5827j, "SoftFocusRenderer");
            Arrays.fill(this.f5826i, 0);
            Arrays.fill(this.f5827j, 0);
            this.f5828k = rect.width();
            this.f5829l = rect.height();
        }
        lVar.f1172j.e();
        float f10 = this.d.f(lVar);
        MIGL.glBindFramebuffer(lVar.d.a());
        g gVar = this.e;
        gVar.getClass();
        gVar.b(lVar, rect.width(), rect.height());
        int iC = lVar.f1167c.c();
        GLES20.glEnableVertexAttribArray(gVar.e);
        GLES20.glEnableVertexAttribArray(gVar.f4949f);
        GLES20.glVertexAttribPointer(gVar.e, 2, 5126, false, 8, (Buffer) gVar.f4960q);
        GLES20.glVertexAttribPointer(gVar.f4949f, 2, 5126, false, 8, (Buffer) gVar.f4961r);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        GLES20.glUniform1i(gVar.d, 0);
        GLES20.glUniformMatrix4fv(gVar.b, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(gVar.f4948c, 1, false, lVar.f1172j.e, 0);
        GLES20.glUniform1f(gVar.f4954k, f10);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(gVar.e);
        GLES20.glDisableVertexAttribArray(gVar.f4949f);
        MIGL.glBindFramebuffer(0);
        d dVar = this.f5823f;
        dVar.getClass();
        dVar.f(lVar, 0.5f, rect.width() / 2, rect.height() / 2, 1, lVar.d.c());
        dVar.f(lVar, 0.25f, rect.width() / 4, rect.height() / 4, 2, dVar.f4962s[1]);
        dVar.f(lVar, 0.125f, rect.width() / 8, rect.height() / 8, 3, dVar.f4962s[2]);
        dVar.f(lVar, 0.25f, rect.width() / 4, rect.height() / 4, 2, dVar.f4962s[3]);
        dVar.f(lVar, 0.5f, rect.width() / 2, rect.height() / 2, 1, dVar.f4962s[2]);
        MIGL.glBindFramebuffer(lVar.d.a());
        f fVar = this.f5824g;
        int i11 = this.f5826i[1];
        fVar.getClass();
        fVar.b(lVar, rect.width(), rect.height());
        GLES20.glEnableVertexAttribArray(fVar.e);
        GLES20.glEnableVertexAttribArray(fVar.f4949f);
        GLES20.glVertexAttribPointer(fVar.e, 2, 5126, false, 8, (Buffer) fVar.f4960q);
        GLES20.glVertexAttribPointer(fVar.f4949f, 2, 5126, false, 8, (Buffer) fVar.f4961r);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, lVar.f1167c.c());
        GLES20.glUniform1i(fVar.d, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, i11);
        GLES20.glUniform1i(fVar.f4959p, 1);
        GLES20.glUniformMatrix4fv(fVar.b, 1, false, lVar.f1172j.a(), 0);
        GLES20.glUniformMatrix4fv(fVar.f4948c, 1, false, lVar.f1172j.e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(fVar.e);
        GLES20.glDisableVertexAttribArray(fVar.f4949f);
        MIGL.glBindFramebuffer(0);
        lVar.f1172j.d();
        Trace.endSection();
        return lVar.d.c();
    }
}
