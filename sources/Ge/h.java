package Ge;

import android.opengl.Matrix;
import androidx.annotation.NonNull;
import java.util.Locale;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public final class h {
    public float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f3136c;
    public final float[] d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Stack<a> f3135a = new Stack<>();
    public float[] e = new float[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f3137f = new float[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3138g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3139h = -1.0f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float[] f3140a;
        public float[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3141c;
        public float d;
    }

    public h() {
        float[] fArr = new float[16];
        this.b = fArr;
        float[] fArr2 = new float[16];
        this.f3136c = fArr2;
        float[] fArr3 = new float[16];
        this.d = fArr3;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        Matrix.setIdentityM(this.e, 0);
    }

    public final float[] a() {
        Matrix.multiplyMM(this.f3137f, 0, this.f3136c, 0, this.b, 0);
        float[] fArr = this.f3137f;
        Matrix.multiplyMM(fArr, 0, this.d, 0, fArr, 0);
        return this.f3137f;
    }

    public final void b() {
        Matrix.setIdentityM(this.b, 0);
        Matrix.setIdentityM(this.e, 0);
        Matrix.setIdentityM(this.f3136c, 0);
        Matrix.setIdentityM(this.d, 0);
    }

    public final void c(float f10, float f11) {
        Matrix.orthoM(this.d, 0, 0.0f, f10, 0.0f, f11, -1.0f, 1.0f);
    }

    public final void d() {
        Stack<a> stack = this.f3135a;
        if (stack.isEmpty()) {
            return;
        }
        a aVarPop = stack.pop();
        if (aVarPop == null) {
            throw new IllegalStateException("matrixObject null");
        }
        this.b = aVarPop.f3140a;
        this.e = aVarPop.b;
        this.f3138g = aVarPop.f3141c;
        this.f3139h = aVarPop.d;
    }

    public final void e() {
        Stack<a> stack = this.f3135a;
        float[] fArr = this.b;
        float[] fArr2 = this.e;
        float f10 = this.f3138g;
        float f11 = this.f3139h;
        a aVar = new a();
        float[] fArr3 = new float[16];
        aVar.f3140a = fArr3;
        float[] fArr4 = new float[16];
        aVar.b = fArr4;
        aVar.f3141c = 1.0f;
        aVar.d = -1.0f;
        System.arraycopy(fArr, 0, fArr3, 0, 16);
        System.arraycopy(fArr2, 0, fArr4, 0, 16);
        aVar.f3141c = f10;
        aVar.d = f11;
        stack.push(aVar);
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

    @NonNull
    public final String toString() {
        float[] fArrA = a();
        int i10 = i.f3142a;
        int length = fArrA.length;
        StringBuilder sb2 = new StringBuilder("[");
        for (int i11 = 0; i11 < length; i11++) {
            sb2.append(String.format(Locale.ENGLISH, "%f", Float.valueOf(fArrA[i11])));
            if (i11 != length - 1) {
                sb2.append(" ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
