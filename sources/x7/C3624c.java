package x7;

import Cg.p;
import android.os.Build;
import w7.C3594c;

/* JADX INFO: renamed from: x7.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3624c implements InterfaceC3625d {
    @Override // x7.InterfaceC3625d
    public final StringBuilder a(StringBuilder sb2) {
        String PRODUCT = Build.PRODUCT;
        kotlin.jvm.internal.l.e(PRODUCT, "PRODUCT");
        if (p.Q(PRODUCT, "_a", false)) {
            sb2.append("_x");
        } else if (C3594c.f29867m) {
            sb2.append("_gl");
        }
        return sb2;
    }
}
