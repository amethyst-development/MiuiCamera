package wg;

import eg.InterfaceC2273b;
import kotlin.jvm.internal.l;
import rg.a0;
import rg.c0;
import rg.f0;
import rg.h0;

/* JADX INFO: renamed from: wg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3606c extends c0 {
    @Override // rg.c0
    public final f0 g(a0 key) {
        l.f(key, "key");
        InterfaceC2273b interfaceC2273b = key instanceof InterfaceC2273b ? (InterfaceC2273b) key : null;
        if (interfaceC2273b == null) {
            return null;
        }
        return interfaceC2273b.b().a() ? new h0(3, interfaceC2273b.b().getType()) : interfaceC2273b.b();
    }
}
