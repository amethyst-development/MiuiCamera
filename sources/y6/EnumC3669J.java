package y6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: y6.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3669J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3669J f30254a;
    public static final EnumC3669J b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3669J f30255c;
    public static final EnumC3669J d;
    public static final /* synthetic */ EnumC3669J[] e;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC3669J EF0;

    static {
        EnumC3669J enumC3669J = new EnumC3669J("SET", 0);
        EnumC3669J enumC3669J2 = new EnumC3669J("SKIP", 1);
        f30254a = enumC3669J2;
        EnumC3669J enumC3669J3 = new EnumC3669J("FAIL", 2);
        b = enumC3669J3;
        EnumC3669J enumC3669J4 = new EnumC3669J("AS_EMPTY", 3);
        f30255c = enumC3669J4;
        EnumC3669J enumC3669J5 = new EnumC3669J(com.android.camera.data.data.c.VALUE_SELECT_DEFAULT, 4);
        d = enumC3669J5;
        e = new EnumC3669J[]{enumC3669J, enumC3669J2, enumC3669J3, enumC3669J4, enumC3669J5};
    }

    public EnumC3669J() {
        throw null;
    }

    public static EnumC3669J valueOf(String str) {
        return (EnumC3669J) Enum.valueOf(EnumC3669J.class, str);
    }

    public static EnumC3669J[] values() {
        return (EnumC3669J[]) e.clone();
    }
}
