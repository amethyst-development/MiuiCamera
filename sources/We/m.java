package We;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class m<T> implements f<T>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<m<?>, Object> f9913c = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "b");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile InterfaceC2906a<? extends T> f9914a;
    public volatile Object b;

    public m() {
        throw null;
    }

    @Override // We.f
    public final T getValue() {
        T t10 = (T) this.b;
        q qVar = q.f9919a;
        if (t10 != qVar) {
            return t10;
        }
        InterfaceC2906a<? extends T> interfaceC2906a = this.f9914a;
        if (interfaceC2906a != null) {
            T tInvoke = interfaceC2906a.invoke();
            AtomicReferenceFieldUpdater<m<?>, Object> atomicReferenceFieldUpdater = f9913c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, qVar, tInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != qVar) {
                }
            }
            this.f9914a = null;
            return tInvoke;
        }
        return (T) this.b;
    }

    @Override // We.f
    public final boolean isInitialized() {
        return this.b != q.f9919a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
