package vf;

import Bf.InterfaceC0749b;
import Bf.d0;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: vf.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3539i extends Lambda implements InterfaceC2906a<Bf.J> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0749b f29536a;
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3539i(InterfaceC0749b interfaceC0749b, int i10) {
        super(0);
        this.f29536a = interfaceC0749b;
        this.b = i10;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final Bf.J invoke() {
        d0 d0Var = this.f29536a.e().get(this.b);
        kotlin.jvm.internal.l.e(d0Var, "descriptor.valueParameters[i]");
        return d0Var;
    }
}
