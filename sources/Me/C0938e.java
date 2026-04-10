package Me;

import A.K0;
import Ge.b;
import V3.c1;
import V3.e1;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.WorkerThread;
import com.android.camera.module.LongExposureModule;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Me.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0938e extends t {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f5412r = {12344};
    public Ge.b d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ge.f f5413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.android.camera.module.video.h f5414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5420m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5421n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5422o;
    public int e = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5423p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a f5424q = new a();

    /* JADX INFO: renamed from: Me.e$a */
    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.android.camera.module.video.h f5425a;
    }

    @Override // Me.t
    public final De.d a() {
        return De.d.f1962m;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        if (this.b) {
            LogRE.w("ComputeRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        this.f5423p = 0;
        this.f5421n = true;
        Ge.b bVar = new Ge.b(kVar.f1142a);
        this.d = bVar;
        bVar.d = this.f5424q;
        bVar.start();
        int iA = ShaderManager.a(1);
        this.e = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(C0938e.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.f5415h = GLES20.glGetUniformLocation(this.e, "uMVPMatrix");
        this.f5416i = GLES20.glGetUniformLocation(this.e, "uSTMatrix");
        this.f5417j = GLES20.glGetUniformLocation(this.e, "sTexture");
        this.f5418k = GLES20.glGetAttribLocation(this.e, "aPosition");
        this.f5419l = GLES20.glGetAttribLocation(this.e, "aTexCoord");
        this.f5420m = GLES20.glGetUniformLocation(this.e, "uAlpha");
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("ComputeRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        LogRE.d("ComputeRenderer", "computeRenderer onDetach");
        this.b = false;
        int i10 = this.e;
        if (i10 != 0) {
            MIGL.glDeleteProgram(i10, "ComputeRenderer");
            this.e = 0;
        }
        Ge.f fVar = this.f5413f;
        if (fVar != null) {
            fVar.d();
            this.f5413f = null;
        }
        Ge.b bVar = this.d;
        if (bVar == null) {
            LogRE.d("ComputeRenderer", "mComputeThread is null");
            return;
        }
        b.HandlerC0043b handlerC0043b = bVar.f3109a;
        if (handlerC0043b != null) {
            handlerC0043b.obtainMessage(32).sendToTarget();
        } else {
            LogRE.d("ComputeRenderThread", "sendQuitMessage fail because mHandler is null");
        }
        this.d = null;
    }

    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        SurfaceTexture surfaceTexture;
        if (this.d == null || this.f5414g == null) {
            return 0;
        }
        MIGL.checkGlError("onRender");
        this.f5414g.getClass();
        AtomicInteger atomicInteger = new AtomicInteger();
        e1.impl().ifPresent(new K0(atomicInteger, 18));
        this.f5422o = atomicInteger.get();
        this.f5414g.getClass();
        Optional<c1> optionalImpl = c1.impl();
        int computeMode = !optionalImpl.isPresent() ? 0 : optionalImpl.get().getComputeMode();
        Ge.b bVar = this.d;
        bVar.f3128x = computeMode;
        int i10 = this.f5422o;
        if (i10 == 0 || i10 == 180) {
            int iWidth = lVar.f1168f.width() / 5;
            int iHeight = lVar.f1168f.height() / 5;
            SurfaceTexture surfaceTexture2 = bVar.b;
            if (surfaceTexture2 != null) {
                surfaceTexture2.setDefaultBufferSize(iWidth, iHeight);
            }
            if (bVar.f3128x == 0) {
                bVar.f3115j = iWidth;
                bVar.f3116k = iHeight;
            } else {
                bVar.f3115j = LongExposureModule.NEXT_UPDATE_DELAY;
                bVar.f3116k = LongExposureModule.NEXT_UPDATE_DELAY;
            }
        } else {
            int iHeight2 = lVar.f1168f.height() / 5;
            int iWidth2 = lVar.f1168f.width() / 5;
            SurfaceTexture surfaceTexture3 = bVar.b;
            if (surfaceTexture3 != null) {
                surfaceTexture3.setDefaultBufferSize(iHeight2, iWidth2);
            }
            if (bVar.f3128x == 0) {
                bVar.f3115j = iHeight2;
                bVar.f3116k = iWidth2;
            } else {
                bVar.f3115j = LongExposureModule.NEXT_UPDATE_DELAY;
                bVar.f3116k = LongExposureModule.NEXT_UPDATE_DELAY;
            }
        }
        if (this.f5421n && (surfaceTexture = this.d.b) != null) {
            Ge.f fVar = this.f5413f;
            if (fVar != null) {
                fVar.d();
                this.f5413f = null;
            }
            this.f5413f = new Ge.f(this.f5556c.f1144f, surfaceTexture, f5412r);
            this.f5421n = false;
        }
        Ge.f fVar2 = this.f5413f;
        if (fVar2 == null) {
            return lVar.f1167c.c();
        }
        fVar2.g();
        int i11 = this.f5423p;
        this.f5423p = i11 + 1;
        if (i11 < 6) {
            return lVar.f1167c.c();
        }
        this.f5423p = 0;
        lVar.f1172j.e();
        lVar.f1172j.b();
        if (!GLES20.glIsProgram(this.e)) {
            throw new RuntimeException("Invalid shader program. shaderProgram:" + this.e);
        }
        GLES20.glUseProgram(this.e);
        GLES20.glEnableVertexAttribArray(this.f5418k);
        GLES20.glEnableVertexAttribArray(this.f5419l);
        int i12 = this.f5422o;
        Rect rect = lVar.f1168f;
        if (i12 == 0 || i12 == 180) {
            GLES20.glViewport(0, 0, rect.width(), rect.height());
            lVar.f1172j.c(rect.width(), rect.height());
            lVar.f1172j.f(rect.width() / 5, rect.height() / 5);
        } else {
            GLES20.glViewport(0, 0, rect.height(), rect.width());
            lVar.f1172j.h(this.f5422o == 90 ? rect.height() / 5 : 0.0f, this.f5422o == 90 ? 0.0f : rect.width() / 5);
            lVar.f1172j.c(rect.height(), rect.width());
            lVar.f1172j.f(rect.height() / 5, rect.width() / 5);
            Ge.h hVar = lVar.f1172j;
            float f10 = this.f5422o == 90 ? 90.0f : -90.0f;
            if (f10 == 0.0f) {
                hVar.getClass();
            } else {
                Matrix.rotateM(hVar.b, 0, f10, 0.0f, 0.0f, 1.0f);
            }
        }
        int iC = lVar.f1167c.c();
        Ge.h hVar2 = lVar.f1172j;
        GLES20.glUniformMatrix4fv(this.f5415h, 1, false, hVar2.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5416i, 1, false, hVar2.e, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iC);
        GLES20.glUniform1i(this.f5417j, 0);
        GLES20.glUniform1f(this.f5420m, hVar2.f3138g);
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.checkGlError("ComputeRender DrawArrays");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDisableVertexAttribArray(this.f5418k);
        GLES20.glDisableVertexAttribArray(this.f5419l);
        lVar.f1172j.d();
        this.f5413f.h();
        return lVar.f1167c.c();
    }
}
