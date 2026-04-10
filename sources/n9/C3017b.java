package n9;

import java.util.Comparator;

/* JADX INFO: renamed from: n9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3017b<T> implements Comparator {
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t10, T t11) {
        return Ti.b.c(Integer.valueOf((((Number) t10).intValue() >> 16) & 255), Integer.valueOf((((Number) t11).intValue() >> 16) & 255));
    }
}
