package Pf;

import Bf.InterfaceC0755h;
import Bf.Z;
import Rf.j;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import rg.a0;
import rg.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends Lambda implements InterfaceC2906a<AbstractC3250C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f7940a;
    public final /* synthetic */ Z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f7941c;
    public final /* synthetic */ a0 d;
    public final /* synthetic */ j e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Z z4, a aVar, a0 a0Var, j jVar) {
        super(0);
        this.f7940a = dVar;
        this.b = z4;
        this.f7941c = aVar;
        this.d = a0Var;
        this.e = jVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final AbstractC3250C invoke() {
        d0 d0Var = this.f7940a.d;
        InterfaceC0755h interfaceC0755hC = this.d.c();
        return d0Var.b(this.b, a.a(a.a(this.f7941c, null, false, null, interfaceC0755hC != null ? interfaceC0755hC.m() : null, 31), null, this.e.t(), null, null, 59));
    }
}
