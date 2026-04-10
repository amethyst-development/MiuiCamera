package L6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements I6.h {
    public static final /* synthetic */ l[] b = {new l()};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4786a = 1 << ordinal();

    /* JADX INFO: Fake field, exist only in values array */
    l EF2;

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) b.clone();
    }

    @Override // I6.h
    public final int a() {
        return this.f4786a;
    }

    @Override // I6.h
    public final boolean b() {
        return false;
    }
}
