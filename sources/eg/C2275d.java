package eg;

import Bf.Z;
import We.j;
import Xe.m;
import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import qg.c;
import rg.AbstractC3250C;
import rg.C3253F;
import rg.C3278z;
import rg.Y;
import rg.f0;
import rg.h0;
import rg.i0;

/* JADX INFO: renamed from: eg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2275d {

    /* JADX INFO: renamed from: eg.d$a */
    public static final class a extends Lambda implements InterfaceC2906a<AbstractC3250C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f0 f21691a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(f0 f0Var) {
            super(0);
            this.f21691a = f0Var;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final AbstractC3250C invoke() {
            AbstractC3250C type = this.f21691a.getType();
            l.e(type, "this@createCapturedIfNeeded.type");
            return type;
        }
    }

    public static final f0 a(f0 f0Var, Z z4) {
        if (z4 == null || f0Var.b() == 1) {
            return f0Var;
        }
        if (z4.r() != f0Var.b()) {
            C2274c c2274c = new C2274c(f0Var);
            Y.b.getClass();
            return new h0(1, new C2272a(f0Var, c2274c, false, Y.f27991c));
        }
        if (!f0Var.a()) {
            return new h0(f0Var.getType());
        }
        c.a NO_LOCKS = qg.c.e;
        l.e(NO_LOCKS, "NO_LOCKS");
        return new h0(1, new C3253F(NO_LOCKS, new a(f0Var)));
    }

    public static i0 b(i0 i0Var) {
        if (!(i0Var instanceof C3278z)) {
            return new C2276e(i0Var, true);
        }
        C3278z c3278z = (C3278z) i0Var;
        f0[] f0VarArr = c3278z.f28035c;
        l.f(f0VarArr, "<this>");
        Z[] other = c3278z.b;
        l.f(other, "other");
        int iMin = Math.min(f0VarArr.length, other.length);
        ArrayList<j> arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(new j(f0VarArr[i10], other[i10]));
        }
        ArrayList arrayList2 = new ArrayList(m.y(arrayList, 10));
        for (j jVar : arrayList) {
            arrayList2.add(a((f0) jVar.f9910a, (Z) jVar.b));
        }
        return new C3278z(other, (f0[]) arrayList2.toArray(new f0[0]), true);
    }
}
