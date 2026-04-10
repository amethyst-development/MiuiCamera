package k3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f23227a;
    public static final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f23228c;
    public static final /* synthetic */ o[] d;

    static {
        o oVar = new o("START_CHANGE", 0);
        f23227a = oVar;
        o oVar2 = new o("CHANGING", 1);
        b = oVar2;
        o oVar3 = new o("STOP_CHANGE", 2);
        f23228c = oVar3;
        d = new o[]{oVar, oVar2, oVar3};
    }

    public o() {
        throw null;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) d.clone();
    }
}
