package ng;

import Vf.a;
import bg.AbstractC1383h;
import fg.AbstractC2610g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ng.AbstractC3044E;
import og.C3112a;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: ng.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3054e implements InterfaceC3053d<Cf.c, AbstractC2610g<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3112a f26844a;
    public final C3055f b;

    public C3054e(Bf.B module, Bf.D d, C3112a protocol) {
        kotlin.jvm.internal.l.f(module, "module");
        kotlin.jvm.internal.l.f(protocol, "protocol");
        this.f26844a = protocol;
        this.b = new C3055f(module, d);
    }

    @Override // ng.InterfaceC3056g
    public final ArrayList a(Vf.r proto, Xf.c nameResolver) {
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.f(this.f26844a.f24164l);
        if (iterable == null) {
            iterable = Xe.w.f10168a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(Xe.m.y(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.a((Vf.a) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // ng.InterfaceC3056g
    public final ArrayList b(AbstractC3044E.a container) {
        kotlin.jvm.internal.l.f(container, "container");
        Iterable iterable = (List) container.d.f(this.f26844a.f24157c);
        if (iterable == null) {
            iterable = Xe.w.f10168a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(Xe.m.y(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.a((Vf.a) it.next(), container.f26820a));
        }
        return arrayList;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // ng.InterfaceC3053d
    public final AbstractC2610g<?> c(AbstractC3044E abstractC3044E, Vf.m proto, AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(proto, "proto");
        return null;
    }

    @Override // ng.InterfaceC3056g
    public final ArrayList d(Vf.p proto, Xf.c nameResolver) {
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.f(this.f26844a.f24163k);
        if (iterable == null) {
            iterable = Xe.w.f10168a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(Xe.m.y(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.a((Vf.a) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // ng.InterfaceC3056g
    public final List<Cf.c> e(AbstractC3044E container, Vf.f fVar) {
        kotlin.jvm.internal.l.f(container, "container");
        Iterable iterable = (List) fVar.f(this.f26844a.f24160h);
        if (iterable == null) {
            iterable = Xe.w.f10168a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(Xe.m.y(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.a((Vf.a) it.next(), container.f26820a));
        }
        return arrayList;
    }

    @Override // ng.InterfaceC3056g
    public final List f(AbstractC3044E abstractC3044E, AbstractC1383h.c proto, EnumC3052c enumC3052c) {
        List list;
        kotlin.jvm.internal.l.f(proto, "proto");
        boolean z4 = proto instanceof Vf.c;
        C3112a c3112a = this.f26844a;
        if (z4) {
            list = (List) ((Vf.c) proto).f(c3112a.b);
        } else if (proto instanceof Vf.h) {
            list = (List) ((Vf.h) proto).f(c3112a.d);
        } else {
            if (!(proto instanceof Vf.m)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int iOrdinal = enumC3052c.ordinal();
            if (iOrdinal == 1) {
                list = (List) ((Vf.m) proto).f(c3112a.e);
            } else if (iOrdinal == 2) {
                list = (List) ((Vf.m) proto).f(c3112a.f24158f);
            } else {
                if (iOrdinal != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                list = (List) ((Vf.m) proto).f(c3112a.f24159g);
            }
        }
        if (list == null) {
            list = Xe.w.f10168a;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(Xe.m.y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.a((Vf.a) it.next(), abstractC3044E.f26820a));
        }
        return arrayList;
    }

    @Override // ng.InterfaceC3056g
    public final List g(AbstractC3044E abstractC3044E, AbstractC1383h.c callableProto, EnumC3052c enumC3052c, int i10, Vf.t tVar) {
        kotlin.jvm.internal.l.f(callableProto, "callableProto");
        Iterable iterable = (List) tVar.f(this.f26844a.f24162j);
        if (iterable == null) {
            iterable = Xe.w.f10168a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(Xe.m.y(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.a((Vf.a) it.next(), abstractC3044E.f26820a));
        }
        return arrayList;
    }

    @Override // ng.InterfaceC3056g
    public final List<Cf.c> h(AbstractC3044E abstractC3044E, Vf.m proto) {
        kotlin.jvm.internal.l.f(proto, "proto");
        this.f26844a.getClass();
        Xe.w wVar = Xe.w.f10168a;
        ArrayList arrayList = new ArrayList(Xe.m.y(wVar, 10));
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.a((Vf.a) it.next(), abstractC3044E.f26820a));
        }
        return arrayList;
    }

    @Override // ng.InterfaceC3056g
    public final List<Cf.c> i(AbstractC3044E abstractC3044E, Vf.m proto) {
        kotlin.jvm.internal.l.f(proto, "proto");
        this.f26844a.getClass();
        Xe.w wVar = Xe.w.f10168a;
        ArrayList arrayList = new ArrayList(Xe.m.y(wVar, 10));
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.a((Vf.a) it.next(), abstractC3044E.f26820a));
        }
        return arrayList;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // ng.InterfaceC3053d
    public final AbstractC2610g<?> j(AbstractC3044E abstractC3044E, Vf.m proto, AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(proto, "proto");
        a.b.c cVar = (a.b.c) Xf.e.a(proto, this.f26844a.f24161i);
        if (cVar == null) {
            return null;
        }
        return this.b.c(abstractC3250C, cVar, abstractC3044E.f26820a);
    }

    @Override // ng.InterfaceC3056g
    public final List k(AbstractC3044E abstractC3044E, AbstractC1383h.c proto, EnumC3052c enumC3052c) {
        kotlin.jvm.internal.l.f(proto, "proto");
        boolean z4 = proto instanceof Vf.h;
        C3112a c3112a = this.f26844a;
        if (z4) {
            c3112a.getClass();
        } else {
            if (!(proto instanceof Vf.m)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int iOrdinal = enumC3052c.ordinal();
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + enumC3052c).toString());
            }
            c3112a.getClass();
        }
        Xe.w wVar = Xe.w.f10168a;
        ArrayList arrayList = new ArrayList(Xe.m.y(wVar, 10));
        Iterator<E> it = wVar.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.a((Vf.a) it.next(), abstractC3044E.f26820a));
        }
        return arrayList;
    }
}
