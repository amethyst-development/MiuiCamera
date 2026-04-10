package b7;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<String> f11445a;
        public final Set<String> b;

        public a(Set<String> set, Set<String> set2) {
            this.f11445a = set == null ? Collections.emptySet() : set;
            this.b = set2;
        }

        public final boolean a(Object obj) {
            Set<String> set = this.b;
            return !(set == null || set.contains(obj)) || this.f11445a.contains(obj);
        }
    }

    public static a a(Set<String> set, Set<String> set2) {
        if (set2 == null && (set == null || set.isEmpty())) {
            return null;
        }
        return new a(set, set2);
    }

    public static boolean b(Object obj, Collection<String> collection, Collection<String> collection2) {
        if (collection == null && collection2 == null) {
            return false;
        }
        return collection2 == null ? collection.contains(obj) : collection == null ? !collection2.contains(obj) : !collection2.contains(obj) || collection.contains(obj);
    }
}
