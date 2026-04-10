package Lf;

import A3.s2;
import Bf.U;
import Rf.InterfaceC1047a;
import Xe.u;
import Xe.x;
import ag.C1196c;
import ag.C1199f;
import fg.AbstractC2610g;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import rg.J;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes6.dex */
public class b implements Cf.c, Mf.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f4969f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1196c f4970a;
    public final U b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qg.i f4971c;
    public final Rf.b d;
    public final boolean e;

    public static final class a extends Lambda implements InterfaceC2906a<J> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nf.g f4972a;
        public final /* synthetic */ b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Nf.g gVar, b bVar) {
            super(0);
            this.f4972a = gVar;
            this.b = bVar;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final J invoke() {
            J jM = this.f4972a.f5867a.f5851o.d.i(this.b.f4970a).m();
            l.e(jM, "c.module.builtIns.getBui…qName(fqName).defaultType");
            return jM;
        }
    }

    static {
        E e = D.f23411a;
        f4969f = new InterfaceC3339k[]{e.f(new v(e.b(b.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};
    }

    public b(Nf.g c6, InterfaceC1047a interfaceC1047a, C1196c fqName) {
        l.f(c6, "c");
        l.f(fqName, "fqName");
        this.f4970a = fqName;
        Nf.c cVar = c6.f5867a;
        this.b = interfaceC1047a != null ? cVar.f5846j.a(interfaceC1047a) : U.f1202v;
        this.f4971c = cVar.f5840a.e(new a(c6, this));
        this.d = interfaceC1047a != null ? (Rf.b) u.V(interfaceC1047a.h()) : null;
        this.e = false;
    }

    @Override // Mf.h
    public final boolean a() {
        return this.e;
    }

    @Override // Cf.c
    public Map<C1199f, AbstractC2610g<?>> b() {
        return x.f10169a;
    }

    @Override // Cf.c
    public final C1196c c() {
        return this.f4970a;
    }

    @Override // Cf.c
    public final U getSource() {
        return this.b;
    }

    @Override // Cf.c
    public final AbstractC3250C getType() {
        return (J) s2.k(this.f4971c, f4969f[0]);
    }
}
