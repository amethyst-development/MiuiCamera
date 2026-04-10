package V1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: V1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC1050a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1050a f8920a;
    public static final EnumC1050a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1050a[] f8921c;

    static {
        EnumC1050a enumC1050a = new EnumC1050a("GRAY", 0);
        f8920a = enumC1050a;
        EnumC1050a enumC1050a2 = new EnumC1050a("TRANS", 1);
        b = enumC1050a2;
        f8921c = new EnumC1050a[]{enumC1050a, enumC1050a2};
    }

    public EnumC1050a() {
        throw null;
    }

    public static EnumC1050a valueOf(String str) {
        return (EnumC1050a) Enum.valueOf(EnumC1050a.class, str);
    }

    public static EnumC1050a[] values() {
        return (EnumC1050a[]) f8921c.clone();
    }
}
