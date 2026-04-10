package lc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class EnumC2900b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC2900b[] f23842a = {new EnumC2900b("NONE", 0), new EnumC2900b("LOW", 1), new EnumC2900b("MEDIUM", 2), new EnumC2900b("MEDIUM_HIGH", 3), new EnumC2900b("HIGH", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    EnumC2900b EF5;

    public EnumC2900b() {
        throw null;
    }

    public static EnumC2900b valueOf(String str) {
        return (EnumC2900b) Enum.valueOf(EnumC2900b.class, str);
    }

    public static EnumC2900b[] values() {
        return (EnumC2900b[]) f23842a.clone();
    }
}
