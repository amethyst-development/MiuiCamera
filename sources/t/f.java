package t;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f28397a;
    public static final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f[] f28398c;

    static {
        f fVar = new f("LINEAR", 0);
        f28397a = fVar;
        f fVar2 = new f("RADIAL", 1);
        b = fVar2;
        f28398c = new f[]{fVar, fVar2};
    }

    public f() {
        throw null;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f28398c.clone();
    }
}
