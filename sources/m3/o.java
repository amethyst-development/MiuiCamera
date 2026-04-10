package m3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f24042a;
    public static final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ o[] f24043c;

    static {
        o oVar = new o("GALLERY1", 0);
        f24042a = oVar;
        o oVar2 = new o("GALLERY2", 1);
        b = oVar2;
        o[] oVarArr = {oVar, oVar2};
        f24043c = oVarArr;
        Jg.i.l(oVarArr);
    }

    public o() {
        throw null;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f24043c.clone();
    }
}
