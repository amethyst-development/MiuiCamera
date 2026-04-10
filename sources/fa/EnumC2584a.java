package fa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fa.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC2584a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2584a f22138a;
    public static final EnumC2584a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC2584a f22139c;
    public static final EnumC2584a d;
    public static final EnumC2584a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC2584a f22140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC2584a[] f22141g;

    static {
        EnumC2584a enumC2584a = new EnumC2584a("DEVICE_PHONE_TYPE", 0);
        f22138a = enumC2584a;
        EnumC2584a enumC2584a2 = new EnumC2584a("DEVICE_REAR_PHONE_TYPE", 1);
        b = enumC2584a2;
        EnumC2584a enumC2584a3 = new EnumC2584a("DEVICE_FOLD_INSIDE_TYPE", 2);
        f22139c = enumC2584a3;
        EnumC2584a enumC2584a4 = new EnumC2584a("DEVICE_FLIP_TYPE", 3);
        d = enumC2584a4;
        EnumC2584a enumC2584a5 = new EnumC2584a("DEVICE_FOLD_OUTSIDE_TYPE", 4);
        e = enumC2584a5;
        EnumC2584a enumC2584a6 = new EnumC2584a("DEVICE_INDEPENDENT_REAR_PHONE_TYPE", 5);
        f22140f = enumC2584a6;
        f22141g = new EnumC2584a[]{enumC2584a, enumC2584a2, enumC2584a3, enumC2584a4, enumC2584a5, enumC2584a6};
    }

    public EnumC2584a() {
        throw null;
    }

    public static EnumC2584a valueOf(String str) {
        return (EnumC2584a) Enum.valueOf(EnumC2584a.class, str);
    }

    public static EnumC2584a[] values() {
        return (EnumC2584a[]) f22141g.clone();
    }
}
