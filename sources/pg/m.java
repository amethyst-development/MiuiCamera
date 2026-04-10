package pg;

import A3.C0671c2;
import Bf.E;
import Bf.InterfaceC0755h;
import Vf.s;
import Vf.v;
import Xe.u;
import Xe.y;
import Xf.h;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E f27553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f27554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1196c f27555i;

    public m(E packageDescriptor, Vf.k proto, Xf.c nameResolver, Xf.a metadataVersion, Tf.m mVar, ng.l components, String debugName, InterfaceC2906a classNames) {
        kotlin.jvm.internal.l.f(packageDescriptor, "packageDescriptor");
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.l.f(components, "components");
        kotlin.jvm.internal.l.f(debugName, "debugName");
        kotlin.jvm.internal.l.f(classNames, "classNames");
        s sVar = proto.f9241g;
        kotlin.jvm.internal.l.e(sVar, "proto.typeTable");
        Xf.g gVar = new Xf.g(sVar);
        Xf.h hVar = Xf.h.b;
        v vVar = proto.f9242h;
        kotlin.jvm.internal.l.e(vVar, "proto.versionRequirementTable");
        ng.n nVarA = components.a(packageDescriptor, nameResolver, gVar, h.a.a(vVar), metadataVersion, mVar);
        List<Vf.h> list = proto.d;
        kotlin.jvm.internal.l.e(list, "proto.functionList");
        List<Vf.m> list2 = proto.e;
        kotlin.jvm.internal.l.e(list2, "proto.propertyList");
        List<Vf.q> list3 = proto.f9240f;
        kotlin.jvm.internal.l.e(list3, "proto.typeAliasList");
        super(nVarA, list, list2, list3, classNames);
        this.f27553g = packageDescriptor;
        this.f27554h = debugName;
        this.f27555i = packageDescriptor.c();
    }

    @Override // kg.j, kg.l
    public final Collection d(kg.d kindFilter, lf.l nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        Collection collectionI = i(kindFilter, nameFilter);
        Iterable<Df.b> iterable = this.b.f26872a.f26861k;
        ArrayList arrayList = new ArrayList();
        Iterator<Df.b> it = iterable.iterator();
        while (it.hasNext()) {
            Xe.q.H(arrayList, it.next().a(this.f27555i));
        }
        return u.h0(collectionI, arrayList);
    }

    @Override // pg.l, kg.j, kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        C0671c2.x(this.b.f26872a.f26859i, location, this.f27553g, name);
        return super.e(name, location);
    }

    @Override // pg.l
    public final void h(ArrayList arrayList, lf.l nameFilter) {
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
    }

    @Override // pg.l
    public final C1195b l(C1199f name) {
        kotlin.jvm.internal.l.f(name, "name");
        return new C1195b(this.f27555i, name);
    }

    @Override // pg.l
    public final Set<C1199f> n() {
        return y.f10170a;
    }

    @Override // pg.l
    public final Set<C1199f> o() {
        return y.f10170a;
    }

    @Override // pg.l
    public final Set<C1199f> p() {
        return y.f10170a;
    }

    @Override // pg.l
    public final boolean q(C1199f name) {
        kotlin.jvm.internal.l.f(name, "name");
        if (!super.q(name)) {
            Iterable<Df.b> iterable = this.b.f26872a.f26861k;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator<Df.b> it = iterable.iterator();
                while (it.hasNext()) {
                    if (it.next().c(this.f27555i, name)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final String toString() {
        return this.f27554h;
    }
}
