package Be;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f1180a;
    public static final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ m[] f1181c;

    static {
        m mVar = new m("UN_INIT", 0);
        f1180a = mVar;
        m mVar2 = new m("READY", 1);
        b = mVar2;
        f1181c = new m[]{mVar, mVar2};
    }

    public m() {
        throw null;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f1181c.clone();
    }
}
