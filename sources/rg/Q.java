package rg;

import Bf.InterfaceC0755h;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class Q extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f27987c;

    public Q(ArrayList arrayList) {
        this.f27987c = arrayList;
    }

    @Override // rg.c0
    public final f0 g(a0 key) {
        kotlin.jvm.internal.l.f(key, "key");
        if (!this.f27987c.contains(key)) {
            return null;
        }
        InterfaceC0755h interfaceC0755hC = key.c();
        kotlin.jvm.internal.l.d(interfaceC0755hC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        return o0.k((Bf.Z) interfaceC0755hC);
    }
}
