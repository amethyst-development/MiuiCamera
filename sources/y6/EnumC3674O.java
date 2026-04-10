package y6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: y6.O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3674O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3674O f30259a;
    public static final EnumC3674O b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC3674O[] f30260c;

    static {
        EnumC3674O enumC3674O = new EnumC3674O("TRUE", 0);
        f30259a = enumC3674O;
        EnumC3674O enumC3674O2 = new EnumC3674O("FALSE", 1);
        EnumC3674O enumC3674O3 = new EnumC3674O(com.android.camera.data.data.c.VALUE_SELECT_DEFAULT, 2);
        b = enumC3674O3;
        f30260c = new EnumC3674O[]{enumC3674O, enumC3674O2, enumC3674O3};
    }

    public EnumC3674O() {
        throw null;
    }

    public static EnumC3674O valueOf(String str) {
        return (EnumC3674O) Enum.valueOf(EnumC3674O.class, str);
    }

    public static EnumC3674O[] values() {
        return (EnumC3674O[]) f30260c.clone();
    }

    public final Boolean a() {
        if (this == b) {
            return null;
        }
        return this == f30259a ? Boolean.TRUE : Boolean.FALSE;
    }
}
