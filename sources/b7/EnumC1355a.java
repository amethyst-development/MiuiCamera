package b7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: b7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC1355a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1355a f11422a;
    public static final EnumC1355a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC1355a f11423c;
    public static final /* synthetic */ EnumC1355a[] d;

    static {
        EnumC1355a enumC1355a = new EnumC1355a("ALWAYS_NULL", 0);
        f11422a = enumC1355a;
        EnumC1355a enumC1355a2 = new EnumC1355a("CONSTANT", 1);
        b = enumC1355a2;
        EnumC1355a enumC1355a3 = new EnumC1355a("DYNAMIC", 2);
        f11423c = enumC1355a3;
        d = new EnumC1355a[]{enumC1355a, enumC1355a2, enumC1355a3};
    }

    public EnumC1355a() {
        throw null;
    }

    public static EnumC1355a valueOf(String str) {
        return (EnumC1355a) Enum.valueOf(EnumC1355a.class, str);
    }

    public static EnumC1355a[] values() {
        return (EnumC1355a[]) d.clone();
    }
}
