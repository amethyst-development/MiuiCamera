package ie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f22778a;
    public static final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f22779c;
    public static final /* synthetic */ d[] d;

    /* JADX INFO: Fake field, exist only in values array */
    d EF0;

    static {
        d dVar = new d("PENDING", 0);
        d dVar2 = new d("RUNNING", 1);
        d dVar3 = new d("COMPLETED", 2);
        f22778a = dVar3;
        d dVar4 = new d("IDLE", 3);
        b = dVar4;
        d dVar5 = new d("UNKNOWN", 4);
        f22779c = dVar5;
        d = new d[]{dVar, dVar2, dVar3, dVar4, dVar5};
    }

    public d() {
        throw null;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) d.clone();
    }
}
