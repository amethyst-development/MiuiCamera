package W1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f9775a;
    public static final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f9776c;
    public static final k d;
    public static final k e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f9777f;

    static {
        k kVar = new k("CAPTURING", 0);
        f9775a = kVar;
        k kVar2 = new k("STOP", 1);
        b = kVar2;
        k kVar3 = new k("EDIT", 2);
        f9776c = kVar3;
        k kVar4 = new k("SAVE", 3);
        d = kVar4;
        k kVar5 = new k("SHARE", 4);
        e = kVar5;
        f9777f = new k[]{kVar, kVar2, kVar3, kVar4, kVar5};
    }

    public k() {
        throw null;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f9777f.clone();
    }
}
