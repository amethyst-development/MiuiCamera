package lg;

import Bf.InterfaceC0748a;
import Ef.AbstractC0814q;
import ag.C1199f;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: lg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2918b extends g9.h implements InterfaceC2921e {
    public final AbstractC0814q d;
    public final C1199f e;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Bf.a */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2918b(InterfaceC0748a interfaceC0748a, AbstractC3250C receiverType, C1199f c1199f, InterfaceC2922f interfaceC2922f) {
        super(receiverType, interfaceC2922f);
        l.f(receiverType, "receiverType");
        this.d = (AbstractC0814q) interfaceC0748a;
        this.e = c1199f;
    }

    @Override // lg.InterfaceC2921e
    public final C1199f a() {
        return this.e;
    }

    @Override // g9.h
    public final String toString() {
        return "Cxt { " + this.d + " }";
    }
}
