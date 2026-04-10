package ng;

import A3.C0671c2;
import Bf.InterfaceC0752e;
import Xf.h;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
import pg.C3164d;
import yf.m;

/* JADX INFO: renamed from: ng.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3059j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<C1195b> f26849c = Jg.i.z(C1195b.j(m.a.f30484c.g()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f26850a;
    public final qg.h b;

    /* JADX INFO: renamed from: ng.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1195b f26851a;
        public final C3057h b;

        public a(C1195b classId, C3057h c3057h) {
            kotlin.jvm.internal.l.f(classId, "classId");
            this.f26851a = classId;
            this.b = c3057h;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                if (kotlin.jvm.internal.l.a(this.f26851a, ((a) obj).f26851a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f26851a.hashCode();
        }
    }

    /* JADX INFO: renamed from: ng.j$b */
    public static final class b extends Lambda implements lf.l<a, InterfaceC0752e> {
        public b() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InterfaceC0752e invoke(a aVar) {
            Object next;
            n nVarA;
            InterfaceC0752e interfaceC0752eB;
            a key = aVar;
            kotlin.jvm.internal.l.f(key, "key");
            C3059j c3059j = C3059j.this;
            c3059j.getClass();
            l lVar = c3059j.f26850a;
            Iterator<Df.b> it = lVar.f26861k.iterator();
            do {
                boolean zHasNext = it.hasNext();
                C1195b c1195b = key.f26851a;
                if (!zHasNext) {
                    if (C3059j.f26849c.contains(c1195b)) {
                        return null;
                    }
                    C3057h c3057hA = key.b;
                    if (c3057hA == null && (c3057hA = lVar.d.a(c1195b)) == null) {
                        return null;
                    }
                    C1195b c1195bF = c1195b.f();
                    Xf.a aVar2 = c3057hA.f26848c;
                    Xf.c cVar = c3057hA.f26847a;
                    Vf.b bVar = c3057hA.b;
                    if (c1195bF != null) {
                        InterfaceC0752e interfaceC0752eA = c3059j.a(c1195bF, null);
                        C3164d c3164d = interfaceC0752eA instanceof C3164d ? (C3164d) interfaceC0752eA : null;
                        if (c3164d == null) {
                            return null;
                        }
                        C1199f c1199fI = c1195b.i();
                        kotlin.jvm.internal.l.e(c1199fI, "classId.shortClassName");
                        if (!c3164d.C0().m().contains(c1199fI)) {
                            return null;
                        }
                        nVarA = c3164d.f27499l;
                    } else {
                        C1196c c1196cG = c1195b.g();
                        kotlin.jvm.internal.l.e(c1196cG, "classId.packageFqName");
                        Iterator it2 = C0671c2.t(lVar.f26856f, c1196cG).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            Bf.E e = (Bf.E) next;
                            if (!(e instanceof o)) {
                                break;
                            }
                            o oVar = (o) e;
                            C1199f c1199fI2 = c1195b.i();
                            kotlin.jvm.internal.l.e(c1199fI2, "classId.shortClassName");
                            oVar.getClass();
                            if (((pg.l) ((q) oVar).l()).m().contains(c1199fI2)) {
                                break;
                            }
                        }
                        Bf.E e2 = (Bf.E) next;
                        if (e2 == null) {
                            return null;
                        }
                        Vf.s sVar = bVar.f9107c0;
                        kotlin.jvm.internal.l.e(sVar, "classProto.typeTable");
                        Xf.g gVar = new Xf.g(sVar);
                        Xf.h hVar = Xf.h.b;
                        Vf.v vVar = bVar.f9109e0;
                        kotlin.jvm.internal.l.e(vVar, "classProto.versionRequirementTable");
                        nVarA = c3059j.f26850a.a(e2, cVar, gVar, h.a.a(vVar), aVar2, null);
                    }
                    return new C3164d(nVarA, bVar, cVar, aVar2, c3057hA.d);
                }
                interfaceC0752eB = it.next().b(c1195b);
            } while (interfaceC0752eB == null);
            return interfaceC0752eB;
        }
    }

    public C3059j(l components) {
        kotlin.jvm.internal.l.f(components, "components");
        this.f26850a = components;
        this.b = components.f26854a.b(new b());
    }

    public final InterfaceC0752e a(C1195b classId, C3057h c3057h) {
        kotlin.jvm.internal.l.f(classId, "classId");
        return (InterfaceC0752e) this.b.invoke(new a(classId, c3057h));
    }
}
