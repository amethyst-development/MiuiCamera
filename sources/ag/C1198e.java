package ag;

import Cg.m;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: ag.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1198e {
    public static final C1196c a(C1196c c1196c, C1196c prefix) {
        l.f(c1196c, "<this>");
        l.f(prefix, "prefix");
        if (!c1196c.equals(prefix) && !prefix.d()) {
            String strB = c1196c.b();
            String strB2 = prefix.b();
            if (!m.P(strB, strB2, false) || strB.charAt(strB2.length()) != '.') {
                return c1196c;
            }
        }
        if (prefix.d()) {
            return c1196c;
        }
        if (c1196c.equals(prefix)) {
            C1196c ROOT = C1196c.f10863c;
            l.e(ROOT, "ROOT");
            return ROOT;
        }
        String strSubstring = c1196c.b().substring(prefix.b().length() + 1);
        l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        return new C1196c(strSubstring);
    }
}
