package Ef;

import Bf.AbstractC0763p;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Bf.InterfaceC0761n;
import Bf.U;
import ag.C1199f;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rg.o0;
import rg.q0;

/* JADX INFO: renamed from: Ef.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0803f extends AbstractC0814q implements Bf.Y {
    public final AbstractC0763p e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<? extends Bf.Z> f2341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0804g f2342g;

    /* JADX INFO: renamed from: Ef.f$a */
    public static final class a extends Lambda implements lf.l<q0, Boolean> {
        public a() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
        @Override // lf.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Boolean invoke(q0 q0Var) {
            boolean z4;
            q0 type = q0Var;
            kotlin.jvm.internal.l.e(type, "type");
            if (!Eg.J.f(type)) {
                InterfaceC0755h interfaceC0755hC = type.D0().c();
                z4 = (interfaceC0755hC instanceof Bf.Z) && !kotlin.jvm.internal.l.a(((Bf.Z) interfaceC0755hC).d(), AbstractC0803f.this);
            }
            return Boolean.valueOf(z4);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC0803f(InterfaceC0758k containingDeclaration, Cf.h hVar, C1199f c1199f, AbstractC0763p visibilityImpl) {
        U.a aVar = Bf.U.f1202v;
        kotlin.jvm.internal.l.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.f(visibilityImpl, "visibilityImpl");
        super(containingDeclaration, hVar, c1199f, aVar);
        this.e = visibilityImpl;
        this.f2342g = new C0804g(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Ef.AbstractC0814q, Ef.AbstractC0813p, Bf.InterfaceC0758k
    public final InterfaceC0755h a() {
        return this;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean e0() {
        return false;
    }

    @Override // Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        return this.e;
    }

    @Override // Bf.InterfaceC0755h
    public final rg.a0 i() {
        return this.f2342g;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean isExternal() {
        return false;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean m0() {
        return false;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.List<? extends Bf.Z>, java.util.List<Bf.Z> */
    @Override // Bf.InterfaceC0756i
    public final List<Bf.Z> n() {
        List list = this.f2341f;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.l.n("declaredTypeParametersImpl");
        throw null;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.j(this, d);
    }

    @Override // Bf.InterfaceC0756i
    public final boolean q() {
        return o0.d(((pg.p) this).u0(), new a(), null);
    }

    @Override // Ef.AbstractC0813p
    public final String toString() {
        return "typealias " + getName().b();
    }

    @Override // Ef.AbstractC0814q
    /* JADX INFO: renamed from: z0 */
    public final InterfaceC0761n a() {
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // Ef.AbstractC0814q, Ef.AbstractC0813p, Bf.InterfaceC0758k
    public final InterfaceC0758k a() {
        return this;
    }
}
