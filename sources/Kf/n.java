package Kf;

import Bf.InterfaceC0748a;
import Bf.InterfaceC0752e;
import Bf.T;
import Bf.Z;
import Bf.d0;
import Bg.f;
import Ef.Q;
import dg.j;
import dg.m;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;
import rg.m0;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements dg.j {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4462a;

        static {
            int[] iArr = new int[m.b.a.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f4462a = iArr;
        }
    }

    public static final class b extends Lambda implements lf.l<d0, AbstractC3250C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4463a = new b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final AbstractC3250C invoke(d0 d0Var) {
            return d0Var.getType();
        }
    }

    @Override // dg.j
    public j.b a(InterfaceC0748a superDescriptor, InterfaceC0748a subDescriptor, InterfaceC0752e interfaceC0752e) {
        kotlin.jvm.internal.l.f(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.l.f(subDescriptor, "subDescriptor");
        boolean z4 = subDescriptor instanceof Mf.e;
        j.b bVar = j.b.f21530c;
        if (!z4) {
            return bVar;
        }
        Mf.e eVar = (Mf.e) subDescriptor;
        if (!eVar.getTypeParameters().isEmpty()) {
            return bVar;
        }
        m.b bVarI = dg.m.i(superDescriptor, subDescriptor);
        if ((bVarI != null ? bVarI.c() : null) != null) {
            return bVar;
        }
        List<d0> listE = eVar.e();
        kotlin.jvm.internal.l.e(listE, "subDescriptor.valueParameters");
        Bg.y yVarI = Bg.w.I(Xe.u.N(listE), b.f4463a);
        AbstractC3250C abstractC3250C = eVar.f2383g;
        kotlin.jvm.internal.l.c(abstractC3250C);
        Bg.f fVarZ = Bg.q.z(Xe.k.B(new Bg.h[]{yVarI, new Bg.r(abstractC3250C, 0)}));
        Q q10 = eVar.f2385i;
        f.a aVar = new f.a(Bg.q.z(Xe.k.B(new Bg.h[]{fVarZ, Xe.u.N(Xe.m.B(q10 != null ? q10.getType() : null))})));
        while (aVar.hasNext()) {
            AbstractC3250C abstractC3250C2 = (AbstractC3250C) aVar.next();
            if (!abstractC3250C2.B0().isEmpty() && !(abstractC3250C2.G0() instanceof Pf.h)) {
                return bVar;
            }
        }
        InterfaceC0748a interfaceC0748aB = superDescriptor.b(m0.e(new Pf.f()));
        if (interfaceC0748aB == null) {
            return bVar;
        }
        if (interfaceC0748aB instanceof T) {
            T t10 = (T) interfaceC0748aB;
            List<Z> typeParameters = t10.getTypeParameters();
            kotlin.jvm.internal.l.e(typeParameters, "erasedSuper.typeParameters");
            if (!typeParameters.isEmpty()) {
                interfaceC0748aB = t10.P().o().build();
                kotlin.jvm.internal.l.c(interfaceC0748aB);
            }
        }
        m.b.a aVarC = dg.m.e.n(interfaceC0748aB, subDescriptor, false).c();
        kotlin.jvm.internal.l.e(aVarC, "DEFAULT.isOverridableByW…Descriptor, false).result");
        return a.f4462a[aVarC.ordinal()] == 1 ? j.b.f21529a : bVar;
    }

    @Override // dg.j
    public j.a b() {
        return j.a.b;
    }
}
