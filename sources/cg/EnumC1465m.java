package cg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cg.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC1465m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1465m f11927a;
    public static final EnumC1465m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1465m[] f11928c;

    static {
        EnumC1465m enumC1465m = new EnumC1465m("RENDER_OVERRIDE", 0);
        f11927a = enumC1465m;
        EnumC1465m enumC1465m2 = new EnumC1465m("RENDER_OPEN", 1);
        b = enumC1465m2;
        f11928c = new EnumC1465m[]{enumC1465m, enumC1465m2, new EnumC1465m("RENDER_OPEN_OVERRIDE", 2)};
    }

    public EnumC1465m() {
        throw null;
    }

    public static EnumC1465m valueOf(String str) {
        return (EnumC1465m) Enum.valueOf(EnumC1465m.class, str);
    }

    public static EnumC1465m[] values() {
        return (EnumC1465m[]) f11928c.clone();
    }
}
