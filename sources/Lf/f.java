package Lf;

import A3.s2;
import Rf.InterfaceC1047a;
import Xe.F;
import ag.C1199f;
import fg.AbstractC2610g;
import fg.v;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import sf.InterfaceC3339k;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f4977h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qg.i f4978g;

    public static final class a extends Lambda implements InterfaceC2906a<Map<C1199f, ? extends v>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4979a = new a(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Map<C1199f, ? extends v> invoke() {
            return F.I(new We.j(c.f4973a, new v("Deprecated in Java")));
        }
    }

    static {
        E e = D.f23411a;
        f4977h = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(f.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(InterfaceC1047a interfaceC1047a, Nf.g c6) {
        super(c6, interfaceC1047a, m.a.f30493m);
        l.f(c6, "c");
        this.f4978g = c6.f5867a.f5840a.e(a.f4979a);
    }

    @Override // Lf.b, Cf.c
    public final Map<C1199f, AbstractC2610g<?>> b() {
        return (Map) s2.k(this.f4978g, f4977h[0]);
    }
}
