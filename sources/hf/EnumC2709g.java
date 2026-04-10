package hf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hf.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC2709g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2709g f22497a;
    public static final EnumC2709g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC2709g[] f22498c;

    static {
        EnumC2709g enumC2709g = new EnumC2709g("TOP_DOWN", 0);
        f22497a = enumC2709g;
        EnumC2709g enumC2709g2 = new EnumC2709g("BOTTOM_UP", 1);
        b = enumC2709g2;
        EnumC2709g[] enumC2709gArr = {enumC2709g, enumC2709g2};
        f22498c = enumC2709gArr;
        Jg.i.l(enumC2709gArr);
    }

    public EnumC2709g() {
        throw null;
    }

    public static EnumC2709g valueOf(String str) {
        return (EnumC2709g) Enum.valueOf(EnumC2709g.class, str);
    }

    public static EnumC2709g[] values() {
        return (EnumC2709g[]) f22498c.clone();
    }
}
