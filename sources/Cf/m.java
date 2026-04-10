package Cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f1747a;
    public static final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f1748c;
    public static final /* synthetic */ m[] d;

    static {
        m mVar = new m("RUNTIME", 0);
        f1747a = mVar;
        m mVar2 = new m("BINARY", 1);
        b = mVar2;
        m mVar3 = new m("SOURCE", 2);
        f1748c = mVar3;
        d = new m[]{mVar, mVar2, mVar3};
    }

    public m() {
        throw null;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) d.clone();
    }
}
