package H8;

import P9.B;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static Class<?> a(String str) throws ClassNotFoundException {
        Integer num = (Integer) a.f3323a.get(Integer.valueOf(str.hashCode()));
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            str = B.g(iIntValue, str);
        }
        return Class.forName(str);
    }
}
