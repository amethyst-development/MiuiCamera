package lc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ k[] f23851a = {new k("NONE", 0), new k("BACKGROUND", 1), new k("LOW", 2), new k("MEDIUM", 3), new k("HIGH", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    k EF5;

    public k() {
        throw null;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f23851a.clone();
    }
}
