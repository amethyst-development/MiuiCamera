package i;

import h.C2661c;

/* JADX INFO: renamed from: i.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2728e {
    public static void a(String str) throws C2661c {
        if (str == null || str.length() == 0) {
            throw new C2661c("Empty array name", 4);
        }
    }

    public static void b(String str) throws C2661c {
        if (str == null || str.length() == 0) {
            throw new C2661c("Empty property name", 4);
        }
    }

    public static void c(String str) throws C2661c {
        if (str == null || str.length() == 0) {
            throw new C2661c("Empty schema namespace URI", 4);
        }
    }
}
