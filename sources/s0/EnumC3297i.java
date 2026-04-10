package s0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: s0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3297i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3297i f28119a;
    public static final EnumC3297i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3297i f28120c;
    public static final EnumC3297i d;
    public static final EnumC3297i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public static final EnumC3297i f28121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public static final EnumC3297i f28122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumC3297i[] f28123h;

    static {
        EnumC3297i enumC3297i = new EnumC3297i("NORMAL", 0);
        f28119a = enumC3297i;
        EnumC3297i enumC3297i2 = new EnumC3297i("PAD", 1);
        b = enumC3297i2;
        EnumC3297i enumC3297i3 = new EnumC3297i("FOLD", 2);
        f28120c = enumC3297i3;
        EnumC3297i enumC3297i4 = new EnumC3297i("SIMPLE", 3);
        d = enumC3297i4;
        EnumC3297i enumC3297i5 = new EnumC3297i("SECOND_SCREEN", 4);
        e = enumC3297i5;
        EnumC3297i enumC3297i6 = new EnumC3297i("LEGACY_FOLD_THIN", 5);
        f28121f = enumC3297i6;
        EnumC3297i enumC3297i7 = new EnumC3297i("LEGACY_FOLD_FAT", 6);
        f28122g = enumC3297i7;
        f28123h = new EnumC3297i[]{enumC3297i, enumC3297i2, enumC3297i3, enumC3297i4, enumC3297i5, enumC3297i6, enumC3297i7};
    }

    public EnumC3297i() {
        throw null;
    }

    public static EnumC3297i valueOf(String str) {
        return (EnumC3297i) Enum.valueOf(EnumC3297i.class, str);
    }

    public static EnumC3297i[] values() {
        return (EnumC3297i[]) f28123h.clone();
    }
}
