package H7;

import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.d0;
import tg.C3393i;
import tg.EnumC3392h;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Lambda implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3320a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, int i10) {
        super(0);
        this.f3320a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f3320a) {
            case 0:
                return new K7.a(((b) this.b).f3321a);
            default:
                return C3393i.c(EnumC3392h.CANNOT_COMPUTE_ERASED_BOUND, ((d0) this.b).toString());
        }
    }
}
