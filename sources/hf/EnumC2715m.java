package hf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hf.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC2715m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2715m f22504a;
    public static final /* synthetic */ EnumC2715m[] b;

    static {
        EnumC2715m enumC2715m = new EnumC2715m("SKIP", 0);
        EnumC2715m enumC2715m2 = new EnumC2715m("TERMINATE", 1);
        f22504a = enumC2715m2;
        EnumC2715m[] enumC2715mArr = {enumC2715m, enumC2715m2};
        b = enumC2715mArr;
        Jg.i.l(enumC2715mArr);
    }

    public EnumC2715m() {
        throw null;
    }

    public static EnumC2715m valueOf(String str) {
        return (EnumC2715m) Enum.valueOf(EnumC2715m.class, str);
    }

    public static EnumC2715m[] values() {
        return (EnumC2715m[]) b.clone();
    }
}
