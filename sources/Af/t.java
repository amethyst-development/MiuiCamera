package Af;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends Lambda implements lf.l<InterfaceC0749b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f964a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(n nVar) {
        super(1);
        this.f964a = nVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    @Override // lf.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean invoke(InterfaceC0749b interfaceC0749b) {
        boolean z4;
        InterfaceC0749b interfaceC0749b2 = interfaceC0749b;
        if (interfaceC0749b2.getKind() == InterfaceC0749b.a.f1208a) {
            this.f964a.getClass();
            InterfaceC0758k interfaceC0758kD = interfaceC0749b2.d();
            kotlin.jvm.internal.l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            String str = c.f923a;
            z4 = c.f929j.containsKey(dg.i.g((InterfaceC0752e) interfaceC0758kD));
        }
        return Boolean.valueOf(z4);
    }
}
