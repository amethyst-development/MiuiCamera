package lg;

import Bf.InterfaceC0748a;
import Ef.AbstractC0814q;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: lg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2919c extends g9.h {
    public final AbstractC0814q d;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: Bf.a */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2919c(InterfaceC0748a interfaceC0748a, AbstractC3250C abstractC3250C, InterfaceC2922f interfaceC2922f) {
        super(abstractC3250C, interfaceC2922f);
        if (abstractC3250C == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.d = (AbstractC0814q) interfaceC0748a;
    }

    @Override // g9.h
    public final String toString() {
        return getType() + ": Ext {" + this.d + "}";
    }
}
