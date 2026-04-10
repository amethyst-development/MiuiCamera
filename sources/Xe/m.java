package Xe;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class m extends Bg.l {
    public static List A(Object... elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        return elements.length > 0 ? Jg.i.b(elements) : w.f10168a;
    }

    public static List B(Object obj) {
        return obj != null ? Bg.l.q(obj) : w.f10168a;
    }

    public static ArrayList C(Object... elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new C1127g(elements, true));
    }

    public static final List D(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : Bg.l.q(list.get(0)) : w.f10168a;
    }

    public static void E() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static ArrayList x(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C1127g(objArr, true));
    }

    public static <T> int y(Iterable<? extends T> iterable, int i10) {
        kotlin.jvm.internal.l.f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i10;
    }

    public static int z(List list) {
        kotlin.jvm.internal.l.f(list, "<this>");
        return list.size() - 1;
    }
}
