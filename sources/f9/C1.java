package f9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class C1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C1[] f22126a = {new C1("MAINLAND", 0), new C1("SINGAPORE", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    C1 EF5;

    public C1() {
        throw null;
    }

    public static C1 valueOf(String str) {
        return (C1) Enum.valueOf(C1.class, str);
    }

    public static C1[] values() {
        return (C1[]) f22126a.clone();
    }
}
