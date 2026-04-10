package Sf;

import Bf.InterfaceC0749b;
import Bf.P;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends Lambda implements lf.l<InterfaceC0749b, AbstractC3250C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f8470a = new p(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final AbstractC3250C invoke(InterfaceC0749b interfaceC0749b) {
        InterfaceC0749b it = interfaceC0749b;
        kotlin.jvm.internal.l.f(it, "it");
        P pB0 = it.b0();
        kotlin.jvm.internal.l.c(pB0);
        AbstractC3250C type = pB0.getType();
        kotlin.jvm.internal.l.e(type, "it.extensionReceiverParameter!!.type");
        return type;
    }
}
