package x9;

import Jg.i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: x9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3626a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3626a f30009a;
    public static final EnumC3626a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC3626a[] f30010c;

    static {
        EnumC3626a enumC3626a = new EnumC3626a("NONE", 0);
        f30009a = enumC3626a;
        EnumC3626a enumC3626a2 = new EnumC3626a("VIBRATION", 1);
        EnumC3626a enumC3626a3 = new EnumC3626a("VIBRATION_SOUND", 2);
        b = enumC3626a3;
        EnumC3626a[] enumC3626aArr = {enumC3626a, enumC3626a2, enumC3626a3};
        f30010c = enumC3626aArr;
        i.l(enumC3626aArr);
    }

    public EnumC3626a() {
        throw null;
    }

    public static EnumC3626a valueOf(String str) {
        return (EnumC3626a) Enum.valueOf(EnumC3626a.class, str);
    }

    public static EnumC3626a[] values() {
        return (EnumC3626a[]) f30010c.clone();
    }
}
