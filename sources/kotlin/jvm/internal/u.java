package kotlin.jvm.internal;

import sf.InterfaceC3331c;
import sf.InterfaceC3341m;

/* JADX INFO: loaded from: classes6.dex */
public abstract class u extends y implements InterfaceC3341m {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public u() {
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public InterfaceC3331c computeReflected() {
        return D.f23411a.f(this);
    }

    @Override // sf.InterfaceC3341m
    public Object getDelegate(Object obj) {
        return ((InterfaceC3341m) getReflected()).getDelegate(obj);
    }

    @Override // lf.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public u(Object obj) {
        super(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getGetter()Lsf/k$b; */
    @Override // sf.InterfaceC3339k
    public InterfaceC3341m.a getGetter() {
        return ((InterfaceC3341m) getReflected()).getGetter();
    }

    public u(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
