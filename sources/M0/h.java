package M0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f5077a;
    public static final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f5078c;
    public static final /* synthetic */ h[] d;

    static {
        h hVar = new h("INDEX_0", 0);
        f5077a = hVar;
        h hVar2 = new h("INDEX_1", 1);
        b = hVar2;
        h hVar3 = new h("INDEX_2", 2);
        f5078c = hVar3;
        d = new h[]{hVar, hVar2, hVar3};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) d.clone();
    }
}
