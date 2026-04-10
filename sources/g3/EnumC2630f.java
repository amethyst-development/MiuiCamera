package g3;

import Jg.i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: g3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC2630f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC2630f f22209a;
    public static final /* synthetic */ EnumC2630f[] b;

    static {
        EnumC2630f enumC2630f = new EnumC2630f("INVALID", 0);
        EnumC2630f enumC2630f2 = new EnumC2630f("ZOOM", 1);
        f22209a = enumC2630f2;
        EnumC2630f[] enumC2630fArr = {enumC2630f, enumC2630f2, new EnumC2630f("ZOOM_BY_SEGMENT", 2), new EnumC2630f("ZOOM_BY_SEGMENT_CIRCULATE", 3), new EnumC2630f("SWITCH_LENS", 4), new EnumC2630f("CHANGE_MODE", 5), new EnumC2630f("SHUTTER", 6), new EnumC2630f("SHUTTER_LONG_PRESS", 7), new EnumC2630f("SHUTTER_LONG_PRESS_CANCEL", 8)};
        b = enumC2630fArr;
        i.l(enumC2630fArr);
    }

    public EnumC2630f() {
        throw null;
    }

    public static EnumC2630f valueOf(String str) {
        return (EnumC2630f) Enum.valueOf(EnumC2630f.class, str);
    }

    public static EnumC2630f[] values() {
        return (EnumC2630f[]) b.clone();
    }
}
