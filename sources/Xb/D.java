package Xb;

import com.xiaomi.onetrack.api.am;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f10109a;
    public static final D b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ D[] f10110c;

    static {
        D d = new D(am.f19820a, 0);
        D d10 = new D("KB", 1);
        f10109a = d10;
        D d11 = new D("MB", 2);
        b = d11;
        D[] dArr = {d, d10, d11, new D("GB", 3)};
        f10110c = dArr;
        Jg.i.l(dArr);
    }

    public D() {
        throw null;
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f10110c.clone();
    }
}
