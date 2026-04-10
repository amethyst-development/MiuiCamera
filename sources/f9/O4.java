package f9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class O4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O4 f22134a;
    public static final O4 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ O4[] f22135c;

    /* JADX INFO: Fake field, exist only in values array */
    O4 EF0;

    static {
        O4 o42 = new O4("UNKNOWN", 0);
        O4 o43 = new O4("STREAM", 1);
        f22134a = o43;
        O4 o44 = new O4("URL", 2);
        b = o44;
        f22135c = new O4[]{o42, o43, o44};
    }

    public O4() {
        throw null;
    }

    public static O4 valueOf(String str) {
        return (O4) Enum.valueOf(O4.class, str);
    }

    public static O4[] values() {
        return (O4[]) f22135c.clone();
    }
}
