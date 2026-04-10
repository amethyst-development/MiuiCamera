package Cf;

import Bf.B;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends Lambda implements lf.l<B, AbstractC3250C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yf.j f1735a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(yf.j jVar) {
        super(1);
        this.f1735a = jVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final AbstractC3250C invoke(B b) {
        B module = b;
        kotlin.jvm.internal.l.f(module, "module");
        return module.j().h(this.f1735a.u());
    }
}
