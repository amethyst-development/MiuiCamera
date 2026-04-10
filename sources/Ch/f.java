package Ch;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f1816a;
    public static final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f1817c;
    public static final /* synthetic */ f[] d;

    static {
        f fVar = new f("NON_SUPPORT", 0);
        f1816a = fVar;
        f fVar2 = new f("NOT_CHECKED", 1);
        b = fVar2;
        f fVar3 = new f("CHECKED", 2);
        f1817c = fVar3;
        d = new f[]{fVar, fVar2, fVar3};
    }

    public f() {
        throw null;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) d.clone();
    }
}
