package rg;

import Bf.InterfaceC0755h;
import tg.C3393i;

/* JADX INFO: renamed from: rg.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3267n implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28026a;

    public abstract boolean e(InterfaceC0755h interfaceC0755h);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0) || obj.hashCode() != hashCode()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (a0Var.getParameters().size() != getParameters().size()) {
            return false;
        }
        InterfaceC0755h interfaceC0755hC = c();
        InterfaceC0755h interfaceC0755hC2 = a0Var.c();
        if (interfaceC0755hC2 == null || C3393i.f(interfaceC0755hC) || dg.i.o(interfaceC0755hC) || C3393i.f(interfaceC0755hC2) || dg.i.o(interfaceC0755hC2)) {
            return false;
        }
        return e(interfaceC0755hC2);
    }

    public final int hashCode() {
        int i10 = this.f28026a;
        if (i10 != 0) {
            return i10;
        }
        InterfaceC0755h interfaceC0755hC = c();
        int iIdentityHashCode = (C3393i.f(interfaceC0755hC) || dg.i.o(interfaceC0755hC)) ? System.identityHashCode(this) : dg.i.g(interfaceC0755hC).f10867a.hashCode();
        this.f28026a = iIdentityHashCode;
        return iIdentityHashCode;
    }
}
