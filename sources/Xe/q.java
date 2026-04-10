package Xe;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import rf.C3246d;

/* JADX INFO: loaded from: classes6.dex */
public class q extends p {
    public static final int F(H h10, int i10) {
        if (i10 >= 0 && i10 <= m.z(h10)) {
            return m.z(h10) - i10;
        }
        StringBuilder sbG = Mf.f.g(i10, "Element index ", " must be in range [");
        sbG.append(new C3246d(0, m.z(h10), 1));
        sbG.append("].");
        throw new IndexOutOfBoundsException(sbG.toString());
    }

    public static final int G(H h10, int i10) {
        if (i10 >= 0 && i10 <= h10.size()) {
            return h10.size() - i10;
        }
        StringBuilder sbG = Mf.f.g(i10, "Position index ", " must be in range [");
        sbG.append(new C3246d(0, h10.size(), 1));
        sbG.append("].");
        throw new IndexOutOfBoundsException(sbG.toString());
    }

    public static void H(Collection collection, Iterable elements) {
        kotlin.jvm.internal.l.f(collection, "<this>");
        kotlin.jvm.internal.l.f(elements, "elements");
        if (elements instanceof Collection) {
            collection.addAll((Collection) elements);
            return;
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static void I(Collection collection, Object[] elements) {
        kotlin.jvm.internal.l.f(collection, "<this>");
        kotlin.jvm.internal.l.f(elements, "elements");
        collection.addAll(Jg.i.b(elements));
    }

    public static void J(ArrayList arrayList, lf.l predicate) {
        int iZ;
        kotlin.jvm.internal.l.f(arrayList, "<this>");
        kotlin.jvm.internal.l.f(predicate, "predicate");
        int iZ2 = m.z(arrayList);
        int i10 = 0;
        if (iZ2 >= 0) {
            int i11 = 0;
            while (true) {
                Object obj = arrayList.get(i10);
                if (!((Boolean) predicate.invoke(obj)).booleanValue()) {
                    if (i11 != i10) {
                        arrayList.set(i11, obj);
                    }
                    i11++;
                }
                if (i10 == iZ2) {
                    break;
                } else {
                    i10++;
                }
            }
            i10 = i11;
        }
        if (i10 >= arrayList.size() || i10 > (iZ = m.z(arrayList))) {
            return;
        }
        while (true) {
            arrayList.remove(iZ);
            if (iZ == i10) {
                return;
            } else {
                iZ--;
            }
        }
    }

    public static void K(List list) {
        kotlin.jvm.internal.l.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        list.remove(m.z(list));
    }

    public static void L(List list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static void M(List list, Comparator comparator) {
        kotlin.jvm.internal.l.f(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
