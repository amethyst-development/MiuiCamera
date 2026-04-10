package F0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f2534a;
    public static final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f2535c;
    public static final /* synthetic */ i[] d;

    static {
        i iVar = new i("NONE", 0);
        f2534a = iVar;
        i iVar2 = new i("UI_STYLE", 1);
        b = iVar2;
        i iVar3 = new i("LAYOUT_MODE", 2);
        f2535c = iVar3;
        i[] iVarArr = {iVar, iVar2, iVar3};
        d = iVarArr;
        Jg.i.l(iVarArr);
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
