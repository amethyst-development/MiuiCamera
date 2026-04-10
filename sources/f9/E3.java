package f9;

import y6.InterfaceC3685i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class E3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @InterfaceC3685i
    public static final E3 f22127a;
    public static final E3 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final E3 f22128c;
    public static final /* synthetic */ E3[] d;

    static {
        E3 e32 = new E3("UNKNOWN", 0);
        f22127a = e32;
        E3 e33 = new E3("WIFI", 1);
        b = e33;
        E3 e34 = new E3("DATA", 2);
        f22128c = e34;
        d = new E3[]{e32, e33, e34, new E3("HOTSPOT", 3)};
    }

    public E3() {
        throw null;
    }

    public static E3 valueOf(String str) {
        return (E3) Enum.valueOf(E3.class, str);
    }

    public static E3[] values() {
        return (E3[]) d.clone();
    }
}
