package b8;

import androidx.annotation.RestrictTo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: b8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class EnumC1361a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC1361a f11459a;
    public static final EnumC1361a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1361a[] f11460c;

    static {
        EnumC1361a enumC1361a = new EnumC1361a("CREATE", 0);
        f11459a = enumC1361a;
        EnumC1361a enumC1361a2 = new EnumC1361a("DESTROY", 1);
        b = enumC1361a2;
        f11460c = new EnumC1361a[]{enumC1361a, enumC1361a2};
    }

    public EnumC1361a() {
        throw null;
    }

    public static EnumC1361a valueOf(String str) {
        return (EnumC1361a) Enum.valueOf(EnumC1361a.class, str);
    }

    public static EnumC1361a[] values() {
        return (EnumC1361a[]) f11460c.clone();
    }
}
