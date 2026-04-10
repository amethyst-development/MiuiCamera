package x7;

import w7.C3594c;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements InterfaceC3625d {
    public final int b;

    public k(int i10) {
        this.b = i10;
    }

    @Override // x7.InterfaceC3625d
    public final StringBuilder a(StringBuilder sb2) {
        if (C3594c.f29867m) {
            if (this.b == 1 && C3594c.f()) {
                sb2.append("_in");
            } else {
                sb2.append("_gl");
            }
        }
        return sb2;
    }
}
