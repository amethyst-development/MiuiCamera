package L0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: L0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0930w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0930w f4620a;
    public static final EnumC0930w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC0930w f4621c;
    public static final EnumC0930w d;
    public static final EnumC0930w e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC0930w[] f4622f;

    static {
        EnumC0930w enumC0930w = new EnumC0930w("CONTENT_PREVIEW", 0);
        f4620a = enumC0930w;
        EnumC0930w enumC0930w2 = new EnumC0930w("CONTENT_SELECTED_FRAME", 1);
        EnumC0930w enumC0930w3 = new EnumC0930w("CONTENT_LABEL", 2);
        b = enumC0930w3;
        EnumC0930w enumC0930w4 = new EnumC0930w("CONTENT_SCALING_HANDLE", 3);
        f4621c = enumC0930w4;
        EnumC0930w enumC0930w5 = new EnumC0930w("CONTENT_BLUR", 4);
        d = enumC0930w5;
        EnumC0930w enumC0930w6 = new EnumC0930w("CONTENT_DARK_CORNER", 5);
        e = enumC0930w6;
        f4622f = new EnumC0930w[]{enumC0930w, enumC0930w2, enumC0930w3, enumC0930w4, enumC0930w5, enumC0930w6};
    }

    public EnumC0930w() {
        throw null;
    }

    public static EnumC0930w valueOf(String str) {
        return (EnumC0930w) Enum.valueOf(EnumC0930w.class, str);
    }

    public static EnumC0930w[] values() {
        return (EnumC0930w[]) f4622f.clone();
    }
}
