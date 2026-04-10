package Gf;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import ng.r;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements r {
    public static final g b = new g();

    @Override // ng.r
    public final void a(InterfaceC0749b descriptor) {
        l.f(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }

    @Override // ng.r
    public final void b(InterfaceC0752e descriptor, ArrayList arrayList) {
        l.f(descriptor, "descriptor");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + arrayList);
    }
}
