package kg;

import ag.C1199f;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class k {
    public static final HashSet a(Iterable iterable) {
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set<C1199f> setF = ((i) it.next()).f();
            if (setF == null) {
                return null;
            }
            Xe.q.H(hashSet, setF);
        }
        return hashSet;
    }
}
