package Sf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f8479a;
    public static final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v f8480c;
    public static final /* synthetic */ v[] d;

    static {
        v vVar = new v("FLEXIBLE_LOWER", 0);
        f8479a = vVar;
        v vVar2 = new v("FLEXIBLE_UPPER", 1);
        b = vVar2;
        v vVar3 = new v("INFLEXIBLE", 2);
        f8480c = vVar3;
        d = new v[]{vVar, vVar2, vVar3};
    }

    public v() {
        throw null;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) d.clone();
    }
}
