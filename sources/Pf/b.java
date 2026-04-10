package Pf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7938a;
    public static final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f7939c;
    public static final /* synthetic */ b[] d;

    static {
        b bVar = new b("INFLEXIBLE", 0);
        f7938a = bVar;
        b bVar2 = new b("FLEXIBLE_UPPER_BOUND", 1);
        b = bVar2;
        b bVar3 = new b("FLEXIBLE_LOWER_BOUND", 2);
        f7939c = bVar3;
        d = new b[]{bVar, bVar2, bVar3};
    }

    public b() {
        throw null;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) d.clone();
    }
}
