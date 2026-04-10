package Lf;

import Cf.m;
import Cf.n;
import Xe.G;
import Xe.q;
import Xe.y;
import ag.C1195b;
import ag.C1199f;
import fg.C2605b;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f4976a = G.L(new We.j("PACKAGE", EnumSet.noneOf(n.class)), new We.j("TYPE", EnumSet.of(n.CLASS, n.FILE)), new We.j("ANNOTATION_TYPE", EnumSet.of(n.ANNOTATION_CLASS)), new We.j("TYPE_PARAMETER", EnumSet.of(n.TYPE_PARAMETER)), new We.j("FIELD", EnumSet.of(n.FIELD)), new We.j("LOCAL_VARIABLE", EnumSet.of(n.LOCAL_VARIABLE)), new We.j("PARAMETER", EnumSet.of(n.VALUE_PARAMETER)), new We.j("CONSTRUCTOR", EnumSet.of(n.CONSTRUCTOR)), new We.j("METHOD", EnumSet.of(n.FUNCTION, n.PROPERTY_GETTER, n.PROPERTY_SETTER)), new We.j("TYPE_USE", EnumSet.of(n.TYPE)));
    public static final Object b = G.L(new We.j("RUNTIME", m.f1747a), new We.j("CLASS", m.b), new We.j("SOURCE", m.f1748c));

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public static C2605b a(List arguments) {
        l.f(arguments, "arguments");
        ArrayList arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof Rf.m) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) f4976a.get(((Rf.m) it.next()).c().b());
            if (iterable == null) {
                iterable = y.f10170a;
            }
            q.H(arrayList2, iterable);
        }
        ArrayList arrayList3 = new ArrayList(Xe.m.y(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new fg.j(C1195b.j(m.a.f30501u), C1199f.f(((n) it2.next()).name())));
        }
        return new C2605b(arrayList3, d.f4975a);
    }
}
