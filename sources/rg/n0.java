package rg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0 f28027a;
    public static final n0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ n0[] f28028c;

    static {
        n0 n0Var = new n0("SUPERTYPE", 0);
        f28027a = n0Var;
        n0 n0Var2 = new n0("COMMON", 1);
        b = n0Var2;
        f28028c = new n0[]{n0Var, n0Var2};
    }

    public n0() {
        throw null;
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) f28028c.clone();
    }
}
