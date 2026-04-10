package L0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: L0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0933z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0933z f4625a;
    public static final EnumC0933z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC0933z f4626c;
    public static final /* synthetic */ EnumC0933z[] d;

    static {
        EnumC0933z enumC0933z = new EnumC0933z("FACE_FRONT", 0);
        f4625a = enumC0933z;
        EnumC0933z enumC0933z2 = new EnumC0933z("FACE_BACK", 1);
        b = enumC0933z2;
        EnumC0933z enumC0933z3 = new EnumC0933z("FACE_REMOTE", 2);
        f4626c = enumC0933z3;
        d = new EnumC0933z[]{enumC0933z, enumC0933z2, enumC0933z3};
    }

    public EnumC0933z() {
        throw null;
    }

    public static EnumC0933z valueOf(String str) {
        return (EnumC0933z) Enum.valueOf(EnumC0933z.class, str);
    }

    public static EnumC0933z[] values() {
        return (EnumC0933z[]) d.clone();
    }
}
