package y6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: y6.P, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3675P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3675P f30261a;
    public static final EnumC3675P b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC3675P[] f30262c;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC3675P EF0;

    static {
        EnumC3675P enumC3675P = new EnumC3675P("GETTER", 0);
        EnumC3675P enumC3675P2 = new EnumC3675P("SETTER", 1);
        EnumC3675P enumC3675P3 = new EnumC3675P("CREATOR", 2);
        EnumC3675P enumC3675P4 = new EnumC3675P("FIELD", 3);
        f30261a = enumC3675P4;
        EnumC3675P enumC3675P5 = new EnumC3675P("IS_GETTER", 4);
        EnumC3675P enumC3675P6 = new EnumC3675P("NONE", 5);
        EnumC3675P enumC3675P7 = new EnumC3675P("ALL", 6);
        b = enumC3675P7;
        f30262c = new EnumC3675P[]{enumC3675P, enumC3675P2, enumC3675P3, enumC3675P4, enumC3675P5, enumC3675P6, enumC3675P7};
    }

    public EnumC3675P() {
        throw null;
    }

    public static EnumC3675P valueOf(String str) {
        return (EnumC3675P) Enum.valueOf(EnumC3675P.class, str);
    }

    public static EnumC3675P[] values() {
        return (EnumC3675P[]) f30262c.clone();
    }
}
