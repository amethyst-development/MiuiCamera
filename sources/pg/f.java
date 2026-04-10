package pg;

import Xe.u;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends Lambda implements InterfaceC2906a<List<? extends Cf.c>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3164d f27532a;
    public final /* synthetic */ Vf.f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(C3164d c3164d, Vf.f fVar) {
        super(0);
        this.f27532a = c3164d;
        this.b = fVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final List<? extends Cf.c> invoke() {
        C3164d c3164d = this.f27532a;
        return u.s0(c3164d.f27499l.f26872a.e.e(c3164d.f27510x, this.b));
    }
}
