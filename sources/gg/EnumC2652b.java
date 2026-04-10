package gg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: gg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC2652b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2652b f22290a;
    public static final /* synthetic */ EnumC2652b[] b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC2652b EF0;

    static {
        EnumC2652b enumC2652b = new EnumC2652b("WARNING", 0);
        EnumC2652b enumC2652b2 = new EnumC2652b("ERROR", 1);
        f22290a = enumC2652b2;
        b = new EnumC2652b[]{enumC2652b, enumC2652b2, new EnumC2652b("HIDDEN", 2)};
    }

    public EnumC2652b() {
        throw null;
    }

    public static EnumC2652b valueOf(String str) {
        return (EnumC2652b) Enum.valueOf(EnumC2652b.class, str);
    }

    public static EnumC2652b[] values() {
        return (EnumC2652b[]) b.clone();
    }
}
