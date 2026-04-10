package zf;

import Bf.A;
import Bf.B;
import Bf.C0764q;
import Bf.C0766t;
import Bf.EnumC0753f;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.U;
import Bf.X;
import Bf.Z;
import Bf.b0;
import Bf.r;
import Bg.l;
import Cf.h;
import Ef.AbstractC0799b;
import K2.j;
import We.h;
import We.s;
import Xe.C;
import Xe.u;
import Xe.w;
import ag.C1195b;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kg.i;
import rf.C3245c;
import rf.C3246d;
import rg.AbstractC3250C;
import rg.AbstractC3255b;
import rg.C3251D;
import rg.J;
import rg.Y;
import rg.a0;
import rg.h0;
import sg.g;
import yf.m;

/* JADX INFO: renamed from: zf.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3789b extends AbstractC0799b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C1195b f30790l = new C1195b(m.f30450k, C1199f.f("Function"));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C1195b f30791m = new C1195b(m.f30447h, C1199f.f("KFunction"));
    public final qg.c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final yf.b f30792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumC3790c f30793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f30794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f30795i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3791d f30796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<Z> f30797k;

    /* JADX INFO: renamed from: zf.b$a */
    public final class a extends AbstractC3255b {
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a() {
            super(C3789b.this.e);
        }

        @Override // rg.AbstractC3255b, rg.a0
        public final InterfaceC0755h c() {
            return C3789b.this;
        }

        @Override // rg.a0
        public final boolean d() {
            return true;
        }

        @Override // rg.AbstractC3261h
        public final Collection<AbstractC3250C> f() {
            List listQ;
            Iterable iterableQ;
            C3789b c3789b = C3789b.this;
            int iOrdinal = c3789b.f30793g.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                listQ = l.q(C3789b.f30790l);
            } else {
                int i10 = c3789b.f30794h;
                if (iOrdinal == 2) {
                    listQ = Xe.m.A(C3789b.f30791m, new C1195b(m.f30450k, EnumC3790c.d.a(i10)));
                } else {
                    if (iOrdinal != 3) {
                        throw new h();
                    }
                    listQ = Xe.m.A(C3789b.f30791m, new C1195b(m.e, EnumC3790c.e.a(i10)));
                }
            }
            B bD = c3789b.f30792f.d();
            List<C1195b> list = listQ;
            ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
            for (C1195b c1195b : list) {
                InterfaceC0752e interfaceC0752eA = C0766t.a(bD, c1195b);
                if (interfaceC0752eA == null) {
                    throw new IllegalStateException(("Built-in class " + c1195b + " not found").toString());
                }
                int size = interfaceC0752eA.i().getParameters().size();
                List<Z> list2 = c3789b.f30797k;
                kotlin.jvm.internal.l.f(list2, "<this>");
                if (size < 0) {
                    throw new IllegalArgumentException(j.g(size, "Requested element count ", " is less than zero.").toString());
                }
                if (size == 0) {
                    iterableQ = w.f10168a;
                } else {
                    int size2 = list2.size();
                    if (size >= size2) {
                        iterableQ = u.s0(list2);
                    } else if (size == 1) {
                        iterableQ = l.q(u.c0(list2));
                    } else {
                        ArrayList arrayList2 = new ArrayList(size);
                        if (list2 instanceof RandomAccess) {
                            for (int i11 = size2 - size; i11 < size2; i11++) {
                                arrayList2.add(list2.get(i11));
                            }
                        } else {
                            ListIterator<Z> listIterator = list2.listIterator(size2 - size);
                            while (listIterator.hasNext()) {
                                arrayList2.add(listIterator.next());
                            }
                        }
                        iterableQ = arrayList2;
                    }
                }
                Iterable iterable = iterableQ;
                ArrayList arrayList3 = new ArrayList(Xe.m.y(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new h0(((Z) it.next()).m()));
                }
                Y.b.getClass();
                arrayList.add(C3251D.d(Y.f27991c, interfaceC0752eA, arrayList3));
            }
            return u.s0(arrayList);
        }

        @Override // rg.a0
        public final List<Z> getParameters() {
            return C3789b.this.f30797k;
        }

        @Override // rg.AbstractC3261h
        public final X k() {
            return X.a.f1204a;
        }

        @Override // rg.AbstractC3255b
        /* JADX INFO: renamed from: p */
        public final InterfaceC0752e c() {
            return C3789b.this;
        }

        public final String toString() {
            return C3789b.this.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3789b(qg.c cVar, yf.b containingDeclaration, EnumC3790c enumC3790c, int i10) {
        super(cVar, enumC3790c.a(i10));
        kotlin.jvm.internal.l.f(containingDeclaration, "containingDeclaration");
        this.e = cVar;
        this.f30792f = containingDeclaration;
        this.f30793g = enumC3790c;
        this.f30794h = i10;
        this.f30795i = new a();
        this.f30796j = new C3791d(cVar, this);
        ArrayList arrayList = new ArrayList();
        C3246d c3246d = new C3246d(1, i10, 1);
        ArrayList arrayList2 = new ArrayList(Xe.m.y(c3246d, 10));
        Iterator<Integer> it = c3246d.iterator();
        while (((C3245c) it).f27966c) {
            arrayList.add(Ef.X.F0(this, 2, C1199f.f("P" + ((C) it).nextInt()), arrayList.size(), this.e));
            arrayList2.add(s.f9920a);
        }
        arrayList.add(Ef.X.F0(this, 3, C1199f.f("R"), arrayList.size(), this.e));
        this.f30797k = u.s0(arrayList);
    }

    @Override // Bf.InterfaceC0752e
    public final boolean A0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e
    public final /* bridge */ /* synthetic */ Collection T() {
        return w.f10168a;
    }

    @Override // Bf.InterfaceC0752e
    public final b0<J> c0() {
        return null;
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        return this.f30792f;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean e0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0772z
    public final A f() {
        return A.d;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean g0() {
        return false;
    }

    @Override // Cf.a
    public final Cf.h getAnnotations() {
        return h.a.f1738a;
    }

    @Override // Bf.InterfaceC0752e
    public final /* bridge */ /* synthetic */ Collection getConstructors() {
        return w.f10168a;
    }

    @Override // Bf.InterfaceC0752e
    public final EnumC0753f getKind() {
        return EnumC0753f.b;
    }

    @Override // Bf.InterfaceC0761n
    public final U getSource() {
        return U.f1202v;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final r getVisibility() {
        C0764q.h PUBLIC = C0764q.e;
        kotlin.jvm.internal.l.e(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // Bf.InterfaceC0755h
    public final a0 i() {
        return this.f30795i;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean i0() {
        return false;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean isExternal() {
        return false;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean isInline() {
        return false;
    }

    @Override // Ef.E
    public final i k0(g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f30796j;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean l0() {
        return false;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean m0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0756i
    public final List<Z> n() {
        return this.f30797k;
    }

    @Override // Bf.InterfaceC0752e
    public final i o0() {
        return i.b.b;
    }

    @Override // Bf.InterfaceC0752e
    public final /* bridge */ /* synthetic */ InterfaceC0752e p0() {
        return null;
    }

    @Override // Bf.InterfaceC0756i
    public final boolean q() {
        return false;
    }

    public final String toString() {
        String strB = getName().b();
        kotlin.jvm.internal.l.e(strB, "name.asString()");
        return strB;
    }

    @Override // Bf.InterfaceC0752e
    public final /* bridge */ /* synthetic */ InterfaceC0751d u() {
        return null;
    }
}
