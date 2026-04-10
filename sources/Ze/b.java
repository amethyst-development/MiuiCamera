package Ze;

import java.util.Comparator;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Comparator<Comparable<? super Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10606a = new b();

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public final int compare(Comparable<? super Object> comparable, Comparable<? super Object> comparable2) {
        Comparable<? super Object> a10 = comparable;
        Comparable<? super Object> b = comparable2;
        l.f(a10, "a");
        l.f(b, "b");
        return b.compareTo(a10);
    }

    /* JADX DEBUG: Return type fixed from 'java.util.Comparator<java.lang.Comparable<java.lang.Object>>' to match base method */
    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return a.f10605a;
    }
}
