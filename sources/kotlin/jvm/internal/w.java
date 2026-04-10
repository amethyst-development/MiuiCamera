package kotlin.jvm.internal;

import sf.InterfaceC3331c;
import sf.InterfaceC3342n;

/* JADX INFO: loaded from: classes6.dex */
public abstract class w extends y implements InterfaceC3342n {
    @Override // kotlin.jvm.internal.AbstractC2856d
    public final InterfaceC3331c computeReflected() {
        return D.f23411a.g(this);
    }

    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Object obj, Object obj2) {
        return ((x) this).getGetter().call(obj, obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getGetter()Lsf/k$b; */
    @Override // sf.InterfaceC3339k
    public final InterfaceC3342n.a getGetter() {
        return ((InterfaceC3342n) getReflected()).getGetter();
    }
}
