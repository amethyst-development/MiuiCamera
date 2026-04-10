package sf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sf.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC3347s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3347s f28345a;
    public static final EnumC3347s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3347s f28346c;
    public static final EnumC3347s d;
    public static final /* synthetic */ EnumC3347s[] e;

    static {
        EnumC3347s enumC3347s = new EnumC3347s("PUBLIC", 0);
        f28345a = enumC3347s;
        EnumC3347s enumC3347s2 = new EnumC3347s("PROTECTED", 1);
        b = enumC3347s2;
        EnumC3347s enumC3347s3 = new EnumC3347s("INTERNAL", 2);
        f28346c = enumC3347s3;
        EnumC3347s enumC3347s4 = new EnumC3347s("PRIVATE", 3);
        d = enumC3347s4;
        EnumC3347s[] enumC3347sArr = {enumC3347s, enumC3347s2, enumC3347s3, enumC3347s4};
        e = enumC3347sArr;
        Jg.i.l(enumC3347sArr);
    }

    public EnumC3347s() {
        throw null;
    }

    public static EnumC3347s valueOf(String str) {
        return (EnumC3347s) Enum.valueOf(EnumC3347s.class, str);
    }

    public static EnumC3347s[] values() {
        return (EnumC3347s[]) e.clone();
    }
}
