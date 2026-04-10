package lg;

import Bf.InterfaceC0752e;
import ag.C1199f;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: lg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2917a extends g9.h implements InterfaceC2921e {
    public final InterfaceC0752e d;
    public final C1199f e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2917a(InterfaceC0752e interfaceC0752e, AbstractC3250C receiverType, C1199f c1199f) {
        super(receiverType, (InterfaceC2922f) null);
        l.f(receiverType, "receiverType");
        this.d = interfaceC0752e;
        this.e = c1199f;
    }

    @Override // lg.InterfaceC2921e
    public final C1199f a() {
        return this.e;
    }

    @Override // g9.h
    public final String toString() {
        return getType() + ": Ctx { " + this.d + " }";
    }
}
