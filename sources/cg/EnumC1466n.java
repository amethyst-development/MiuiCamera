package cg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cg.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC1466n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1466n f11929a;
    public static final EnumC1466n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC1466n f11930c;
    public static final /* synthetic */ EnumC1466n[] d;

    static {
        EnumC1466n enumC1466n = new EnumC1466n("ALL", 0);
        f11929a = enumC1466n;
        EnumC1466n enumC1466n2 = new EnumC1466n("ONLY_NON_SYNTHESIZED", 1);
        b = enumC1466n2;
        EnumC1466n enumC1466n3 = new EnumC1466n("NONE", 2);
        f11930c = enumC1466n3;
        d = new EnumC1466n[]{enumC1466n, enumC1466n2, enumC1466n3};
    }

    public EnumC1466n() {
        throw null;
    }

    public static EnumC1466n valueOf(String str) {
        return (EnumC1466n) Enum.valueOf(EnumC1466n.class, str);
    }

    public static EnumC1466n[] values() {
        return (EnumC1466n[]) d.clone();
    }
}
