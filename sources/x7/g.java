package x7;

import w7.C3594c;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements InterfaceC3625d {
    public final String b;

    public g(String normalMarketName) {
        kotlin.jvm.internal.l.f(normalMarketName, "normalMarketName");
        this.b = normalMarketName;
    }

    @Override // x7.InterfaceC3625d
    public final StringBuilder a(StringBuilder sb2) {
        if (kotlin.jvm.internal.l.a(C3594c.f29862h, this.b)) {
            sb2.append("_y");
        }
        return sb2;
    }
}
