package Oe;

import We.s;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.opengl.Matrix;
import android.view.Surface;
import com.xiaomi.renderengine.log.LogRE;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6263a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SurfaceTexture f6264c;
    public final float[] d;
    public final PointF e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PointF f6265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f6267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile long f6268i;

    public a(Object obj) {
        this.f6263a = obj;
        Object obj2 = new Object();
        this.f6264c = new SurfaceTexture(0);
        this.d = new float[16];
        this.e = new PointF(1.0f, 1.0f);
        this.f6265f = new PointF(0.0f, 0.0f);
        this.f6267h = new b(obj2);
        this.f6268i = System.currentTimeMillis();
    }

    public final Surface a() {
        SurfaceTexture surfaceTexture = this.f6264c;
        LogRE.d("SurfaceTextureWrapper", "createSurface: surfaceTexture = " + surfaceTexture);
        return new Surface(surfaceTexture);
    }

    public final void b(float[] transformMatrix) {
        l.f(transformMatrix, "transformMatrix");
        synchronized (this.f6263a) {
            this.f6264c.getTransformMatrix(transformMatrix);
            s sVar = s.f9920a;
        }
    }

    public final boolean c() {
        return this.f6267h.b != 0;
    }

    public final void d(int i10, int i11) {
        this.f6264c.setDefaultBufferSize(i10, i11);
        LogRE.d("SurfaceTextureWrapper", "setDefaultBufferSize:" + i10 + "x" + i11);
    }

    public final boolean e() {
        return this.f6267h.b == 0;
    }

    public final void f() {
        synchronized (this.f6263a) {
            this.f6264c.updateTexImage();
            s sVar = s.f9920a;
        }
        this.f6264c.getTransformMatrix(this.d);
        PointF pointF = this.e;
        if (pointF.x == 1.0f && pointF.y == 1.0f && this.f6266g == 0) {
            return;
        }
        PointF pointF2 = this.f6265f;
        float f10 = pointF2.x;
        float[] fArr = this.d;
        if (f10 != 0.0f || pointF2.y != 0.0f) {
            Matrix.translateM(fArr, 0, f10, pointF2.y, 0.0f);
        }
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        int i10 = this.f6266g;
        if (i10 != 0) {
            Matrix.rotateM(this.d, 0, i10, 0.0f, 0.0f, 1.0f);
        }
        float f11 = pointF.x;
        if (f11 != 1.0f || pointF.y != 1.0f) {
            Matrix.scaleM(fArr, 0, f11, pointF.y, 1.0f);
        }
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }

    public final String toString() {
        return this.f6264c.toString();
    }
}
