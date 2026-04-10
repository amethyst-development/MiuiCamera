package pg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f27533a;
    public static final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f27534c;
    public static final /* synthetic */ i[] d;

    static {
        i iVar = new i("STABLE", 0);
        f27533a = iVar;
        i iVar2 = new i("FIR_UNSTABLE", 1);
        b = iVar2;
        i iVar3 = new i("IR_UNSTABLE", 2);
        f27534c = iVar3;
        d = new i[]{iVar, iVar2, iVar3};
    }

    public i() {
        throw null;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) d.clone();
    }
}
