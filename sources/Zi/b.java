package Zi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10640a;
    public static final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b[] f10641c;

    static {
        b bVar = new b("ACCESSED", 0);
        f10640a = bVar;
        b bVar2 = new b("CREATED", 1);
        b = bVar2;
        f10641c = new b[]{bVar, bVar2};
    }

    public b() {
        throw null;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f10641c.clone();
    }
}
