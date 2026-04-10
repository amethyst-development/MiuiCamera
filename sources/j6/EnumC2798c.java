package j6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2798c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2798c f23011a;
    public static final /* synthetic */ EnumC2798c[] b;

    static {
        EnumC2798c enumC2798c = new EnumC2798c("DISMISS_LOCK_SCREEN_FROM_WORKSPACE", 0);
        f23011a = enumC2798c;
        b = new EnumC2798c[]{enumC2798c};
    }

    public EnumC2798c() {
        throw null;
    }

    public static EnumC2798c valueOf(String str) {
        return (EnumC2798c) Enum.valueOf(EnumC2798c.class, str);
    }

    public static EnumC2798c[] values() {
        return (EnumC2798c[]) b.clone();
    }
}
