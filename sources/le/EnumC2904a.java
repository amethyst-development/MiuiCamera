package le;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: le.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC2904a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2904a f23875a;
    public static final EnumC2904a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC2904a f23876c;
    public static final EnumC2904a d;
    public static final EnumC2904a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC2904a f23877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC2904a[] f23878g;

    static {
        EnumC2904a enumC2904a = new EnumC2904a("COMPLETED", 0);
        f23875a = enumC2904a;
        EnumC2904a enumC2904a2 = new EnumC2904a("ERROR", 1);
        b = enumC2904a2;
        EnumC2904a enumC2904a3 = new EnumC2904a("CANCELED", 2);
        f23876c = enumC2904a3;
        EnumC2904a enumC2904a4 = new EnumC2904a("FILE_BUSY", 3);
        d = enumC2904a4;
        EnumC2904a enumC2904a5 = new EnumC2904a("SAME_TASK_BUSY", 4);
        e = enumC2904a5;
        EnumC2904a enumC2904a6 = new EnumC2904a("PRE_ALLOCATE_FAILED", 5);
        f23877f = enumC2904a6;
        f23878g = new EnumC2904a[]{enumC2904a, enumC2904a2, enumC2904a3, enumC2904a4, enumC2904a5, enumC2904a6};
    }

    public EnumC2904a() {
        throw null;
    }

    public static EnumC2904a valueOf(String str) {
        return (EnumC2904a) Enum.valueOf(EnumC2904a.class, str);
    }

    public static EnumC2904a[] values() {
        return (EnumC2904a[]) f23878g.clone();
    }
}
