package vc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3505a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3505a f29369a;
    public static final EnumC3505a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3505a f29370c;
    public static final EnumC3505a d;
    public static final /* synthetic */ EnumC3505a[] e;

    static {
        EnumC3505a enumC3505a = new EnumC3505a("REF_DIRECT", 0);
        f29369a = enumC3505a;
        EnumC3505a enumC3505a2 = new EnumC3505a("REF_WIDTH", 1);
        b = enumC3505a2;
        EnumC3505a enumC3505a3 = new EnumC3505a("REF_HEIGHT", 2);
        f29370c = enumC3505a3;
        EnumC3505a enumC3505a4 = new EnumC3505a("REF_GRAVITY", 3);
        d = enumC3505a4;
        e = new EnumC3505a[]{enumC3505a, enumC3505a2, enumC3505a3, enumC3505a4};
    }

    public EnumC3505a() {
        throw null;
    }

    public static EnumC3505a valueOf(String str) {
        return (EnumC3505a) Enum.valueOf(EnumC3505a.class, str);
    }

    public static EnumC3505a[] values() {
        return (EnumC3505a[]) e.clone();
    }
}
