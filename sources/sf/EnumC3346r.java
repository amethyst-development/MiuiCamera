package sf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sf.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC3346r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3346r f28343a;
    public static final EnumC3346r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3346r f28344c;
    public static final /* synthetic */ EnumC3346r[] d;

    static {
        EnumC3346r enumC3346r = new EnumC3346r("INVARIANT", 0);
        f28343a = enumC3346r;
        EnumC3346r enumC3346r2 = new EnumC3346r("IN", 1);
        b = enumC3346r2;
        EnumC3346r enumC3346r3 = new EnumC3346r("OUT", 2);
        f28344c = enumC3346r3;
        EnumC3346r[] enumC3346rArr = {enumC3346r, enumC3346r2, enumC3346r3};
        d = enumC3346rArr;
        Jg.i.l(enumC3346rArr);
    }

    public EnumC3346r() {
        throw null;
    }

    public static EnumC3346r valueOf(String str) {
        return (EnumC3346r) Enum.valueOf(EnumC3346r.class, str);
    }

    public static EnumC3346r[] values() {
        return (EnumC3346r[]) d.clone();
    }
}
