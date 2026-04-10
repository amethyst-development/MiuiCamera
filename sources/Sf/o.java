package Sf;

import Bf.InterfaceC0755h;
import ag.C1196c;
import ag.C1199f;
import hg.C2718b;
import kotlin.jvm.internal.Lambda;
import rg.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends Lambda implements lf.l<q0, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f8469a = new o(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(q0 q0Var) {
        InterfaceC0755h interfaceC0755hC = q0Var.D0().c();
        if (interfaceC0755hC == null) {
            return Boolean.FALSE;
        }
        C1199f name = interfaceC0755hC.getName();
        C1196c c1196c = Af.c.f925f;
        return Boolean.valueOf(kotlin.jvm.internal.l.a(name, c1196c.f()) && kotlin.jvm.internal.l.a(C2718b.c(interfaceC0755hC), c1196c));
    }
}
