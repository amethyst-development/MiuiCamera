package P0;

import android.opengl.Matrix;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Stack<a> f6489a;
    public float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f6490c;
    public float[] d;
    public float[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f6491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6493h;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float[] f6494a;
        public float[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f6495c;
        public float d;
    }

    public final float[] a() {
        Matrix.multiplyMM(this.f6491f, 0, this.f6490c, 0, this.b, 0);
        float[] fArr = this.f6491f;
        Matrix.multiplyMM(fArr, 0, this.d, 0, fArr, 0);
        return this.f6491f;
    }

    public final void b() {
        Matrix.setIdentityM(this.b, 0);
        Matrix.setIdentityM(this.e, 0);
        Matrix.setIdentityM(this.f6490c, 0);
        Matrix.setIdentityM(this.d, 0);
    }

    public final void c() {
        Stack<a> stack = this.f6489a;
        if (stack.isEmpty()) {
            return;
        }
        a aVarPop = stack.pop();
        if (aVarPop == null) {
            throw new IllegalStateException("matrixObject null");
        }
        this.b = aVarPop.f6494a;
        this.e = aVarPop.b;
        this.f6492g = aVarPop.f6495c;
        this.f6493h = aVarPop.d;
    }

    public final void d() {
        Stack<a> stack = this.f6489a;
        float[] fArr = this.b;
        float[] fArr2 = this.e;
        float f10 = this.f6492g;
        float f11 = this.f6493h;
        a aVar = new a();
        float[] fArr3 = new float[16];
        aVar.f6494a = fArr3;
        float[] fArr4 = new float[16];
        aVar.b = fArr4;
        aVar.f6495c = 1.0f;
        aVar.d = -1.0f;
        System.arraycopy(fArr, 0, fArr3, 0, 16);
        System.arraycopy(fArr2, 0, fArr4, 0, 16);
        aVar.f6495c = f10;
        aVar.d = f11;
        stack.push(aVar);
    }

    public final void e(float f10, float f11, float f12, float f13) {
        if (f10 == 0.0f) {
            return;
        }
        Matrix.rotateM(this.b, 0, f10, f11, f12, f13);
    }

    public final void f(float f10, float f11) {
        Matrix.scaleM(this.b, 0, f10, f11, 1.0f);
    }

    public final void g(float f10, float f11) {
        Matrix.translateM(this.b, 0, f10, f11, 0.0f);
    }

    public final void h(float f10, float f11) {
        Matrix.translateM(this.b, 0, f10, f11, 0.0f);
    }
}
