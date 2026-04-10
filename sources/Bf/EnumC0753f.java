package Bf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Bf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC0753f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0753f f1212a;
    public static final EnumC0753f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC0753f f1213c;
    public static final EnumC0753f d;
    public static final EnumC0753f e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0753f f1214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC0753f[] f1215g;

    static {
        EnumC0753f enumC0753f = new EnumC0753f("CLASS", 0);
        f1212a = enumC0753f;
        EnumC0753f enumC0753f2 = new EnumC0753f("INTERFACE", 1);
        b = enumC0753f2;
        EnumC0753f enumC0753f3 = new EnumC0753f("ENUM_CLASS", 2);
        f1213c = enumC0753f3;
        EnumC0753f enumC0753f4 = new EnumC0753f("ENUM_ENTRY", 3);
        d = enumC0753f4;
        EnumC0753f enumC0753f5 = new EnumC0753f("ANNOTATION_CLASS", 4);
        e = enumC0753f5;
        EnumC0753f enumC0753f6 = new EnumC0753f("OBJECT", 5);
        f1214f = enumC0753f6;
        f1215g = new EnumC0753f[]{enumC0753f, enumC0753f2, enumC0753f3, enumC0753f4, enumC0753f5, enumC0753f6};
    }

    public EnumC0753f() {
        throw null;
    }

    public static EnumC0753f valueOf(String str) {
        return (EnumC0753f) Enum.valueOf(EnumC0753f.class, str);
    }

    public static EnumC0753f[] values() {
        return (EnumC0753f[]) f1215g.clone();
    }

    public final boolean a() {
        return this == f1214f || this == d;
    }
}
