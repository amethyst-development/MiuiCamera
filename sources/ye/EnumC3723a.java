package ye;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ye.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC3723a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3723a f30414a;
    public static final EnumC3723a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3723a f30415c;
    public static final /* synthetic */ EnumC3723a[] d;

    static {
        EnumC3723a enumC3723a = new EnumC3723a("LEN_SHORT", 0);
        f30414a = enumC3723a;
        EnumC3723a enumC3723a2 = new EnumC3723a("LEN_MEDIUM", 1);
        b = enumC3723a2;
        EnumC3723a enumC3723a3 = new EnumC3723a("LEN_LONG", 2);
        f30415c = enumC3723a3;
        d = new EnumC3723a[]{enumC3723a, enumC3723a2, enumC3723a3};
    }

    public EnumC3723a() {
        throw null;
    }

    public static EnumC3723a valueOf(String str) {
        return (EnumC3723a) Enum.valueOf(EnumC3723a.class, str);
    }

    public static EnumC3723a[] values() {
        return (EnumC3723a[]) d.clone();
    }
}
