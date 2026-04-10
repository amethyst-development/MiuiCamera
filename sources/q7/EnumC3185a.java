package q7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC3185a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3185a f27626a;
    public static final /* synthetic */ EnumC3185a[] b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC3185a EF0;

    static {
        EnumC3185a enumC3185a = new EnumC3185a("IMEI_MD5", 0);
        EnumC3185a enumC3185a2 = new EnumC3185a("ANDROID_ID", 1);
        f27626a = enumC3185a2;
        b = new EnumC3185a[]{enumC3185a, enumC3185a2};
    }

    public EnumC3185a() {
        throw null;
    }

    public static EnumC3185a valueOf(String str) {
        return (EnumC3185a) Enum.valueOf(EnumC3185a.class, str);
    }

    public static EnumC3185a[] values() {
        return (EnumC3185a[]) b.clone();
    }
}
