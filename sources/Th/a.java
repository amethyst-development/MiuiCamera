package Th;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8715a;
    public static final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8716c;
    public static final a d;
    public static final /* synthetic */ a[] e;

    static {
        a aVar = new a("VERBOSE", 0);
        f8715a = aVar;
        a aVar2 = new a("DEBUG", 1);
        a aVar3 = new a("INFO", 2);
        b = aVar3;
        a aVar4 = new a("WARNING", 3);
        f8716c = aVar4;
        a aVar5 = new a("ERROR", 4);
        d = aVar5;
        e = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, new a("FATAL", 5)};
    }

    public a() {
        throw null;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) e.clone();
    }
}
