package De;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f1936a;
    public static final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f1937c;
    public static final /* synthetic */ b[] d;

    static {
        b bVar = new b("MIRROR_TYPE_DEFAULT", 0);
        f1936a = bVar;
        b bVar2 = new b("MIRROR_TYPE_X", 1);
        b = bVar2;
        b bVar3 = new b("MIRROR_TYPE_Y", 2);
        f1937c = bVar3;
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
