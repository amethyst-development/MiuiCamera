package Me;

import android.graphics.Color;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Trace;
import androidx.annotation.WorkerThread;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.milab.filtersdk.CandySDK;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class S extends t {
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FloatBuffer f5371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FloatBuffer f5372m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5373n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5374o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5375p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5376q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5377r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5378s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5379t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5380u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CandySDK f5385z;
    public int d = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f5381v = 0.99f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f5382w = 0.01f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f5383x = 13458528;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f5384y = 7189236;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final float f5362A = 8.0f;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final float f5363B = 10.0f;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public float f5364C = 2.0f;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1944Y;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        int iA = ShaderManager.a(8);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(S.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        this.e = GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        this.f5365f = GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        this.f5366g = GLES20.glGetUniformLocation(this.d, "sTexture");
        this.f5367h = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.f5368i = GLES20.glGetAttribLocation(this.d, "aTexCoord");
        this.f5369j = GLES20.glGetUniformLocation(this.d, "uAlpha");
        this.f5370k = GLES20.glGetUniformLocation(this.d, "uStep");
        GLES20.glGetUniformLocation(this.d, "uInvertRect");
        GLES20.glGetUniformLocation(this.d, "uEffectArray");
        this.f5380u = GLES20.glGetUniformLocation(this.d, "uSize");
        this.f5373n = GLES20.glGetUniformLocation(this.d, "uOverExposure");
        this.f5374o = GLES20.glGetUniformLocation(this.d, "uUnderExposure");
        this.f5375p = GLES20.glGetUniformLocation(this.d, "uOverColor");
        this.f5376q = GLES20.glGetUniformLocation(this.d, "uUnderColor");
        this.f5378s = GLES20.glGetUniformLocation(this.d, "uWidth");
        this.f5379t = GLES20.glGetUniformLocation(this.d, "uGap");
        this.f5377r = GLES20.glGetUniformLocation(this.d, "uOffset");
        if (this.f5371l == null) {
            this.f5371l = Ge.i.b(Ge.i.b);
        }
        if (this.f5372m == null) {
            this.f5372m = Ge.i.b(Ge.i.f3143c);
        }
    }

    @Override // Me.t
    public final void c(A5.a aVar) {
        if (aVar instanceof Fe.k) {
            Fe.k kVar = (Fe.k) aVar;
            float f10 = kVar.f2946c;
            if (f10 >= 0.0f) {
                this.f5381v = f10;
            }
            float f11 = kVar.d;
            if (f11 >= 0.0f) {
                this.f5382w = f11;
            }
            Log.d("ZebraRender", "onAttributeUpdate: mOverExposure=" + this.f5381v + ", mUnderExposure=" + this.f5382w, new Object[0]);
        }
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        CandySDK candySDK = this.f5385z;
        if (candySDK != null) {
            candySDK.e();
            this.f5385z = null;
        }
        MIGL.glDeleteProgram(this.d, "ZebraRender");
        this.d = 0;
    }

    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        this.f5364C += 1.0f;
        lVar.f1172j.e();
        if (!GLES20.glIsProgram(this.d)) {
            LogRE.e("ZebraRender", "Invalid shader program. shaderProgram:" + this.d);
            return -1;
        }
        Trace.beginSection("ZebraRender::onRender");
        GLES20.glUseProgram(this.d);
        GLES20.glEnableVertexAttribArray(this.f5367h);
        GLES20.glEnableVertexAttribArray(this.f5368i);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        lVar.f1172j.c(rect.width(), rect.height());
        lVar.f1172j.f(rect.width(), rect.height());
        int i10 = lVar.f1166a.b;
        Ge.h hVar = lVar.f1172j;
        int iWidth = rect.width();
        int iHeight = rect.height();
        float[] fArr = lVar.f1171i;
        GLES20.glVertexAttribPointer(this.f5367h, 2, 5126, false, 8, (Buffer) this.f5371l);
        GLES20.glVertexAttribPointer(this.f5368i, 2, 5126, false, 8, (Buffer) this.f5372m);
        GLES20.glUniformMatrix4fv(this.e, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.f5365f, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f5366g, 0);
        GLES20.glUniform1f(this.f5369j, hVar.f3138g);
        float f10 = iWidth;
        float f11 = iHeight;
        GLES20.glUniform2f(this.f5370k, 1.0f / f10, 1.0f / f11);
        GLES20.glUniform2f(this.f5380u, f10, f11);
        GLES20.glUniform1f(this.f5373n, this.f5381v);
        GLES20.glUniform1f(this.f5374o, this.f5382w);
        int i11 = this.f5375p;
        int i12 = this.f5383x;
        GLES20.glUniform3f(i11, Color.red(i12) / 255.0f, Color.green(i12) / 255.0f, Color.blue(i12) / 255.0f);
        int i13 = this.f5376q;
        int i14 = this.f5384y;
        GLES20.glUniform3f(i13, Color.red(i14) / 255.0f, Color.green(i14) / 255.0f, Color.blue(i14) / 255.0f);
        GLES20.glUniform1f(this.f5378s, this.f5362A);
        GLES20.glUniform1f(this.f5379t, this.f5363B);
        GLES20.glUniform1f(this.f5377r, this.f5364C);
        hVar.f3139h = 1.0f;
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f5367h);
        GLES20.glDisableVertexAttribArray(this.f5368i);
        lVar.f1172j.d();
        Trace.endSection();
        return lVar.d.c();
    }

    @Override // Me.t
    public final void f(Be.l lVar, float[] fArr, int i10, Rect rect) {
        if (this.f5385z == null) {
            CandySDK candySDK = new CandySDK(7);
            this.f5385z = candySDK;
            candySDK.a("Zebra");
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        this.f5385z.i("Zebra;underExposure=" + this.f5382w + ";overExposure=" + this.f5381v + ";withSrc=0.0");
        CandySDK candySDK2 = this.f5385z;
        int i11 = lVar.f1166a.b;
        float[] fArr2 = {(float) rect.left, (float) ((i10 - rect.height()) - rect.top), (float) rect.width(), (float) rect.height()};
        Rect rect2 = lVar.f1168f;
        candySDK2.d(fArr, i11, 0, rect2.width(), rect2.height(), fArr2);
    }
}
