package Sf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f8434a;
    public static final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ i[] f8435c;

    static {
        i iVar = new i("READ_ONLY", 0);
        f8434a = iVar;
        i iVar2 = new i("MUTABLE", 1);
        b = iVar2;
        f8435c = new i[]{iVar, iVar2};
    }

    public i() {
        throw null;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f8435c.clone();
    }
}
