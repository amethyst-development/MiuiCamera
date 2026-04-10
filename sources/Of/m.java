package Of;

import A.C0535a3;
import A3.s2;
import Bf.U;
import Cf.h;
import Ef.K;
import Uf.a;
import Xe.G;
import ag.C1195b;
import ag.C1196c;
import ig.C2776b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import org.apache.xmlbeans.impl.common.NameUtil;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends K {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f6327n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rf.t f6328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Nf.g f6329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Zf.e f6330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final qg.i f6331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Of.c f6332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final qg.i<List<C1196c>> f6333l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Cf.h f6334m;

    public static final class a extends Lambda implements InterfaceC2906a<Map<String, ? extends Tf.r>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Map<String, ? extends Tf.r> invoke() {
            m mVar = m.this;
            mVar.f6329h.f5867a.f5848l.a(mVar.e.b());
            Xe.w<String> wVar = Xe.w.f10168a;
            ArrayList arrayList = new ArrayList();
            for (String str : wVar) {
                Tf.r rVarA = Tf.q.a(mVar.f6329h.f5867a.f5841c, C1195b.j(new C1196c(C2776b.d(str).f22780a.replace('/', NameUtil.PERIOD))), mVar.f6330i);
                We.j jVar = rVarA != null ? new We.j(str, rVarA) : null;
                if (jVar != null) {
                    arrayList.add(jVar);
                }
            }
            return G.P(arrayList);
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<HashMap<C2776b, C2776b>> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final HashMap<C2776b, C2776b> invoke() {
            HashMap<C2776b, C2776b> map = new HashMap<>();
            m mVar = m.this;
            mVar.getClass();
            for (Map.Entry entry : ((Map) s2.k(mVar.f6331j, m.f6327n[0])).entrySet()) {
                String str = (String) entry.getKey();
                Tf.r rVar = (Tf.r) entry.getValue();
                C2776b c2776bD = C2776b.d(str);
                Uf.a aVarB = rVar.b();
                int iOrdinal = aVarB.f8794a.ordinal();
                if (iOrdinal == 2) {
                    map.put(c2776bD, c2776bD);
                } else if (iOrdinal == 5) {
                    String str2 = aVarB.f8794a == a.EnumC0112a.MULTIFILE_CLASS_PART ? aVarB.f8796f : null;
                    if (str2 != null) {
                        map.put(c2776bD, C2776b.d(str2));
                    }
                }
            }
            return map;
        }
    }

    public static final class c extends Lambda implements InterfaceC2906a<List<? extends C1196c>> {
        public c() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends C1196c> invoke() {
            m.this.f6328g.getClass();
            Xe.w wVar = Xe.w.f10168a;
            ArrayList arrayList = new ArrayList(Xe.m.y(wVar, 10));
            Iterator<E> it = wVar.iterator();
            while (it.hasNext()) {
                arrayList.add(((Rf.t) it.next()).c());
            }
            return arrayList;
        }
    }

    static {
        E e = D.f23411a;
        f6327n = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(m.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), e.f(new kotlin.jvm.internal.v(e.b(m.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(Nf.g outerContext, Rf.t tVar) {
        kotlin.jvm.internal.l.f(outerContext, "outerContext");
        Nf.c cVar = outerContext.f5867a;
        super(cVar.f5851o, tVar.c());
        this.f6328g = tVar;
        Nf.g gVarA = Nf.b.a(outerContext, this, null, 6);
        this.f6329h = gVarA;
        this.f6330i = Ag.c.y(cVar.d.c().f26855c);
        Nf.c cVar2 = gVarA.f5867a;
        qg.c cVar3 = cVar2.f5840a;
        this.f6331j = cVar3.e(new a());
        this.f6332k = new Of.c(gVarA, tVar, this);
        c cVar4 = new c();
        cVar3.getClass();
        this.f6333l = new qg.d(cVar3, cVar4);
        this.f6334m = cVar2.f5858v.f4475c ? h.a.f1738a : C0535a3.A(gVarA, tVar);
        cVar3.e(new b());
    }

    @Override // Cf.b, Cf.a
    public final Cf.h getAnnotations() {
        return this.f6334m;
    }

    @Override // Ef.K, Ef.AbstractC0814q, Bf.InterfaceC0761n
    public final U getSource() {
        return new G1.m(this);
    }

    @Override // Bf.E
    public final kg.i l() {
        return this.f6332k;
    }

    @Override // Ef.K, Ef.AbstractC0813p
    public final String toString() {
        return "Lazy Java package fragment: " + this.e + " of module " + this.f6329h.f5867a.f5851o;
    }
}
