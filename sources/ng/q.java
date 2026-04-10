package ng;

import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q extends o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Wf.a f26879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Xf.d f26880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3043D f26881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Vf.l f26882j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public pg.m f26883k;

    public static final class a extends Lambda implements InterfaceC2906a<Collection<? extends C1199f>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Collection<? extends C1199f> invoke() {
            Set setKeySet = q.this.f26881i.d.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                C1195b c1195b = (C1195b) obj;
                if (c1195b.b.e().d() && !C3059j.f26849c.contains(c1195b)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Xe.m.y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C1195b) it.next()).i());
            }
            return arrayList2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(C1196c fqName, qg.l storageManager, Bf.B module, Vf.l lVar, Wf.a aVar) {
        super(module, fqName);
        kotlin.jvm.internal.l.f(fqName, "fqName");
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        kotlin.jvm.internal.l.f(module, "module");
        kotlin.jvm.internal.l.f(fqName, "fqName");
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        kotlin.jvm.internal.l.f(module, "module");
        this.f26879g = aVar;
        Vf.o oVar = lVar.d;
        kotlin.jvm.internal.l.e(oVar, "proto.strings");
        Vf.n nVar = lVar.e;
        kotlin.jvm.internal.l.e(nVar, "proto.qualifiedNames");
        Xf.d dVar = new Xf.d(oVar, nVar);
        this.f26880h = dVar;
        this.f26881i = new C3043D(lVar, dVar, aVar, new p(this));
        this.f26882j = lVar;
    }

    @Override // ng.o
    public final C3043D B0() {
        return this.f26881i;
    }

    public final void C0(l components) {
        kotlin.jvm.internal.l.f(components, "components");
        Vf.l lVar = this.f26882j;
        if (lVar == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f26882j = null;
        Vf.k kVar = lVar.f9252f;
        kotlin.jvm.internal.l.e(kVar, "proto.`package`");
        this.f26883k = new pg.m(this, kVar, this.f26880h, this.f26879g, null, components, "scope of " + this, new a());
    }

    @Override // Bf.E
    public final kg.i l() {
        pg.m mVar = this.f26883k;
        if (mVar != null) {
            return mVar;
        }
        kotlin.jvm.internal.l.n("_memberScope");
        throw null;
    }
}
