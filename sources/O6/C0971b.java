package O6;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: renamed from: O6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0971b extends E<AtomicBoolean> {
    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE == EnumC3751l.VALUE_TRUE) {
            return new AtomicBoolean(true);
        }
        if (enumC3751lE == EnumC3751l.VALUE_FALSE) {
            return new AtomicBoolean(false);
        }
        Boolean boolL = L(abstractC3748i, gVar, AtomicBoolean.class);
        if (boolL == null) {
            return null;
        }
        return new AtomicBoolean(boolL.booleanValue());
    }

    @Override // J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return new AtomicBoolean(false);
    }

    @Override // O6.E, J6.j
    public final a7.f n() {
        return a7.f.f10720h;
    }
}
