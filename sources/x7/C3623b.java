package x7;

import Cg.m;
import w7.C3594c;

/* JADX INFO: renamed from: x7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3623b implements InterfaceC3625d {
    public final String b = "14S";

    @Override // x7.InterfaceC3625d
    public final StringBuilder a(StringBuilder sb2) {
        String MARKET_NAME = C3594c.f29862h;
        kotlin.jvm.internal.l.e(MARKET_NAME, "MARKET_NAME");
        if (m.H(MARKET_NAME, this.b, false)) {
            sb2.append("_r");
        }
        return sb2;
    }
}
