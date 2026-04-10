package lc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class EnumC2899a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC2899a[] f23841a = {new EnumC2899a("NONE", 0), new EnumC2899a("NORMAL", 1), new EnumC2899a("COMMAND", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    EnumC2899a EF5;

    public EnumC2899a() {
        throw null;
    }

    public static EnumC2899a valueOf(String str) {
        return (EnumC2899a) Enum.valueOf(EnumC2899a.class, str);
    }

    public static EnumC2899a[] values() {
        return (EnumC2899a[]) f23841a.clone();
    }
}
