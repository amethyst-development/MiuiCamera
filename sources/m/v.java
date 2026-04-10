package m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f23995a;
    public static final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ v[] f23996c;

    static {
        v vVar = new v("AUTOMATIC", 0);
        f23995a = vVar;
        v vVar2 = new v("HARDWARE", 1);
        b = vVar2;
        f23996c = new v[]{vVar, vVar2, new v("SOFTWARE", 2)};
    }

    public v() {
        throw null;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f23996c.clone();
    }
}
