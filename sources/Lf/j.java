package Lf;

import A3.s2;
import Bg.l;
import Rf.InterfaceC1047a;
import Rf.m;
import Xe.F;
import Xe.x;
import ag.C1199f;
import fg.AbstractC2610g;
import fg.C2605b;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.v;
import lf.InterfaceC2906a;
import sf.InterfaceC3339k;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f4985h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qg.i f4986g;

    public static final class a extends Lambda implements InterfaceC2906a<Map<C1199f, ? extends AbstractC2610g<? extends Object>>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Map<C1199f, ? extends AbstractC2610g<? extends Object>> invoke() {
            C2605b c2605bA;
            Rf.b bVar = j.this.d;
            if (bVar instanceof Rf.e) {
                Object obj = e.f4976a;
                c2605bA = e.a(((Rf.e) bVar).getElements());
            } else if (bVar instanceof m) {
                Object obj2 = e.f4976a;
                c2605bA = e.a(l.q(bVar));
            } else {
                c2605bA = null;
            }
            Map<C1199f, ? extends AbstractC2610g<? extends Object>> mapI = c2605bA != null ? F.I(new We.j(c.b, c2605bA)) : null;
            return mapI == null ? x.f10169a : mapI;
        }
    }

    static {
        E e = D.f23411a;
        f4985h = new InterfaceC3339k[]{e.f(new v(e.b(j.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(InterfaceC1047a annotation, Nf.g c6) {
        super(c6, annotation, m.a.f30500t);
        kotlin.jvm.internal.l.f(annotation, "annotation");
        kotlin.jvm.internal.l.f(c6, "c");
        this.f4986g = c6.f5867a.f5840a.e(new a());
    }

    @Override // Lf.b, Cf.c
    public final Map<C1199f, AbstractC2610g<Object>> b() {
        return (Map) s2.k(this.f4986g, f4985h[0]);
    }
}
