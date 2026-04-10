package x9;

import Jg.i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: x9.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3628c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3628c f30012a;
    public static final EnumC3628c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3628c f30013c;
    public static final EnumC3628c d;
    public static final /* synthetic */ EnumC3628c[] e;

    static {
        EnumC3628c enumC3628c = new EnumC3628c("PREVIEW", 0);
        f30012a = enumC3628c;
        EnumC3628c enumC3628c2 = new EnumC3628c("SHOT", 1);
        b = enumC3628c2;
        EnumC3628c enumC3628c3 = new EnumC3628c("RECORD", 2);
        f30013c = enumC3628c3;
        EnumC3628c enumC3628c4 = new EnumC3628c("VIDEO_SHOT", 3);
        d = enumC3628c4;
        EnumC3628c[] enumC3628cArr = {enumC3628c, enumC3628c2, enumC3628c3, enumC3628c4};
        e = enumC3628cArr;
        i.l(enumC3628cArr);
    }

    public EnumC3628c() {
        throw null;
    }

    public static EnumC3628c valueOf(String str) {
        return (EnumC3628c) Enum.valueOf(EnumC3628c.class, str);
    }

    public static EnumC3628c[] values() {
        return (EnumC3628c[]) e.clone();
    }
}
