package rg;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import tg.C3393i;

/* JADX INFO: renamed from: rg.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3261h extends AbstractC3267n {
    public final qg.i<a> b;

    /* JADX INFO: renamed from: rg.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Collection<AbstractC3250C> f28012a;
        public List<? extends AbstractC3250C> b;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Collection<? extends rg.C> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Collection<? extends AbstractC3250C> allSupertypes) {
            kotlin.jvm.internal.l.f(allSupertypes, "allSupertypes");
            this.f28012a = allSupertypes;
            this.b = Bg.l.q(C3393i.d);
        }
    }

    /* JADX INFO: renamed from: rg.h$b */
    public static final class b extends Lambda implements InterfaceC2906a<a> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final a invoke() {
            return new a(AbstractC3261h.this.f());
        }
    }

    /* JADX INFO: renamed from: rg.h$c */
    public static final class c extends Lambda implements lf.l<Boolean, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f28014a = new c(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final a invoke(Boolean bool) {
            bool.getClass();
            return new a(Bg.l.q(C3393i.d));
        }
    }

    /* JADX INFO: renamed from: rg.h$d */
    public static final class d extends Lambda implements lf.l<a, We.s> {
        public d() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final We.s invoke(a aVar) {
            a supertypes = aVar;
            kotlin.jvm.internal.l.f(supertypes, "supertypes");
            AbstractC3261h abstractC3261h = AbstractC3261h.this;
            Bf.X xK = abstractC3261h.k();
            C3262i c3262i = new C3262i(abstractC3261h);
            C3263j c3263j = new C3263j(abstractC3261h);
            List list = supertypes.f28012a;
            xK.a(abstractC3261h, list, c3262i, c3263j);
            if (list.isEmpty()) {
                AbstractC3250C abstractC3250CH = abstractC3261h.h();
                List listQ = abstractC3250CH != null ? Bg.l.q(abstractC3250CH) : null;
                if (listQ == null) {
                    listQ = Xe.w.f10168a;
                }
                list = listQ;
            }
            List<AbstractC3250C> listS0 = list instanceof List ? (List) list : null;
            if (listS0 == null) {
                listS0 = Xe.u.s0(list);
            }
            List<AbstractC3250C> listM = abstractC3261h.m(listS0);
            kotlin.jvm.internal.l.f(listM, "<set-?>");
            supertypes.b = listM;
            return We.s.f9920a;
        }
    }

    public AbstractC3261h(qg.l storageManager) {
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        this.b = storageManager.a(new b(), c.f28014a, new d());
    }

    public abstract Collection<AbstractC3250C> f();

    public AbstractC3250C h() {
        return null;
    }

    public Collection i() {
        return Xe.w.f10168a;
    }

    public abstract Bf.X k();

    /* JADX DEBUG: Method merged with bridge method: g()Ljava/util/Collection; */
    /* JADX DEBUG: Type inference failed for r0v4. Raw type applied. Possible types: java.util.List<? extends rg.C>, java.util.List<rg.C> */
    @Override // rg.a0
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final List<AbstractC3250C> g() {
        return this.b.invoke().b;
    }

    public List<AbstractC3250C> m(List<AbstractC3250C> list) {
        return list;
    }

    public void n(AbstractC3250C type) {
        kotlin.jvm.internal.l.f(type, "type");
    }
}
