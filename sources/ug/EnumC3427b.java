package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ug.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC3427b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3427b f28838a;
    public static final /* synthetic */ EnumC3427b[] b;

    static {
        EnumC3427b enumC3427b = new EnumC3427b("FOR_SUBTYPING", 0);
        f28838a = enumC3427b;
        b = new EnumC3427b[]{enumC3427b, new EnumC3427b("FOR_INCORPORATION", 1), new EnumC3427b("FROM_EXPRESSION", 2)};
    }

    public EnumC3427b() {
        throw null;
    }

    public static EnumC3427b valueOf(String str) {
        return (EnumC3427b) Enum.valueOf(EnumC3427b.class, str);
    }

    public static EnumC3427b[] values() {
        return (EnumC3427b[]) b.clone();
    }
}
