package L2;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class o<T> implements Comparator {
    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r11v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t10, T t11) {
        String name = ((File) t10).getName();
        kotlin.jvm.internal.l.e(name, "getName(...)");
        String strSubstring = name.substring(0, 14);
        kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        Long lF = Cg.l.F(Cg.m.N(strSubstring, "_", ""));
        Long lValueOf = Long.valueOf(lF != null ? lF.longValue() : 0L);
        String name2 = ((File) t11).getName();
        kotlin.jvm.internal.l.e(name2, "getName(...)");
        String strSubstring2 = name2.substring(0, 14);
        kotlin.jvm.internal.l.e(strSubstring2, "substring(...)");
        Long lF2 = Cg.l.F(Cg.m.N(strSubstring2, "_", ""));
        return Ti.b.c(lValueOf, Long.valueOf(lF2 != null ? lF2.longValue() : 0L));
    }
}
