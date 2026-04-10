package W6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f9821a;
    public static final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f9822c;
    public static final m d;
    public static final m e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f9823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f9824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f9825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m f9826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ m[] f9827j;

    static {
        m mVar = new m("ARRAY", 0);
        f9821a = mVar;
        m mVar2 = new m("BINARY", 1);
        b = mVar2;
        m mVar3 = new m("BOOLEAN", 2);
        f9822c = mVar3;
        m mVar4 = new m("MISSING", 3);
        d = mVar4;
        m mVar5 = new m("NULL", 4);
        e = mVar5;
        m mVar6 = new m("NUMBER", 5);
        f9823f = mVar6;
        m mVar7 = new m("OBJECT", 6);
        f9824g = mVar7;
        m mVar8 = new m("POJO", 7);
        f9825h = mVar8;
        m mVar9 = new m("STRING", 8);
        f9826i = mVar9;
        f9827j = new m[]{mVar, mVar2, mVar3, mVar4, mVar5, mVar6, mVar7, mVar8, mVar9};
    }

    public m() {
        throw null;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f9827j.clone();
    }
}
