package sg;

import A3.s2;
import Bf.InterfaceC0755h;
import Bf.Z;
import Xe.w;
import eg.InterfaceC2273b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import rg.f0;
import rg.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements InterfaceC2273b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f28363a;
    public InterfaceC2906a<? extends List<? extends q0>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f28364c;
    public final Z d;
    public final Object e;

    public static final class a extends Lambda implements InterfaceC2906a<List<? extends q0>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends q0> invoke() {
            InterfaceC2906a<? extends List<? extends q0>> interfaceC2906a = j.this.b;
            if (interfaceC2906a != null) {
                return interfaceC2906a.invoke();
            }
            return null;
        }
    }

    public final class b extends Lambda implements InterfaceC2906a<List<? extends q0>> {
        public final /* synthetic */ g b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(g gVar) {
            super(0);
            this.b = gVar;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
        @Override // lf.InterfaceC2906a
        public final List<? extends q0> invoke() {
            Iterable iterable = (List) j.this.e.getValue();
            if (iterable == null) {
                iterable = w.f10168a;
            }
            Iterable iterable2 = iterable;
            ArrayList arrayList = new ArrayList(Xe.m.y(iterable2, 10));
            Iterator it = iterable2.iterator();
            while (it.hasNext()) {
                arrayList.add(((q0) it.next()).F0(this.b));
            }
            return arrayList;
        }
    }

    public j() {
        throw null;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0010: CONSTRUCTOR 
      (r3v0 rg.f0)
      (wrap:Af.q:?: TERNARY null = ((wrap:int:0x0000: ARITH (r7v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null Af.q) : (r4v0 Af.q))
      (wrap:sg.j:?: TERNARY null = ((wrap:int:0x0006: ARITH (r7v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null sg.j) : (r5v0 sg.j))
      (wrap:Bf.Z:?: TERNARY null = ((wrap:int:0x000b: ARITH (r7v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null Bf.Z) : (r6v0 Bf.Z))
     A[MD:(rg.f0, lf.a<? extends java.util.List<? extends rg.q0>>, sg.j, Bf.Z):void (m)] (LINE:1) call: sg.j.<init>(rg.f0, lf.a, sg.j, Bf.Z):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ j(f0 f0Var, Af.q qVar, j jVar, Z z4, int i10) {
        this(f0Var, (i10 & 2) != 0 ? null : qVar, (i10 & 4) != 0 ? null : jVar, (i10 & 8) != 0 ? null : z4);
    }

    @Override // eg.InterfaceC2273b
    public final f0 b() {
        return this.f28363a;
    }

    @Override // rg.a0
    public final InterfaceC0755h c() {
        return null;
    }

    @Override // rg.a0
    public final boolean d() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!j.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        j jVar = (j) obj;
        j jVar2 = this.f28364c;
        if (jVar2 != null) {
            this = jVar2;
        }
        j jVar3 = jVar.f28364c;
        if (jVar3 != null) {
            jVar = jVar3;
        }
        return this == jVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // rg.a0
    public final Collection g() {
        Collection collection = (List) this.e.getValue();
        if (collection == null) {
            collection = w.f10168a;
        }
        return collection;
    }

    @Override // rg.a0
    public final List<Z> getParameters() {
        return w.f10168a;
    }

    public final int hashCode() {
        j jVar = this.f28364c;
        return jVar != null ? jVar.hashCode() : super.hashCode();
    }

    @Override // rg.a0
    public final yf.j j() {
        AbstractC3250C type = this.f28363a.getType();
        kotlin.jvm.internal.l.e(type, "projection.type");
        return s2.i(type);
    }

    public final String toString() {
        return "CapturedType(" + this.f28363a + ')';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public j(f0 projection, InterfaceC2906a<? extends List<? extends q0>> interfaceC2906a, j jVar, Z z4) {
        kotlin.jvm.internal.l.f(projection, "projection");
        this.f28363a = projection;
        this.b = interfaceC2906a;
        this.f28364c = jVar;
        this.d = z4;
        this.e = Ag.a.v(We.g.b, new a());
    }
}
