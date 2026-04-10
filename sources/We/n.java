package We;

import java.io.Serializable;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class n<T> implements f<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC2906a<? extends T> f9915a;
    public volatile Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9916c;

    public n(InterfaceC2906a initializer) {
        kotlin.jvm.internal.l.f(initializer, "initializer");
        this.f9915a = initializer;
        this.b = q.f9919a;
        this.f9916c = this;
    }

    @Override // We.f
    public final T getValue() {
        T tInvoke;
        T t10 = (T) this.b;
        q qVar = q.f9919a;
        if (t10 != qVar) {
            return t10;
        }
        synchronized (this.f9916c) {
            tInvoke = (T) this.b;
            if (tInvoke == qVar) {
                InterfaceC2906a<? extends T> interfaceC2906a = this.f9915a;
                kotlin.jvm.internal.l.c(interfaceC2906a);
                tInvoke = interfaceC2906a.invoke();
                this.b = tInvoke;
                this.f9915a = null;
            }
        }
        return tInvoke;
    }

    @Override // We.f
    public final boolean isInitialized() {
        return this.b != q.f9919a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
