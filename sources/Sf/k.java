package Sf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f8436a;
    public static final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f8437c;
    public static final /* synthetic */ k[] d;

    static {
        k kVar = new k("FORCE_FLEXIBILITY", 0);
        f8436a = kVar;
        k kVar2 = new k("NULLABLE", 1);
        b = kVar2;
        k kVar3 = new k("NOT_NULL", 2);
        f8437c = kVar3;
        d = new k[]{kVar, kVar2, kVar3};
    }

    public k() {
        throw null;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) d.clone();
    }
}
