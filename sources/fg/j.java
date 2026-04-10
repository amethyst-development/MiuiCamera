package fg;

import Bf.C0766t;
import Bf.EnumC0753f;
import Bf.InterfaceC0752e;
import ag.C1195b;
import ag.C1199f;
import org.apache.xmlbeans.impl.common.NameUtil;
import rg.AbstractC3250C;
import rg.J;
import tg.C3393i;
import tg.EnumC3392h;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends AbstractC2610g<We.j<? extends C1195b, ? extends C1199f>> {
    public final C1195b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1199f f22165c;

    public j(C1195b c1195b, C1199f c1199f) {
        super(new We.j(c1195b, c1199f));
        this.b = c1195b;
        this.f22165c = c1199f;
    }

    @Override // fg.AbstractC2610g
    public final AbstractC3250C a(Bf.B module) {
        kotlin.jvm.internal.l.f(module, "module");
        C1195b c1195b = this.b;
        InterfaceC0752e interfaceC0752eA = C0766t.a(module, c1195b);
        J jM = null;
        if (interfaceC0752eA != null) {
            if (!dg.i.n(interfaceC0752eA, EnumC0753f.f1213c)) {
                interfaceC0752eA = null;
            }
            if (interfaceC0752eA != null) {
                jM = interfaceC0752eA.m();
            }
        }
        if (jM != null) {
            return jM;
        }
        EnumC3392h enumC3392h = EnumC3392h.ERROR_ENUM_TYPE;
        String string = c1195b.toString();
        kotlin.jvm.internal.l.e(string, "enumClassId.toString()");
        String str = this.f22165c.f10869a;
        kotlin.jvm.internal.l.e(str, "enumEntryName.toString()");
        return C3393i.c(enumC3392h, string, str);
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: (wrap:ag.f:INVOKE), (wrap:char:SGET), (wrap:ag.f:IGET) */
    @Override // fg.AbstractC2610g
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b.i());
        sb2.append(NameUtil.PERIOD);
        sb2.append(this.f22165c);
        return sb2.toString();
    }
}
