package qf;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.l;
import pf.AbstractC3157a;

/* JADX INFO: renamed from: qf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3194a extends AbstractC3157a {
    @Override // pf.AbstractC3159c
    public final int d(int i10) {
        return ThreadLocalRandom.current().nextInt(0, i10);
    }

    @Override // pf.AbstractC3157a
    public final Random e() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        l.e(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
