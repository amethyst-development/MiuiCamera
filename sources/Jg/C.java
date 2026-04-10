package Jg;

import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class C implements InterfaceC1191h.b<B<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal<?> f4091a;

    public C(ThreadLocal<?> threadLocal) {
        this.f4091a = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C) && kotlin.jvm.internal.l.a(this.f4091a, ((C) obj).f4091a);
    }

    public final int hashCode() {
        return this.f4091a.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f4091a + ')';
    }
}
