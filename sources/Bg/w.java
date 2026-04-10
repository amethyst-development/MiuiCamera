package Bg;

import Bg.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class w extends q {
    public static <T> int C(h<? extends T> hVar) {
        Iterator<? extends T> it = hVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        return i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Bg.h<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> h<T> D(h<? extends T> hVar, int i10) {
        if (i10 >= 0) {
            return i10 == 0 ? hVar : hVar instanceof c ? ((c) hVar).a(i10) : new b(hVar, i10);
        }
        throw new IllegalArgumentException(K2.j.g(i10, "Requested element count ", " is less than zero.").toString());
    }

    public static e E(h hVar, lf.l predicate) {
        kotlin.jvm.internal.l.f(predicate, "predicate");
        return new e(hVar, true, predicate);
    }

    public static e F(h hVar, lf.l predicate) {
        kotlin.jvm.internal.l.f(predicate, "predicate");
        return new e(hVar, false, predicate);
    }

    public static Object G(e eVar) {
        e.a aVar = new e.a(eVar);
        if (aVar.hasNext()) {
            return aVar.next();
        }
        return null;
    }

    public static f H(h hVar, lf.l transform) {
        kotlin.jvm.internal.l.f(transform, "transform");
        return new f(hVar, transform, v.f1273a);
    }

    public static y I(h hVar, lf.l transform) {
        kotlin.jvm.internal.l.f(hVar, "<this>");
        kotlin.jvm.internal.l.f(transform, "transform");
        return new y(hVar, transform);
    }

    public static e J(h hVar, lf.l transform) {
        kotlin.jvm.internal.l.f(transform, "transform");
        return F(new y(hVar, transform), new t(0));
    }

    public static <T> List<T> K(h<? extends T> hVar) {
        kotlin.jvm.internal.l.f(hVar, "<this>");
        Iterator<? extends T> it = hVar.iterator();
        if (!it.hasNext()) {
            return Xe.w.f10168a;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return l.q(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
