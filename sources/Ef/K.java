package Ef;

import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Cf.h;
import ag.C1196c;

/* JADX INFO: loaded from: classes6.dex */
public abstract class K extends AbstractC0814q implements Bf.E {
    public final C1196c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2272f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(Bf.B module, C1196c fqName) {
        super(module, h.a.f1738a, fqName.g(), Bf.U.f1202v);
        kotlin.jvm.internal.l.f(module, "module");
        kotlin.jvm.internal.l.f(fqName, "fqName");
        this.e = fqName;
        this.f2272f = "package " + fqName + " of " + module;
    }

    @Override // Bf.E
    public final C1196c c() {
        return this.e;
    }

    @Override // Ef.AbstractC0814q, Bf.InterfaceC0761n
    public Bf.U getSource() {
        return Bf.U.f1202v;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.d(this, d);
    }

    @Override // Ef.AbstractC0813p
    public String toString() {
        return this.f2272f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: d()LBf/k; */
    @Override // Ef.AbstractC0814q, Bf.InterfaceC0758k
    public final Bf.B d() {
        InterfaceC0758k interfaceC0758kD = super.d();
        kotlin.jvm.internal.l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (Bf.B) interfaceC0758kD;
    }
}
