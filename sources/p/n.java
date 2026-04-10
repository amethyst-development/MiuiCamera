package p;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import m.p;
import p.AbstractC3123a;
import s.C3285b;
import s.C3287d;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f27362a = new Matrix();
    public final Matrix b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f27363c;
    public final Matrix d;
    public final float[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public AbstractC3123a<PointF, PointF> f27364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public AbstractC3123a<?, PointF> f27365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public AbstractC3123a<z.d, z.d> f27366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public AbstractC3123a<Float, Float> f27367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public AbstractC3123a<Integer, Integer> f27368j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public C3125c f27369k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public C3125c f27370l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public AbstractC3123a<?, Float> f27371m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public AbstractC3123a<?, Float> f27372n;

    public n(s.k kVar) {
        h2.i iVar = kVar.f28085a;
        this.f27364f = iVar == null ? null : iVar.a();
        s.l<PointF, PointF> lVar = kVar.b;
        this.f27365g = lVar == null ? null : lVar.a();
        s.f fVar = kVar.f28086c;
        this.f27366h = fVar == null ? null : fVar.a();
        C3285b c3285b = kVar.d;
        this.f27367i = c3285b == null ? null : c3285b.a();
        C3285b c3285b2 = kVar.f28087f;
        C3125c c3125c = c3285b2 == null ? null : (C3125c) c3285b2.a();
        this.f27369k = c3125c;
        if (c3125c != null) {
            this.b = new Matrix();
            this.f27363c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.f27363c = null;
            this.d = null;
            this.e = null;
        }
        C3285b c3285b3 = kVar.f28088g;
        this.f27370l = c3285b3 == null ? null : (C3125c) c3285b3.a();
        C3287d c3287d = kVar.e;
        if (c3287d != null) {
            this.f27368j = c3287d.a();
        }
        C3285b c3285b4 = kVar.f28089h;
        if (c3285b4 != null) {
            this.f27371m = c3285b4.a();
        } else {
            this.f27371m = null;
        }
        C3285b c3285b5 = kVar.f28090i;
        if (c3285b5 != null) {
            this.f27372n = c3285b5.a();
        } else {
            this.f27372n = null;
        }
    }

    public final void a(u.b bVar) {
        bVar.b(this.f27368j);
        bVar.b(this.f27371m);
        bVar.b(this.f27372n);
        bVar.b(this.f27364f);
        bVar.b(this.f27365g);
        bVar.b(this.f27366h);
        bVar.b(this.f27367i);
        bVar.b(this.f27369k);
        bVar.b(this.f27370l);
    }

    public final void b(AbstractC3123a.InterfaceC0375a interfaceC0375a) {
        AbstractC3123a<Integer, Integer> abstractC3123a = this.f27368j;
        if (abstractC3123a != null) {
            abstractC3123a.a(interfaceC0375a);
        }
        AbstractC3123a<?, Float> abstractC3123a2 = this.f27371m;
        if (abstractC3123a2 != null) {
            abstractC3123a2.a(interfaceC0375a);
        }
        AbstractC3123a<?, Float> abstractC3123a3 = this.f27372n;
        if (abstractC3123a3 != null) {
            abstractC3123a3.a(interfaceC0375a);
        }
        AbstractC3123a<PointF, PointF> abstractC3123a4 = this.f27364f;
        if (abstractC3123a4 != null) {
            abstractC3123a4.a(interfaceC0375a);
        }
        AbstractC3123a<?, PointF> abstractC3123a5 = this.f27365g;
        if (abstractC3123a5 != null) {
            abstractC3123a5.a(interfaceC0375a);
        }
        AbstractC3123a<z.d, z.d> abstractC3123a6 = this.f27366h;
        if (abstractC3123a6 != null) {
            abstractC3123a6.a(interfaceC0375a);
        }
        AbstractC3123a<Float, Float> abstractC3123a7 = this.f27367i;
        if (abstractC3123a7 != null) {
            abstractC3123a7.a(interfaceC0375a);
        }
        C3125c c3125c = this.f27369k;
        if (c3125c != null) {
            c3125c.a(interfaceC0375a);
        }
        C3125c c3125c2 = this.f27370l;
        if (c3125c2 != null) {
            c3125c2.a(interfaceC0375a);
        }
    }

    public final <T> boolean c(T t10, @Nullable z.c<T> cVar) {
        C3125c c3125c;
        C3125c c3125c2;
        AbstractC3123a<?, Float> abstractC3123a;
        AbstractC3123a<?, Float> abstractC3123a2;
        if (t10 == p.f23965a) {
            AbstractC3123a<PointF, PointF> abstractC3123a3 = this.f27364f;
            if (abstractC3123a3 == null) {
                this.f27364f = new o(new PointF(), cVar);
                return true;
            }
            abstractC3123a3.j(cVar);
            return true;
        }
        if (t10 == p.b) {
            AbstractC3123a<?, PointF> abstractC3123a4 = this.f27365g;
            if (abstractC3123a4 == null) {
                this.f27365g = new o(new PointF(), cVar);
                return true;
            }
            abstractC3123a4.j(cVar);
            return true;
        }
        if (t10 == p.f23968g) {
            AbstractC3123a<z.d, z.d> abstractC3123a5 = this.f27366h;
            if (abstractC3123a5 == null) {
                this.f27366h = new o(new z.d(), cVar);
                return true;
            }
            abstractC3123a5.j(cVar);
            return true;
        }
        if (t10 == p.f23969h) {
            AbstractC3123a<Float, Float> abstractC3123a6 = this.f27367i;
            if (abstractC3123a6 == null) {
                this.f27367i = new o(Float.valueOf(0.0f), cVar);
                return true;
            }
            abstractC3123a6.j(cVar);
            return true;
        }
        if (t10 == 3) {
            AbstractC3123a<Integer, Integer> abstractC3123a7 = this.f27368j;
            if (abstractC3123a7 == null) {
                this.f27368j = new o(100, cVar);
                return true;
            }
            abstractC3123a7.j(cVar);
            return true;
        }
        if (t10 == p.f23982u && (abstractC3123a2 = this.f27371m) != null) {
            if (abstractC3123a2 == null) {
                this.f27371m = new o(100, cVar);
                return true;
            }
            abstractC3123a2.j(cVar);
            return true;
        }
        if (t10 == p.f23983v && (abstractC3123a = this.f27372n) != null) {
            if (abstractC3123a == null) {
                this.f27372n = new o(100, cVar);
                return true;
            }
            abstractC3123a.j(cVar);
            return true;
        }
        if (t10 == p.f23970i && (c3125c2 = this.f27369k) != null) {
            if (c3125c2 == null) {
                this.f27369k = new C3125c(Collections.singletonList(new C3731a(Float.valueOf(0.0f))));
            }
            this.f27369k.j(cVar);
            return true;
        }
        if (t10 != p.f23971j || (c3125c = this.f27370l) == null) {
            return false;
        }
        if (c3125c == null) {
            this.f27370l = new C3125c(Collections.singletonList(new C3731a(Float.valueOf(0.0f))));
        }
        this.f27370l.j(cVar);
        return true;
    }

    public final void d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.e[i10] = 0.0f;
        }
    }

    public final Matrix e() {
        Matrix matrix = this.f27362a;
        matrix.reset();
        AbstractC3123a<?, PointF> abstractC3123a = this.f27365g;
        if (abstractC3123a != null) {
            PointF pointFF = abstractC3123a.f();
            float f10 = pointFF.x;
            if (f10 != 0.0f || pointFF.y != 0.0f) {
                matrix.preTranslate(f10, pointFF.y);
            }
        }
        AbstractC3123a<Float, Float> abstractC3123a2 = this.f27367i;
        if (abstractC3123a2 != null) {
            float fFloatValue = abstractC3123a2 instanceof o ? abstractC3123a2.f().floatValue() : ((C3125c) abstractC3123a2).k();
            if (fFloatValue != 0.0f) {
                matrix.preRotate(fFloatValue);
            }
        }
        if (this.f27369k != null) {
            float fCos = this.f27370l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r1.k()) + 90.0f));
            float fSin = this.f27370l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.k()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(this.f27369k.k()));
            d();
            float[] fArr = this.e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f11 = -fSin;
            fArr[3] = f11;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.b;
            matrix2.setValues(fArr);
            d();
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.f27363c;
            matrix3.setValues(fArr);
            d();
            fArr[0] = fCos;
            fArr[1] = f11;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        AbstractC3123a<z.d, z.d> abstractC3123a3 = this.f27366h;
        if (abstractC3123a3 != null) {
            z.d dVarF = abstractC3123a3.f();
            float f12 = dVarF.f30551a;
            if (f12 != 1.0f || dVarF.b != 1.0f) {
                matrix.preScale(f12, dVarF.b);
            }
        }
        AbstractC3123a<PointF, PointF> abstractC3123a4 = this.f27364f;
        if (abstractC3123a4 != null) {
            PointF pointFF2 = abstractC3123a4.f();
            float f13 = pointFF2.x;
            if (f13 != 0.0f || pointFF2.y != 0.0f) {
                matrix.preTranslate(-f13, -pointFF2.y);
            }
        }
        return matrix;
    }

    public final Matrix f(float f10) {
        AbstractC3123a<?, PointF> abstractC3123a = this.f27365g;
        PointF pointFF = abstractC3123a == null ? null : abstractC3123a.f();
        AbstractC3123a<z.d, z.d> abstractC3123a2 = this.f27366h;
        z.d dVarF = abstractC3123a2 == null ? null : abstractC3123a2.f();
        Matrix matrix = this.f27362a;
        matrix.reset();
        if (pointFF != null) {
            matrix.preTranslate(pointFF.x * f10, pointFF.y * f10);
        }
        if (dVarF != null) {
            double d = f10;
            matrix.preScale((float) Math.pow(dVarF.f30551a, d), (float) Math.pow(dVarF.b, d));
        }
        AbstractC3123a<Float, Float> abstractC3123a3 = this.f27367i;
        if (abstractC3123a3 != null) {
            float fFloatValue = abstractC3123a3.f().floatValue();
            AbstractC3123a<PointF, PointF> abstractC3123a4 = this.f27364f;
            PointF pointFF2 = abstractC3123a4 != null ? abstractC3123a4.f() : null;
            matrix.preRotate(fFloatValue * f10, pointFF2 == null ? 0.0f : pointFF2.x, pointFF2 != null ? pointFF2.y : 0.0f);
        }
        return matrix;
    }
}
