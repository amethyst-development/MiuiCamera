package zd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f30761a;
    public static final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f30762c;
    public static final /* synthetic */ b[] d;

    static {
        b bVar = new b("MISMATCH", 0);
        f30761a = bVar;
        b bVar2 = new b("NON_DOWNLOAD", 1);
        b bVar3 = new b("DOWNLOADING", 2);
        b = bVar3;
        b bVar4 = new b("FINISHED", 3);
        f30762c = bVar4;
        d = new b[]{bVar, bVar2, bVar3, bVar4};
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
