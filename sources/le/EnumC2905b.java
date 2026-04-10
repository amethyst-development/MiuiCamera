package le;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: le.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC2905b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2905b f23879a;
    public static final EnumC2905b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC2905b f23880c;
    public static final EnumC2905b d;
    public static final EnumC2905b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC2905b f23881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC2905b f23882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC2905b f23883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC2905b[] f23884i;

    static {
        EnumC2905b enumC2905b = new EnumC2905b("INFO_DIRTY", 0);
        f23879a = enumC2905b;
        EnumC2905b enumC2905b2 = new EnumC2905b("FILE_NOT_EXIST", 1);
        b = enumC2905b2;
        EnumC2905b enumC2905b3 = new EnumC2905b("OUTPUT_STREAM_NOT_SUPPORT", 2);
        f23880c = enumC2905b3;
        EnumC2905b enumC2905b4 = new EnumC2905b("RESPONSE_ETAG_CHANGED", 3);
        d = enumC2905b4;
        EnumC2905b enumC2905b5 = new EnumC2905b("RESPONSE_PRECONDITION_FAILED", 4);
        e = enumC2905b5;
        EnumC2905b enumC2905b6 = new EnumC2905b("RESPONSE_CREATED_RANGE_NOT_FROM_0", 5);
        f23881f = enumC2905b6;
        EnumC2905b enumC2905b7 = new EnumC2905b("RESPONSE_RESET_RANGE_NOT_FROM_0", 6);
        f23882g = enumC2905b7;
        EnumC2905b enumC2905b8 = new EnumC2905b("CONTENT_LENGTH_CHANGED", 7);
        f23883h = enumC2905b8;
        f23884i = new EnumC2905b[]{enumC2905b, enumC2905b2, enumC2905b3, enumC2905b4, enumC2905b5, enumC2905b6, enumC2905b7, enumC2905b8};
    }

    public EnumC2905b() {
        throw null;
    }

    public static EnumC2905b valueOf(String str) {
        return (EnumC2905b) Enum.valueOf(EnumC2905b.class, str);
    }

    public static EnumC2905b[] values() {
        return (EnumC2905b[]) f23884i.clone();
    }
}
