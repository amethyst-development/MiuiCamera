package bf;

import Jg.i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC1371a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1371a f11494a;
    public static final EnumC1371a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC1371a f11495c;
    public static final /* synthetic */ EnumC1371a[] d;

    static {
        EnumC1371a enumC1371a = new EnumC1371a("COROUTINE_SUSPENDED", 0);
        f11494a = enumC1371a;
        EnumC1371a enumC1371a2 = new EnumC1371a("UNDECIDED", 1);
        b = enumC1371a2;
        EnumC1371a enumC1371a3 = new EnumC1371a("RESUMED", 2);
        f11495c = enumC1371a3;
        EnumC1371a[] enumC1371aArr = {enumC1371a, enumC1371a2, enumC1371a3};
        d = enumC1371aArr;
        i.l(enumC1371aArr);
    }

    public EnumC1371a() {
        throw null;
    }

    public static EnumC1371a valueOf(String str) {
        return (EnumC1371a) Enum.valueOf(EnumC1371a.class, str);
    }

    public static EnumC1371a[] values() {
        return (EnumC1371a[]) d.clone();
    }
}
