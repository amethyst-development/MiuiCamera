package cg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cg.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC1467o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1467o f11931a;
    public static final EnumC1467o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1467o[] f11932c;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1467o EF0;

    static {
        EnumC1467o enumC1467o = new EnumC1467o("PRETTY", 0);
        EnumC1467o enumC1467o2 = new EnumC1467o("DEBUG", 1);
        f11931a = enumC1467o2;
        EnumC1467o enumC1467o3 = new EnumC1467o("NONE", 2);
        b = enumC1467o3;
        f11932c = new EnumC1467o[]{enumC1467o, enumC1467o2, enumC1467o3};
    }

    public EnumC1467o() {
        throw null;
    }

    public static EnumC1467o valueOf(String str) {
        return (EnumC1467o) Enum.valueOf(EnumC1467o.class, str);
    }

    public static EnumC1467o[] values() {
        return (EnumC1467o[]) f11932c.clone();
    }
}
