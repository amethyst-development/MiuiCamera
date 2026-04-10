package L6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f4764a;
    public static final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f4765c;
    public static final b d;
    public static final /* synthetic */ b[] e;

    static {
        b bVar = new b("Fail", 0);
        f4764a = bVar;
        b bVar2 = new b("TryConvert", 1);
        b = bVar2;
        b bVar3 = new b("AsNull", 2);
        f4765c = bVar3;
        b bVar4 = new b("AsEmpty", 3);
        d = bVar4;
        e = new b[]{bVar, bVar2, bVar3, bVar4};
    }

    public b() {
        throw null;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) e.clone();
    }
}
