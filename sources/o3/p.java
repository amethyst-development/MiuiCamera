package o3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f27104a;
    public static final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f27105c;
    public static final p d;
    public static final /* synthetic */ p[] e;

    static {
        p pVar = new p("BASIC", 0);
        f27104a = pVar;
        p pVar2 = new p("MODULE", 1);
        b = pVar2;
        p pVar3 = new p("DYNAMIC", 2);
        f27105c = pVar3;
        p pVar4 = new p("UNSPECIFIED", 3);
        d = pVar4;
        e = new p[]{pVar, pVar2, pVar3, pVar4};
    }

    public p() {
        throw null;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) e.clone();
    }
}
