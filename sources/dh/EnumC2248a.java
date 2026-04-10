package dh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: dh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC2248a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2248a f21543a;
    public static final EnumC2248a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC2248a f21544c;
    public static final /* synthetic */ EnumC2248a[] d;

    static {
        EnumC2248a enumC2248a = new EnumC2248a("VERTICAL", 0);
        f21543a = enumC2248a;
        EnumC2248a enumC2248a2 = new EnumC2248a("HORIZONTAL", 1);
        b = enumC2248a2;
        EnumC2248a enumC2248a3 = new EnumC2248a("GRID", 2);
        f21544c = enumC2248a3;
        d = new EnumC2248a[]{enumC2248a, enumC2248a2, enumC2248a3};
    }

    public EnumC2248a() {
        throw null;
    }

    public static EnumC2248a valueOf(String str) {
        return (EnumC2248a) Enum.valueOf(EnumC2248a.class, str);
    }

    public static EnumC2248a[] values() {
        return (EnumC2248a[]) d.clone();
    }
}
