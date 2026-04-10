package Bf;

import ag.C1199f;
import java.util.List;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: Bf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0750c implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f1210a;
    public final InterfaceC0756i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1211c;

    public C0750c(Z z4, InterfaceC0756i declarationDescriptor, int i10) {
        kotlin.jvm.internal.l.f(declarationDescriptor, "declarationDescriptor");
        this.f1210a = z4;
        this.b = declarationDescriptor;
        this.f1211c = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Bf.InterfaceC0755h, Bf.InterfaceC0758k
    public final InterfaceC0755h a() {
        return this.f1210a.a();
    }

    @Override // Bf.Z
    public final qg.l a0() {
        return this.f1210a.a0();
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        return this.b;
    }

    @Override // Cf.a
    public final Cf.h getAnnotations() {
        return this.f1210a.getAnnotations();
    }

    @Override // Bf.Z
    public final int getIndex() {
        return this.f1210a.getIndex() + this.f1211c;
    }

    @Override // Bf.InterfaceC0758k
    public final C1199f getName() {
        return this.f1210a.getName();
    }

    @Override // Bf.InterfaceC0761n
    public final U getSource() {
        return this.f1210a.getSource();
    }

    @Override // Bf.Z
    public final List<AbstractC3250C> getUpperBounds() {
        return this.f1210a.getUpperBounds();
    }

    @Override // Bf.Z, Bf.InterfaceC0755h
    public final rg.a0 i() {
        return this.f1210a.i();
    }

    @Override // Bf.InterfaceC0755h
    public final rg.J m() {
        return this.f1210a.m();
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) this.f1210a.n0(interfaceC0760m, d);
    }

    @Override // Bf.Z
    public final boolean p() {
        return this.f1210a.p();
    }

    @Override // Bf.Z
    public final int r() {
        return this.f1210a.r();
    }

    public final String toString() {
        return this.f1210a + "[inner-copy]";
    }

    @Override // Bf.Z
    public final boolean z() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k a() {
        return this.f1210a.a();
    }

    @Override // Bf.Z, Bf.InterfaceC0755h, Bf.InterfaceC0758k
    public final Z a() {
        return this.f1210a.a();
    }
}
