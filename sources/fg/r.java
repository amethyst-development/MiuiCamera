package fg;

import A3.s2;
import Bf.C0766t;
import Bf.InterfaceC0752e;
import ag.C1195b;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.J;
import rg.Y;
import rg.h0;
import rg.q0;
import tg.C3393i;
import tg.EnumC3392h;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends AbstractC2610g<a> {

    public static abstract class a {

        /* JADX INFO: renamed from: fg.r$a$a, reason: collision with other inner class name */
        public static final class C0303a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final AbstractC3250C f22169a;

            public C0303a(AbstractC3250C abstractC3250C) {
                this.f22169a = abstractC3250C;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0303a) && kotlin.jvm.internal.l.a(this.f22169a, ((C0303a) obj).f22169a);
            }

            public final int hashCode() {
                return this.f22169a.hashCode();
            }

            public final String toString() {
                return "LocalClass(type=" + this.f22169a + ')';
            }
        }

        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C2609f f22170a;

            public b(C2609f c2609f) {
                this.f22170a = c2609f;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && kotlin.jvm.internal.l.a(this.f22170a, ((b) obj).f22170a);
            }

            public final int hashCode() {
                return this.f22170a.hashCode();
            }

            public final String toString() {
                return "NormalClass(value=" + this.f22170a + ')';
            }
        }
    }

    public r(C1195b c1195b, int i10) {
        super(new a.b(new C2609f(c1195b, i10)));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg.AbstractC2610g
    public final AbstractC3250C a(Bf.B module) {
        AbstractC3250C abstractC3250CC;
        kotlin.jvm.internal.l.f(module, "module");
        Y.b.getClass();
        Y y10 = Y.f27991c;
        yf.j jVarJ = module.j();
        jVarJ.getClass();
        InterfaceC0752e interfaceC0752eI = jVarJ.i(m.a.f30470P.g());
        T t10 = this.f22162a;
        a aVar = (a) t10;
        if (aVar instanceof a.C0303a) {
            abstractC3250CC = ((a.C0303a) t10).f22169a;
        } else {
            if (!(aVar instanceof a.b)) {
                throw new We.h();
            }
            C2609f c2609f = ((a.b) t10).f22170a;
            C1195b c1195b = c2609f.f22161a;
            InterfaceC0752e interfaceC0752eA = C0766t.a(module, c1195b);
            int i10 = c2609f.b;
            if (interfaceC0752eA == null) {
                EnumC3392h enumC3392h = EnumC3392h.UNRESOLVED_KCLASS_CONSTANT_VALUE;
                String string = c1195b.toString();
                kotlin.jvm.internal.l.e(string, "classId.toString()");
                abstractC3250CC = C3393i.c(enumC3392h, string, String.valueOf(i10));
            } else {
                J jM = interfaceC0752eA.m();
                kotlin.jvm.internal.l.e(jM, "descriptor.defaultType");
                q0 q0VarS = s2.s(jM);
                for (int i11 = 0; i11 < i10; i11++) {
                    q0VarS = module.j().h(q0VarS);
                }
                abstractC3250CC = q0VarS;
            }
        }
        return C3251D.d(y10, interfaceC0752eI, Bg.l.q(new h0(abstractC3250CC)));
    }
}
