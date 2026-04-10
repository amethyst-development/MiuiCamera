package x7;

import w7.C3594c;
import x7.InterfaceC3625d;

/* JADX INFO: renamed from: x7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3622a implements InterfaceC3625d {
    @Override // x7.InterfaceC3625d
    public final StringBuilder a(StringBuilder sb2) {
        InterfaceC3625d.f30005a.getClass();
        if (!InterfaceC3625d.a.b.equals("")) {
            sb2.append("_x");
        } else if (C3594c.f29867m) {
            sb2.append("_gl");
        }
        return sb2;
    }
}
