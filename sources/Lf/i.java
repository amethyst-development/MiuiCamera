package Lf;

import A3.s2;
import Cf.m;
import Rf.InterfaceC1047a;
import Xe.F;
import Xe.x;
import ag.C1195b;
import ag.C1199f;
import fg.AbstractC2610g;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import lf.InterfaceC2906a;
import sf.InterfaceC3339k;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f4982h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qg.i f4983g;

    public static final class a extends Lambda implements InterfaceC2906a<Map<C1199f, ? extends AbstractC2610g<?>>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
        @Override // lf.InterfaceC2906a
        public final Map<C1199f, ? extends AbstractC2610g<?>> invoke() {
            m mVar;
            Object obj = e.f4976a;
            Rf.b bVar = i.this.d;
            Rf.m mVar2 = bVar instanceof Rf.m ? (Rf.m) bVar : null;
            fg.j jVar = (mVar2 == null || (mVar = (m) e.b.get(mVar2.c().b())) == null) ? null : new fg.j(C1195b.j(m.a.f30502v), C1199f.f(mVar.name()));
            Map<C1199f, ? extends AbstractC2610g<?>> mapI = jVar != null ? F.I(new We.j(c.f4974c, jVar)) : null;
            return mapI == null ? x.f10169a : mapI;
        }
    }

    static {
        E e = D.f23411a;
        f4982h = new InterfaceC3339k[]{e.f(new v(e.b(i.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(InterfaceC1047a annotation, Nf.g c6) {
        super(c6, annotation, m.a.f30503w);
        l.f(annotation, "annotation");
        l.f(c6, "c");
        this.f4983g = c6.f5867a.f5840a.e(new a());
    }

    @Override // Lf.b, Cf.c
    public final Map<C1199f, AbstractC2610g<?>> b() {
        return (Map) s2.k(this.f4983g, f4982h[0]);
    }
}
