package kg;

import Ef.I;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends Lambda implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23370a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(Object obj, int i10) {
        super(0);
        this.f23370a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f23370a) {
            case 0:
                return Xe.m.B(dg.h.e(((o) this.b).b));
            default:
                return ((I) this.b).x(yf.m.f30447h).l();
        }
    }
}
