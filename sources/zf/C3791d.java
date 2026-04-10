package zf;

import Bf.InterfaceC0767u;
import Ef.AbstractC0799b;
import Xe.w;
import java.util.List;
import kg.f;
import kotlin.jvm.internal.l;
import zf.C3792e;

/* JADX INFO: renamed from: zf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3791d extends f {
    @Override // kg.f
    public final List<InterfaceC0767u> h() {
        AbstractC0799b abstractC0799b = this.b;
        l.d(abstractC0799b, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        C3789b c3789b = (C3789b) abstractC0799b;
        int iOrdinal = c3789b.f30793g.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? w.f10168a : Bg.l.q(C3792e.a.a(c3789b, true)) : Bg.l.q(C3792e.a.a(c3789b, false));
    }
}
