package We;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f9908a;
    public static final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f9909c;
    public static final /* synthetic */ g[] d;

    static {
        g gVar = new g("SYNCHRONIZED", 0);
        f9908a = gVar;
        g gVar2 = new g("PUBLICATION", 1);
        b = gVar2;
        g gVar3 = new g("NONE", 2);
        f9909c = gVar3;
        g[] gVarArr = {gVar, gVar2, gVar3};
        d = gVarArr;
        Jg.i.l(gVarArr);
    }

    public g() {
        throw null;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) d.clone();
    }
}
