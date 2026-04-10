package bi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bi.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC1403a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1403a f11571a;
    public static final EnumC1403a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1403a[] f11572c;

    static {
        EnumC1403a enumC1403a = new EnumC1403a("ALERT_MODE", 0);
        f11571a = enumC1403a;
        EnumC1403a enumC1403a2 = new EnumC1403a("ARROW_MODE", 1);
        b = enumC1403a2;
        f11572c = new EnumC1403a[]{enumC1403a, enumC1403a2};
    }

    public EnumC1403a() {
        throw null;
    }

    public static EnumC1403a valueOf(String str) {
        return (EnumC1403a) Enum.valueOf(EnumC1403a.class, str);
    }

    public static EnumC1403a[] values() {
        return (EnumC1403a[]) f11572c.clone();
    }
}
