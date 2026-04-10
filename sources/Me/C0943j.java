package Me;

import android.graphics.Color;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Trace;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.milab.filtersdk.CandySDK;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: Me.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0943j extends t {
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5480k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FloatBuffer f5481l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FloatBuffer f5482m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5484o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5486q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CandySDK f5487r;
    public int d = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f5483n = 1.3f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5485p = 62720;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1945Z;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        int iA = ShaderManager.a(5);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(C0943j.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5475f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5476g = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5477h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5478i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        this.f5479j = GLES20.glGetUniformLocation(this.d, "uAlpha");
        this.f5480k = GLES20.glGetUniformLocation(this.d, "uStep");
        GLES20.glGetUniformLocation(this.d, "uInvertRect");
        GLES20.glGetUniformLocation(this.d, "uEffectArray");
        this.f5484o = GLES20.glGetUniformLocation(this.d, "uThreshold");
        this.f5486q = GLES20.glGetUniformLocation(this.d, "uPeakColor");
        if (this.f5481l == null) {
            this.f5481l = Ge.i.b(Ge.i.b);
        }
        if (this.f5482m == null) {
            this.f5482m = Ge.i.b(Ge.i.f3143c);
        }
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        CandySDK candySDK = this.f5487r;
        if (candySDK != null) {
            candySDK.e();
            this.f5487r = null;
        }
        MIGL.glDeleteProgram(this.d, "FocusPeakingRender");
        this.d = 0;
    }

    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        lVar.f1172j.e();
        if (!GLES20.glIsProgram(this.d)) {
            LogRE.e("FocusPeakingRender", "Invalid shader program. shaderProgram:" + this.d);
            return -1;
        }
        Trace.beginSection("FocusPeakingRender::onRender");
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5477h);
        GLES20.glEnableVertexAttribArray(this.f5478i);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        lVar.f1172j.c(rect.width(), rect.height());
        lVar.f1172j.f(rect.width(), rect.height());
        int i10 = lVar.f1166a.b;
        Ge.h hVar = lVar.f1172j;
        int iWidth = rect.width();
        int iHeight = rect.height();
        float[] fArr = lVar.f1171i;
        GLES20.glVertexAttribPointer(this.f5477h, 2, 5126, false, 8, (Buffer) this.f5481l);
        GLES20.glVertexAttribPointer(this.f5478i, 2, 5126, false, 8, (Buffer) this.f5482m);
        GLES20.glUniformMatrix4fv(this.e, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5475f, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f5476g, 0);
        GLES20.glUniform1f(this.f5479j, hVar.f3138g);
        GLES20.glUniform2f(this.f5480k, 1.0f / iWidth, 1.0f / iHeight);
        GLES20.glUniform1f(this.f5484o, this.f5483n);
        int i11 = this.f5486q;
        int i12 = this.f5485p;
        GLES20.glUniform3f(i11, Color.red(i12) / 255.0f, Color.green(i12) / 255.0f, Color.blue(i12) / 255.0f);
        hVar.f3139h = 1.0f;
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f5477h);
        GLES20.glDisableVertexAttribArray(this.f5478i);
        lVar.f1172j.d();
        Trace.endSection();
        return lVar.d.c();
    }

    @Override // Me.t
    public final void f(Be.l lVar, float[] fArr, int i10, Rect rect) {
        if (this.f5487r == null) {
            CandySDK candySDK = new CandySDK(7);
            this.f5487r = candySDK;
            candySDK.a("FocusPeaking");
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        this.f5487r.i("FocusPeaking;withSrc=0.0");
        Rect rect2 = lVar.f1168f;
        this.f5487r.d(fArr, lVar.f1166a.b, 0, rect2.width(), rect2.height(), new float[]{rect.left, (i10 - rect.height()) - rect.top, rect.width(), rect.height()});
    }
}
