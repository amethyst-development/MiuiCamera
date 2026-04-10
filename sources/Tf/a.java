package Tf;

import Tf.d;
import fg.AbstractC2610g;
import fg.C2602A;
import fg.C2607d;
import java.util.HashMap;
import kotlin.jvm.internal.Lambda;
import ng.AbstractC3044E;
import ng.EnumC3052c;
import ng.InterfaceC3053d;
import qg.c;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a<A, C> extends d<A, C0104a<? extends A, ? extends C>> implements InterfaceC3053d<A, C> {
    public final qg.g<r, C0104a<A, C>> b;

    /* JADX INFO: renamed from: Tf.a$a, reason: collision with other inner class name */
    public static final class C0104a<A, C> extends d.a<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f8633a;
        public final HashMap b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f8634c;

        public C0104a(HashMap map, HashMap map2, HashMap map3) {
            this.f8633a = map;
            this.b = map2;
            this.f8634c = map3;
        }
    }

    public static final class b extends Lambda implements lf.p<C0104a<? extends A, ? extends C>, t, C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f8635a = new b(2);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(Object obj, t tVar) {
            C0104a loadConstantFromProperty = (C0104a) obj;
            t it = tVar;
            kotlin.jvm.internal.l.f(loadConstantFromProperty, "$this$loadConstantFromProperty");
            kotlin.jvm.internal.l.f(it, "it");
            return loadConstantFromProperty.f8634c.get(it);
        }
    }

    public static final class c extends Lambda implements lf.p<C0104a<? extends A, ? extends C>, t, C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f8636a = new c(2);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(Object obj, t tVar) {
            C0104a loadConstantFromProperty = (C0104a) obj;
            t it = tVar;
            kotlin.jvm.internal.l.f(loadConstantFromProperty, "$this$loadConstantFromProperty");
            kotlin.jvm.internal.l.f(it, "it");
            return loadConstantFromProperty.b.get(it);
        }
    }

    public a(qg.c cVar, Gf.e eVar) {
        super(eVar);
        this.b = cVar.c(new Tf.c(this));
    }

    @Override // ng.InterfaceC3053d
    public final C c(AbstractC3044E abstractC3044E, Vf.m proto, AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(proto, "proto");
        return u(abstractC3044E, proto, EnumC3052c.f26843c, abstractC3250C, b.f8635a);
    }

    @Override // ng.InterfaceC3053d
    public final C j(AbstractC3044E abstractC3044E, Vf.m proto, AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(proto, "proto");
        return u(abstractC3044E, proto, EnumC3052c.b, abstractC3250C, c.f8636a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v10, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v14, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v19, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: C */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: C */
    /* JADX DEBUG: Multi-variable search result rejected for r8v7, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final C u(AbstractC3044E abstractC3044E, Vf.m mVar, EnumC3052c enumC3052c, AbstractC3250C abstractC3250C, lf.p<? super C0104a<? extends A, ? extends C>, ? super t, ? extends C> pVar) {
        C cMo1invoke;
        AbstractC2610g zVar;
        r rVarO = o(abstractC3044E, true, true, Xf.b.f10174A.c(mVar.d), Zf.h.d(mVar));
        if (rVarO == null) {
            rVarO = abstractC3044E instanceof AbstractC3044E.a ? d.t((AbstractC3044E.a) abstractC3044E) : null;
        }
        if (rVarO == null) {
            return null;
        }
        Zf.e eVar = rVarO.b().b;
        Zf.e version = k.e;
        kotlin.jvm.internal.l.f(version, "version");
        t tVarN = d.n(mVar, abstractC3044E.f26820a, abstractC3044E.b, enumC3052c, eVar.a(version.b, version.f10173c, version.d));
        if (tVarN == null || (cMo1invoke = pVar.mo1invoke((Object) ((c.k) this.b).invoke(rVarO), tVarN)) == 0) {
            return null;
        }
        if (!yf.q.a(abstractC3250C)) {
            return cMo1invoke;
        }
        C c6 = (C) ((AbstractC2610g) cMo1invoke);
        if (c6 instanceof C2607d) {
            zVar = new fg.x(((Number) ((C2607d) c6).f22162a).byteValue());
        } else if (c6 instanceof fg.u) {
            zVar = new C2602A(((Number) ((fg.u) c6).f22162a).shortValue());
        } else if (c6 instanceof fg.m) {
            zVar = new fg.y(((Number) ((fg.m) c6).f22162a).intValue());
        } else {
            if (!(c6 instanceof fg.s)) {
                return c6;
            }
            zVar = new fg.z(((Number) ((fg.s) c6).f22162a).longValue());
        }
        return (C) zVar;
    }
}
