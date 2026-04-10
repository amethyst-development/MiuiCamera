package Bg;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class a<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<h<T>> f1246a;

    public a(h<? extends T> hVar) {
        this.f1246a = new AtomicReference<>(hVar);
    }

    @Override // Bg.h
    public final Iterator<T> iterator() {
        h<T> andSet = this.f1246a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
