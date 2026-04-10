package Me;

import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.GLES20;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.milab.filtersdk.CandySDK;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class D extends t {
    public CandySDK e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FloatBuffer f5290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FloatBuffer f5291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Fe.h f5292h;
    public int d = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J f5293i = new J();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final M f5294j = new M();

    @Override // Me.t
    public final De.d a() {
        return De.d.f1959j;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        if (this.b) {
            LogRE.w("TiltShiftCircleRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        int iA = ShaderManager.a(9);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(D.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        GLES20.glGetUniformLocation(this.d, "sTexture");
        GLES20.glGetAttribLocation(this.d, "aPosition");
        GLES20.glGetAttribLocation(this.d, "aTexCoord");
        GLES20.glGetUniformLocation(this.d, "uAlpha");
        GLES20.glGetUniformLocation(this.d, "uMaskAlpha");
        GLES20.glGetUniformLocation(this.d, "uStep");
        GLES20.glGetUniformLocation(this.d, "uInvertRect");
        GLES20.glGetUniformLocation(this.d, "uEffectRect");
        if (this.f5290f == null) {
            this.f5290f = Ge.i.b(Ge.i.b);
        }
        if (this.f5291g == null) {
            this.f5291g = Ge.i.b(Ge.i.d);
        }
        this.f5293i.b(kVar);
        this.f5294j.b(kVar);
    }

    @Override // Me.t
    @WorkerThread
    public final void c(A5.a aVar) {
        Fe.h hVar = (Fe.h) aVar;
        this.f5292h = hVar;
        J j10 = this.f5293i;
        j10.getClass();
        j10.f5317q = hVar;
        M m4 = this.f5294j;
        m4.getClass();
        m4.f5340q = hVar;
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("TiltShiftCircleRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        this.b = false;
        MIGL.glDeleteProgram(this.d, "TiltShiftCircleRenderer");
        this.d = 0;
        this.f5293i.d();
        this.f5294j.d();
        CandySDK candySDK = this.e;
        if (candySDK != null) {
            candySDK.e();
            this.e = null;
        }
    }

    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        if (this.f5292h == null) {
            LogRE.w("TiltShiftCircleRenderer", "skip render because attribute not ready yet!");
            return lVar.f1167c.c();
        }
        if (this.e == null) {
            CandySDK candySDK = new CandySDK(6);
            this.e = candySDK;
            candySDK.a("TiltCircle;");
        }
        float fWidth = lVar.f1168f.width();
        Rect rect = lVar.f1168f;
        float[] fArr = {0.0f, 0.0f, fWidth, rect.height()};
        CandySDK candySDK2 = this.e;
        Fe.h hVar = this.f5292h;
        StringBuilder sb2 = new StringBuilder("TiltCircle;centerClear=");
        sb2.append(((double) hVar.f2943f) < 0.5d ? 1.0d : 0.0d);
        sb2.append(";left=");
        RectF rectF = hVar.f2942c;
        sb2.append(rectF.left);
        sb2.append(";top=");
        sb2.append(rectF.top);
        sb2.append(";right=");
        sb2.append(rectF.right);
        sb2.append(";bottom=");
        sb2.append(rectF.bottom);
        sb2.append(";maskAlpha=");
        sb2.append(hVar.f2945h);
        sb2.append(";");
        candySDK2.i(sb2.toString());
        this.e.d(lVar.f1172j.e, lVar.f1167c.c(), lVar.d.a(), rect.width(), rect.height(), fArr);
        MIGL.checkGlError("CandySDK");
        return lVar.d.c();
    }
}
