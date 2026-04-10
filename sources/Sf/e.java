package Sf;

import Bf.InterfaceC0752e;
import Bf.U;
import ag.C1196c;
import ag.C1199f;
import fg.AbstractC2610g;
import hg.C2718b;
import java.util.Map;
import rg.AbstractC3250C;
import tg.C3393i;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Cf.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f8427a = new e();

    @Override // Cf.c
    public final Map<C1199f, AbstractC2610g<?>> b() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // Cf.c
    public final C1196c c() {
        InterfaceC0752e interfaceC0752eD = C2718b.d(this);
        if (interfaceC0752eD == null) {
            return null;
        }
        if (C3393i.f(interfaceC0752eD)) {
            interfaceC0752eD = null;
        }
        if (interfaceC0752eD != null) {
            return C2718b.c(interfaceC0752eD);
        }
        return null;
    }

    @Override // Cf.c
    public final U getSource() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // Cf.c
    public final AbstractC3250C getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    public final String toString() {
        return "[EnhancedType]";
    }
}
