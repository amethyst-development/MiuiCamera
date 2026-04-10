package I6;

import I6.h;

/* JADX INFO: loaded from: classes2.dex */
public final class i<F extends h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3714a;

    public i(int i10) {
        this.f3714a = i10;
    }

    public static <F extends h> i<F> a(F[] fArr) {
        if (fArr.length > 31) {
            throw new IllegalArgumentException(String.format("Can not use type `%s` with JacksonFeatureSet: too many entries (%d > 31)", fArr[0].getClass().getName(), Integer.valueOf(fArr.length)));
        }
        int iA = 0;
        for (F f10 : fArr) {
            if (f10.b()) {
                iA |= f10.a();
            }
        }
        return new i<>(iA);
    }
}
