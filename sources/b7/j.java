package b7;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Serializable {
    public static final j d = new j(1, 0, new Object[4]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11439a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f11440c;

    public j(int i10, int i11, Object[] objArr) {
        this.f11439a = i10;
        this.b = i11;
        this.f11440c = objArr;
    }

    public final Object a(String str) {
        int iHashCode = str.hashCode();
        int i10 = this.f11439a;
        int i11 = iHashCode & i10;
        int i12 = i11 << 1;
        Object[] objArr = this.f11440c;
        Object obj = objArr[i12];
        if (obj == str || str.equals(obj)) {
            return objArr[i12 + 1];
        }
        if (obj == null) {
            return null;
        }
        int i13 = i10 + 1;
        int i14 = ((i11 >> 1) + i13) << 1;
        Object obj2 = objArr[i14];
        if (str.equals(obj2)) {
            return objArr[i14 + 1];
        }
        if (obj2 == null) {
            return null;
        }
        int i15 = (i13 + (i13 >> 1)) << 1;
        int i16 = this.b + i15;
        while (i15 < i16) {
            Object obj3 = objArr[i15];
            if (obj3 == str || str.equals(obj3)) {
                return objArr[i15 + 1];
            }
            i15 += 2;
        }
        return null;
    }
}
