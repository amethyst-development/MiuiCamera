package Tb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8525a;
    public static final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a[] f8526c;

    static {
        a aVar = new a("HOME_PAGE", 0);
        f8525a = aVar;
        a aVar2 = new a("SETTING_PAGE", 1);
        b = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f8526c = aVarArr;
        Jg.i.l(aVarArr);
    }

    public a() {
        throw null;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f8526c.clone();
    }
}
