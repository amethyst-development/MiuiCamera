package Gg;

import Gg.h;

/* JADX INFO: loaded from: classes6.dex */
public final class k {
    public static c a(int i10, a aVar, int i11) {
        c qVar;
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            aVar = a.f3157a;
        }
        if (i10 != -2) {
            if (i10 == -1) {
                if (aVar == a.f3157a) {
                    return new q(1, a.b, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            if (i10 != 0) {
                return i10 != Integer.MAX_VALUE ? aVar == a.f3157a ? new c(i10, null) : new q(i10, aVar, null) : new c(Integer.MAX_VALUE, null);
            }
            qVar = aVar == a.f3157a ? new c(0, null) : new q(1, aVar, null);
        } else if (aVar == a.f3157a) {
            h.f3187H.getClass();
            qVar = new c(h.a.b, null);
        } else {
            qVar = new q(1, aVar, null);
        }
        return qVar;
    }
}
