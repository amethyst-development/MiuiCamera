package o;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import m.C2938j;
import p.AbstractC3123a;
import p.C3126d;
import t.C3360c;

/* JADX INFO: renamed from: o.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3072h extends AbstractC3065a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f27001o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f27002p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LongSparseArray<LinearGradient> f27003q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final LongSparseArray<RadialGradient> f27004r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RectF f27005s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final t.f f27006t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f27007u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C3126d f27008v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p.i f27009w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p.i f27010x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public p.o f27011y;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3072h(C2938j c2938j, u.b bVar, t.e eVar) {
        int iOrdinal = eVar.f28391h.ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = eVar.f28392i.ordinal();
        super(c2938j, bVar, cap, iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, eVar.f28393j, eVar.d, eVar.f28390g, eVar.f28394k, eVar.f28395l);
        this.f27003q = new LongSparseArray<>();
        this.f27004r = new LongSparseArray<>();
        this.f27005s = new RectF();
        this.f27001o = eVar.f28387a;
        this.f27006t = eVar.b;
        this.f27002p = eVar.f28396m;
        this.f27007u = (int) (c2938j.b.b() / 32.0f);
        AbstractC3123a<C3360c, C3360c> abstractC3123aA = eVar.f28388c.a();
        this.f27008v = (C3126d) abstractC3123aA;
        abstractC3123aA.a(this);
        bVar.b(abstractC3123aA);
        AbstractC3123a<PointF, PointF> abstractC3123aA2 = eVar.e.a();
        this.f27009w = (p.i) abstractC3123aA2;
        abstractC3123aA2.a(this);
        bVar.b(abstractC3123aA2);
        AbstractC3123a<PointF, PointF> abstractC3123aA3 = eVar.f28389f.a();
        this.f27010x = (p.i) abstractC3123aA3;
        abstractC3123aA3.a(this);
        bVar.b(abstractC3123aA3);
    }

    public final int[] b(int[] iArr) {
        p.o oVar = this.f27011y;
        if (oVar != null) {
            Integer[] numArr = (Integer[]) oVar.f();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: androidx.collection.LongSparseArray<android.graphics.LinearGradient> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // o.AbstractC3065a, o.InterfaceC3068d
    public final void c(Canvas canvas, Matrix matrix, int i10) {
        RadialGradient linearGradient;
        if (this.f27002p) {
            return;
        }
        a(this.f27005s, matrix, false);
        t.f fVar = t.f.f28397a;
        t.f fVar2 = this.f27006t;
        C3126d c3126d = this.f27008v;
        p.i iVar = this.f27010x;
        p.i iVar2 = this.f27009w;
        if (fVar2 == fVar) {
            long jH = h();
            LongSparseArray<LinearGradient> longSparseArray = this.f27003q;
            linearGradient = (LinearGradient) longSparseArray.get(jH);
            if (linearGradient == null) {
                PointF pointFF = iVar2.f();
                PointF pointFF2 = iVar.f();
                C3360c c3360cF = c3126d.f();
                linearGradient = new LinearGradient(pointFF.x, pointFF.y, pointFF2.x, pointFF2.y, b(c3360cF.b), c3360cF.f28381a, Shader.TileMode.CLAMP);
                longSparseArray.put(jH, linearGradient);
            }
        } else {
            long jH2 = h();
            LongSparseArray<RadialGradient> longSparseArray2 = this.f27004r;
            linearGradient = longSparseArray2.get(jH2);
            if (linearGradient == null) {
                PointF pointFF3 = iVar2.f();
                PointF pointFF4 = iVar.f();
                C3360c c3360cF2 = c3126d.f();
                int[] iArrB = b(c3360cF2.b);
                RadialGradient radialGradient = new RadialGradient(pointFF3.x, pointFF3.y, (float) Math.hypot(pointFF4.x - r10, pointFF4.y - r11), iArrB, c3360cF2.f28381a, Shader.TileMode.CLAMP);
                longSparseArray2.put(jH2, radialGradient);
                linearGradient = radialGradient;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        this.f26959i.setShader(linearGradient);
        super.c(canvas, matrix, i10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: java.lang.Integer[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.AbstractC3065a, r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        super.g(t10, cVar);
        if (t10 == m.p.f23987z) {
            u.b bVar = this.f26956f;
            if (cVar == null) {
                p.o oVar = this.f27011y;
                if (oVar != null) {
                    bVar.m(oVar);
                }
                this.f27011y = null;
                return;
            }
            p.o oVar2 = new p.o(null, cVar);
            this.f27011y = oVar2;
            oVar2.a(this);
            bVar.b(this.f27011y);
        }
    }

    @Override // o.InterfaceC3066b
    public final String getName() {
        return this.f27001o;
    }

    public final int h() {
        float f10 = this.f27009w.d;
        float f11 = this.f27007u;
        int iRound = Math.round(f10 * f11);
        int iRound2 = Math.round(this.f27010x.d * f11);
        int iRound3 = Math.round(this.f27008v.d * f11);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }
}
