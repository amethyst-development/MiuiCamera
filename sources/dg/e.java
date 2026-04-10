package dg;

import Bf.InterfaceC0748a;
import Bf.InterfaceC0758k;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends Lambda implements lf.p<InterfaceC0758k, InterfaceC0758k, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0748a f21523a;
    public final /* synthetic */ InterfaceC0748a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2) {
        super(2);
        this.f21523a = interfaceC0748a;
        this.b = interfaceC0748a2;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Boolean mo1invoke(InterfaceC0758k interfaceC0758k, InterfaceC0758k interfaceC0758k2) {
        return Boolean.valueOf(kotlin.jvm.internal.l.a(interfaceC0758k, this.f21523a) && kotlin.jvm.internal.l.a(interfaceC0758k2, this.b));
    }
}
