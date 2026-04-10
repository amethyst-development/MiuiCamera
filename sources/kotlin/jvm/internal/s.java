package kotlin.jvm.internal;

import Jg.l;
import sf.InterfaceC3331c;
import sf.InterfaceC3340l;

/* JADX INFO: loaded from: classes6.dex */
public abstract class s extends y implements InterfaceC3340l {
    @Override // kotlin.jvm.internal.AbstractC2856d
    public final InterfaceC3331c computeReflected() {
        return D.f23411a.e(this);
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        return ((l.a) this).e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getGetter()Lsf/k$b; */
    @Override // sf.InterfaceC3339k
    public final InterfaceC3340l.a getGetter() {
        return ((InterfaceC3340l) getReflected()).getGetter();
    }
}
