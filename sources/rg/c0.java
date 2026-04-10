package rg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c0 extends i0 {
    public static final a b = new a();

    public static final class a {
        public final i0 a(a0 typeConstructor, List<? extends f0> arguments) {
            kotlin.jvm.internal.l.f(typeConstructor, "typeConstructor");
            kotlin.jvm.internal.l.f(arguments, "arguments");
            List<Bf.Z> parameters = typeConstructor.getParameters();
            kotlin.jvm.internal.l.e(parameters, "typeConstructor.parameters");
            Bf.Z z4 = (Bf.Z) Xe.u.d0(parameters);
            if (z4 == null || !z4.z()) {
                return new C3278z((Bf.Z[]) parameters.toArray(new Bf.Z[0]), (f0[]) arguments.toArray(new f0[0]), false);
            }
            List<Bf.Z> parameters2 = typeConstructor.getParameters();
            kotlin.jvm.internal.l.e(parameters2, "typeConstructor.parameters");
            List<Bf.Z> list = parameters2;
            ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Bf.Z) it.next()).i());
            }
            return new b0(Xe.G.P(Xe.u.y0(arrayList, arguments)), false);
        }
    }

    @Override // rg.i0
    public final f0 d(AbstractC3250C abstractC3250C) {
        return g(abstractC3250C.D0());
    }

    public abstract f0 g(a0 a0Var);
}
