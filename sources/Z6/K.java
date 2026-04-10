package Z6;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public final class K extends P<AtomicBoolean> {
    public K() {
        super(AtomicBoolean.class);
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        abstractC3745f.n(((AtomicBoolean) obj).get());
    }
}
