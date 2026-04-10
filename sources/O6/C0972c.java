package O6;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import z6.AbstractC3748i;

/* JADX INFO: renamed from: O6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0972c extends E<AtomicInteger> {
    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (abstractC3748i.S()) {
            return new AtomicInteger(abstractC3748i.t());
        }
        Integer numT = T(abstractC3748i, gVar, AtomicInteger.class);
        if (numT == null) {
            return null;
        }
        return new AtomicInteger(numT.intValue());
    }

    @Override // J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return new AtomicInteger();
    }

    @Override // O6.E, J6.j
    public final a7.f n() {
        return a7.f.f10718f;
    }
}
