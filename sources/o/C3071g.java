package o;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.List;
import m.C2931c;
import m.C2938j;
import n.C2991a;
import p.AbstractC3123a;
import p.C3126d;
import p.C3127e;
import r.C3203e;
import t.C3360c;

/* JADX INFO: renamed from: o.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3071g implements InterfaceC3068d, AbstractC3123a.InterfaceC0375a, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f26986a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u.b f26987c;
    public final LongSparseArray<LinearGradient> d = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> e = new LongSparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f26988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2991a f26989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f26990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f26991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t.f f26992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3126d f26993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C3127e f26994l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p.i f26995m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p.i f26996n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public p.o f26997o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public p.o f26998p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C2938j f26999q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f27000r;

    public C3071g(C2938j c2938j, u.b bVar, t.d dVar) {
        Path path = new Path();
        this.f26988f = path;
        this.f26989g = new C2991a(1);
        this.f26990h = new RectF();
        this.f26991i = new ArrayList();
        this.f26987c = bVar;
        this.f26986a = dVar.f28385g;
        this.b = dVar.f28386h;
        this.f26999q = c2938j;
        this.f26992j = dVar.f28382a;
        path.setFillType(dVar.b);
        this.f27000r = (int) (c2938j.b.b() / 32.0f);
        AbstractC3123a<C3360c, C3360c> abstractC3123aA = dVar.f28383c.a();
        this.f26993k = (C3126d) abstractC3123aA;
        abstractC3123aA.a(this);
        bVar.b(abstractC3123aA);
        AbstractC3123a<Integer, Integer> abstractC3123aA2 = dVar.d.a();
        this.f26994l = (C3127e) abstractC3123aA2;
        abstractC3123aA2.a(this);
        bVar.b(abstractC3123aA2);
        AbstractC3123a<PointF, PointF> abstractC3123aA3 = dVar.e.a();
        this.f26995m = (p.i) abstractC3123aA3;
        abstractC3123aA3.a(this);
        bVar.b(abstractC3123aA3);
        AbstractC3123a<PointF, PointF> abstractC3123aA4 = dVar.f28384f.a();
        this.f26996n = (p.i) abstractC3123aA4;
        abstractC3123aA4.a(this);
        bVar.b(abstractC3123aA4);
    }

    @Override // o.InterfaceC3068d
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        Path path = this.f26988f;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f26991i;
            if (i10 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((l) arrayList.get(i10)).getPath(), matrix);
                i10++;
            }
        }
    }

    public final int[] b(int[] iArr) {
        p.o oVar = this.f26998p;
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

    /* JADX DEBUG: Multi-variable search result rejected for r9v1, resolved type: androidx.collection.LongSparseArray<android.graphics.LinearGradient> */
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
    @Override // o.InterfaceC3068d
    public final void c(Canvas canvas, Matrix matrix, int i10) {
        RadialGradient linearGradient;
        if (this.b) {
            return;
        }
        Path path = this.f26988f;
        path.reset();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f26991i;
            if (i11 >= arrayList.size()) {
                break;
            }
            path.addPath(((l) arrayList.get(i11)).getPath(), matrix);
            i11++;
        }
        path.computeBounds(this.f26990h, false);
        t.f fVar = t.f.f28397a;
        t.f fVar2 = this.f26992j;
        C3126d c3126d = this.f26993k;
        p.i iVar = this.f26996n;
        p.i iVar2 = this.f26995m;
        if (fVar2 == fVar) {
            long jH = h();
            LongSparseArray<LinearGradient> longSparseArray = this.d;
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
            LongSparseArray<RadialGradient> longSparseArray2 = this.e;
            linearGradient = longSparseArray2.get(jH2);
            if (linearGradient == null) {
                PointF pointFF3 = iVar2.f();
                PointF pointFF4 = iVar.f();
                C3360c c3360cF2 = c3126d.f();
                int[] iArrB = b(c3360cF2.b);
                float f10 = pointFF3.x;
                float f11 = pointFF3.y;
                float fHypot = (float) Math.hypot(pointFF4.x - f10, pointFF4.y - f11);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                RadialGradient radialGradient = new RadialGradient(f10, f11, fHypot, iArrB, c3360cF2.f28381a, Shader.TileMode.CLAMP);
                longSparseArray2.put(jH2, radialGradient);
                linearGradient = radialGradient;
            }
        }
        linearGradient.setLocalMatrix(matrix);
        C2991a c2991a = this.f26989g;
        c2991a.setShader(linearGradient);
        p.o oVar = this.f26997o;
        if (oVar != null) {
            c2991a.setColorFilter((ColorFilter) oVar.f());
        }
        PointF pointF = y.f.f30219a;
        c2991a.setAlpha(Math.max(0, Math.min(255, (int) ((((i10 / 255.0f) * this.f26994l.f().intValue()) / 100.0f) * 255.0f))));
        canvas.drawPath(path, c2991a);
        C2931c.a();
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        this.f26999q.invalidateSelf();
    }

    @Override // o.InterfaceC3066b
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            InterfaceC3066b interfaceC3066b = list2.get(i10);
            if (interfaceC3066b instanceof l) {
                this.f26991i.add((l) interfaceC3066b);
            }
        }
    }

    @Override // r.InterfaceC3204f
    public final void f(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
        y.f.e(c3203e, i10, arrayList, c3203e2, this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: java.lang.Integer[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        PointF pointF = m.p.f23965a;
        if (t10 == 4) {
            this.f26994l.j(cVar);
            return;
        }
        ColorFilter colorFilter = m.p.f23986y;
        u.b bVar = this.f26987c;
        if (t10 == colorFilter) {
            if (cVar == null) {
                this.f26997o = null;
                return;
            }
            p.o oVar = new p.o(null, cVar);
            this.f26997o = oVar;
            oVar.a(this);
            bVar.b(this.f26997o);
            return;
        }
        if (t10 == m.p.f23987z) {
            if (cVar == null) {
                p.o oVar2 = this.f26998p;
                if (oVar2 != null) {
                    bVar.m(oVar2);
                }
                this.f26998p = null;
                return;
            }
            p.o oVar3 = new p.o(null, cVar);
            this.f26998p = oVar3;
            oVar3.a(this);
            bVar.b(this.f26998p);
        }
    }

    @Override // o.InterfaceC3066b
    public final String getName() {
        return this.f26986a;
    }

    public final int h() {
        float f10 = this.f26995m.d;
        float f11 = this.f27000r;
        int iRound = Math.round(f10 * f11);
        int iRound2 = Math.round(this.f26996n.d * f11);
        int iRound3 = Math.round(this.f26993k.d * f11);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }
}
