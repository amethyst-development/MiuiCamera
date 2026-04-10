package Ig;

import af.InterfaceC1188e;
import af.InterfaceC1191h;
import cf.InterfaceC1447d;

/* JADX INFO: loaded from: classes6.dex */
public final class s<T> implements InterfaceC1188e<T>, InterfaceC1447d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1188e<T> f3781a;
    public final InterfaceC1191h b;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: af.e<? super T> */
    /* JADX WARN: Multi-variable type inference failed */
    public s(InterfaceC1188e<? super T> interfaceC1188e, InterfaceC1191h interfaceC1191h) {
        this.f3781a = interfaceC1188e;
        this.b = interfaceC1191h;
    }

    @Override // cf.InterfaceC1447d
    public final InterfaceC1447d getCallerFrame() {
        InterfaceC1188e<T> interfaceC1188e = this.f3781a;
        if (interfaceC1188e instanceof InterfaceC1447d) {
            return (InterfaceC1447d) interfaceC1188e;
        }
        return null;
    }

    @Override // af.InterfaceC1188e
    public final InterfaceC1191h getContext() {
        return this.b;
    }

    @Override // af.InterfaceC1188e
    public final void resumeWith(Object obj) {
        this.f3781a.resumeWith(obj);
    }
}
