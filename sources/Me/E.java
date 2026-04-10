package Me;

import android.graphics.PointF;
import android.graphics.Rect;
import android.opengl.GLES20;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.milab.filtersdk.CandySDK;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class E extends t {
    public int d = 0;
    public CandySDK e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FloatBuffer f5295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FloatBuffer f5296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Fe.h f5297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K f5298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final N f5299j;

    public E() {
        K k10 = new K();
        k10.d = 0;
        this.f5298i = k10;
        N n5 = new N();
        n5.d = 0;
        this.f5299j = n5;
    }

    @Override // Me.t
    public final De.d a() {
        return De.d.f1960k;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        if (this.b) {
            LogRE.w("TiltShiftParallelRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        int iA = ShaderManager.a(10);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(E.class, ": mProgram = 0"));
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
        GLES20.glGetUniformLocation(this.d, "uEffectArray");
        if (this.f5295f == null) {
            this.f5295f = Ge.i.b(Ge.i.b);
        }
        if (this.f5296g == null) {
            this.f5296g = Ge.i.b(Ge.i.d);
        }
        this.f5298i.b(kVar);
        this.f5299j.b(kVar);
    }

    @Override // Me.t
    @WorkerThread
    public final void c(A5.a aVar) {
        Fe.h hVar = (Fe.h) aVar;
        this.f5297h = hVar;
        K k10 = this.f5298i;
        k10.getClass();
        k10.f5328p = hVar;
        N n5 = this.f5299j;
        n5.getClass();
        n5.f5351p = hVar;
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("TiltShiftParallelRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        this.b = false;
        MIGL.glDeleteProgram(this.d, "TiltShiftParallelRenderer");
        this.d = 0;
        this.f5298i.d();
        this.f5299j.d();
        CandySDK candySDK = this.e;
        if (candySDK != null) {
            candySDK.e();
            this.e = null;
        }
    }

    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        if (this.f5297h == null) {
            LogRE.w("TiltShiftParallelRenderer", "skip render because attribute not ready yet!");
            return lVar.f1167c.c();
        }
        if (this.e == null) {
            CandySDK candySDK = new CandySDK(6);
            this.e = candySDK;
            candySDK.a("TiltParallel;");
        }
        float fWidth = lVar.f1168f.width();
        Rect rect = lVar.f1168f;
        float[] fArr = {0.0f, 0.0f, fWidth, rect.height()};
        CandySDK candySDK2 = this.e;
        Fe.h hVar = this.f5297h;
        StringBuilder sb2 = new StringBuilder("TiltParallel;centerClear=");
        sb2.append(((double) hVar.f2943f) < 0.5d ? 1.0d : 0.0d);
        sb2.append(";start_x=");
        PointF pointF = hVar.d;
        sb2.append(pointF.x);
        sb2.append(";start_y=");
        sb2.append(pointF.y);
        sb2.append(";end_x=");
        PointF pointF2 = hVar.e;
        sb2.append(pointF2.x);
        sb2.append(";end_y=");
        sb2.append(pointF2.y);
        sb2.append(";effect_width=");
        sb2.append(hVar.f2944g);
        sb2.append(";maskAlpha=");
        sb2.append(hVar.f2945h);
        sb2.append(";");
        candySDK2.i(sb2.toString());
        this.e.d(lVar.f1172j.e, lVar.f1167c.c(), lVar.d.a(), rect.width(), rect.height(), fArr);
        MIGL.checkGlError("CandySDK");
        return lVar.d.c();
    }
}
