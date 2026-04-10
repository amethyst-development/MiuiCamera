package De;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f1974a;
    public static final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ e[] f1975c;

    static {
        e eVar = new e("TEXTURE_2D", 0);
        f1974a = eVar;
        e eVar2 = new e("TEXTURE_OES", 1);
        b = eVar2;
        f1975c = new e[]{eVar, eVar2};
    }

    public e() {
        throw null;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f1975c.clone();
    }
}
