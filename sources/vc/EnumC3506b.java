package vc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3506b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3506b f29371a;
    public static final EnumC3506b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3506b f29372c;
    public static final EnumC3506b d;
    public static final EnumC3506b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC3506b f29373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC3506b[] f29374g;

    static {
        EnumC3506b enumC3506b = new EnumC3506b("TYPE_UNDEFINED", 0);
        f29371a = enumC3506b;
        EnumC3506b enumC3506b2 = new EnumC3506b("TYPE_BIG_PICTURE", 1);
        b = enumC3506b2;
        EnumC3506b enumC3506b3 = new EnumC3506b("TYPE_THUMBNAIL", 2);
        f29372c = enumC3506b3;
        EnumC3506b enumC3506b4 = new EnumC3506b("TYPE_PREFERENCE", 3);
        d = enumC3506b4;
        EnumC3506b enumC3506b5 = new EnumC3506b("TYPE_POLAROID_EDIT", 4);
        e = enumC3506b5;
        EnumC3506b enumC3506b6 = new EnumC3506b("TYPE_LIVE_PHOTO", 5);
        f29373f = enumC3506b6;
        f29374g = new EnumC3506b[]{enumC3506b, enumC3506b2, enumC3506b3, enumC3506b4, enumC3506b5, enumC3506b6};
    }

    public EnumC3506b() {
        throw null;
    }

    public static EnumC3506b valueOf(String str) {
        return (EnumC3506b) Enum.valueOf(EnumC3506b.class, str);
    }

    public static EnumC3506b[] values() {
        return (EnumC3506b[]) f29374g.clone();
    }
}
