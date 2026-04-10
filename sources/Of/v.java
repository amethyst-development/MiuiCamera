package Of;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends Lambda implements lf.l<AbstractC3250C, InterfaceC0752e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f6376a = new v(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final InterfaceC0752e invoke(AbstractC3250C abstractC3250C) {
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        if (interfaceC0755hC instanceof InterfaceC0752e) {
            return (InterfaceC0752e) interfaceC0755hC;
        }
        return null;
    }
}
