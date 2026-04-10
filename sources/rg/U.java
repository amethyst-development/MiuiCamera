package rg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f27988a;
    public final Bf.Y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<f0> f27989c;
    public final Map<Bf.Z, f0> d;

    public static final class a {
        public static U a(U u10, Bf.Y typeAliasDescriptor, List arguments) {
            kotlin.jvm.internal.l.f(typeAliasDescriptor, "typeAliasDescriptor");
            kotlin.jvm.internal.l.f(arguments, "arguments");
            List<Bf.Z> parameters = typeAliasDescriptor.i().getParameters();
            kotlin.jvm.internal.l.e(parameters, "typeAliasDescriptor.typeConstructor.parameters");
            List<Bf.Z> list = parameters;
            ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Bf.Z) it.next()).a());
            }
            return new U(u10, typeAliasDescriptor, arguments, Xe.G.P(Xe.u.y0(arrayList, arguments)));
        }
    }

    public U(U u10, Bf.Y y10, List list, Map map) {
        this.f27988a = u10;
        this.b = y10;
        this.f27989c = list;
        this.d = map;
    }

    public final boolean a(Bf.Y descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        if (!kotlin.jvm.internal.l.a(this.b, descriptor)) {
            U u10 = this.f27988a;
            if (!(u10 != null ? u10.a(descriptor) : false)) {
                return false;
            }
        }
        return true;
    }
}
