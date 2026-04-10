package O6;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;
import z6.AbstractC3748i;

/* JADX INFO: renamed from: O6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0973d extends E<AtomicLong> {
    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (abstractC3748i.S()) {
            return new AtomicLong(abstractC3748i.u());
        }
        if (U(abstractC3748i, gVar, AtomicLong.class) == null) {
            return null;
        }
        return new AtomicLong(r2.intValue());
    }

    @Override // J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return new AtomicLong();
    }

    @Override // O6.E, J6.j
    public final a7.f n() {
        return a7.f.f10718f;
    }
}
