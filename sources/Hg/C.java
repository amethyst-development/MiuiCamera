package Hg;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class C extends Ig.c<A<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<Object> f3569a = new AtomicReference<>(null);

    @Override // Ig.c
    public final boolean a(A a10) {
        AtomicReference<Object> atomicReference = this.f3569a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(B.f3568a);
        return true;
    }
}
