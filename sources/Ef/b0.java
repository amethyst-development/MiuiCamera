package Ef;

import Bf.InterfaceC0758k;
import ag.C1199f;
import fg.AbstractC2610g;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b0 extends a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public qg.j<AbstractC2610g<?>> f2338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Lambda f2339h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(InterfaceC0758k interfaceC0758k, Cf.h hVar, C1199f c1199f, boolean z4, Bf.U u10) {
        super(interfaceC0758k, hVar, c1199f, null, u10);
        if (interfaceC0758k == null) {
            G(0);
            throw null;
        }
        if (hVar == null) {
            G(1);
            throw null;
        }
        if (c1199f == null) {
            G(2);
            throw null;
        }
        if (u10 == null) {
            G(3);
            throw null;
        }
        this.f2337f = z4;
    }

    public static /* synthetic */ void G(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "annotations";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i10 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i10 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.a<qg.j<fg.g<?>>> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(qg.j<AbstractC2610g<?>> jVar, InterfaceC2906a<qg.j<AbstractC2610g<?>>> interfaceC2906a) {
        if (interfaceC2906a == 0) {
            G(5);
            throw null;
        }
        this.f2339h = (Lambda) interfaceC2906a;
        if (jVar == null) {
            jVar = (qg.j) interfaceC2906a.invoke();
        }
        this.f2338g = jVar;
    }

    @Override // Bf.e0
    public final AbstractC2610g<?> q0() {
        qg.j<AbstractC2610g<?>> jVar = this.f2338g;
        if (jVar != null) {
            return jVar.invoke();
        }
        return null;
    }

    @Override // Bf.e0
    public final boolean w() {
        return this.f2337f;
    }
}
