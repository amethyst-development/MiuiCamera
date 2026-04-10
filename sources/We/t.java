package We;

import java.io.Serializable;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class t<T> implements f<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC2906a<? extends T> f9921a;
    public Object b;

    @Override // We.f
    public final T getValue() {
        if (this.b == q.f9919a) {
            InterfaceC2906a<? extends T> interfaceC2906a = this.f9921a;
            kotlin.jvm.internal.l.c(interfaceC2906a);
            this.b = interfaceC2906a.invoke();
            this.f9921a = null;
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
