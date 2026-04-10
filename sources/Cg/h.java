package Cg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ h[] f1798a;

    static {
        h[] hVarArr = {new h("IGNORE_CASE", 0, 2), new h("MULTILINE", 1, 8), new h("LITERAL", 2, 16), new h("UNIX_LINES", 3, 1), new h("COMMENTS", 4, 4), new h("DOT_MATCHES_ALL", 5, 32), new h("CANON_EQ", 6, 128)};
        f1798a = hVarArr;
        Jg.i.l(hVarArr);
    }

    public h() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(String str, int i10, int i11) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f1798a.clone();
    }
}
