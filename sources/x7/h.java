package x7;

import Xe.m;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements InterfaceC3625d {
    public final List<InterfaceC3625d> b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h() {
        this(null, null, null, 7);
    }

    @Override // x7.InterfaceC3625d
    public final StringBuilder a(StringBuilder sb2) {
        for (InterfaceC3625d interfaceC3625d : this.b) {
            if (interfaceC3625d != null) {
                sb2 = interfaceC3625d.a(sb2);
            }
        }
        return sb2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public h(i iVar, k kVar, InterfaceC3625d interfaceC3625d, int i10) {
        this.b = m.A((i10 & 1) != 0 ? new j() : iVar, (i10 & 2) != 0 ? null : kVar, (i10 & 4) != 0 ? null : interfaceC3625d);
    }
}
