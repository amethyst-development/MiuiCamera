package ng;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ng.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC3052c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3052c f26842a;
    public static final EnumC3052c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3052c f26843c;
    public static final EnumC3052c d;
    public static final /* synthetic */ EnumC3052c[] e;

    static {
        EnumC3052c enumC3052c = new EnumC3052c("FUNCTION", 0);
        f26842a = enumC3052c;
        EnumC3052c enumC3052c2 = new EnumC3052c("PROPERTY", 1);
        b = enumC3052c2;
        EnumC3052c enumC3052c3 = new EnumC3052c("PROPERTY_GETTER", 2);
        f26843c = enumC3052c3;
        EnumC3052c enumC3052c4 = new EnumC3052c("PROPERTY_SETTER", 3);
        d = enumC3052c4;
        e = new EnumC3052c[]{enumC3052c, enumC3052c2, enumC3052c3, enumC3052c4};
    }

    public EnumC3052c() {
        throw null;
    }

    public static EnumC3052c valueOf(String str) {
        return (EnumC3052c) Enum.valueOf(EnumC3052c.class, str);
    }

    public static EnumC3052c[] values() {
        return (EnumC3052c[]) e.clone();
    }
}
