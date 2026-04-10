package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public final class J extends Q<Object> implements X6.i, X6.n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b7.k<Object, ?> f10437c;
    public final J6.i d;
    public final J6.n<Object> e;

    public J(b7.k<Object, ?> kVar, J6.i iVar, J6.n<?> nVar) {
        super(iVar);
        this.f10437c = kVar;
        this.d = iVar;
        this.e = nVar;
    }

    @Override // X6.i
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.n nVarB;
        J6.i outputType;
        b7.k<Object, ?> kVar = this.f10437c;
        J6.n nVar = this.e;
        J6.i iVar = this.d;
        if (nVar == null) {
            if (iVar == null) {
                c6.e();
                outputType = kVar.getOutputType();
            } else {
                outputType = iVar;
            }
            if (outputType.A()) {
                nVarB = nVar;
            } else {
                nVarB = c6.f3935h.a(outputType);
                if (nVarB == null && (nVarB = c6.f3932c.a(outputType)) == null && (nVarB = c6.j(outputType)) == null) {
                    nVarB = c6.z(outputType.f3983a);
                }
            }
        } else {
            nVarB = nVar;
            outputType = iVar;
        }
        if (nVarB instanceof X6.i) {
            nVarB = c6.B(nVarB, interfaceC0893c);
        }
        if (nVarB == nVar && outputType == iVar) {
            return this;
        }
        b7.i.F(this, J.class, "withDelegate");
        return new J(kVar, outputType, nVarB);
    }

    @Override // X6.n
    public final void b(J6.C c6) throws J6.k {
        Object obj = this.e;
        if (obj == null || !(obj instanceof X6.n)) {
            return;
        }
        ((X6.n) obj).b(c6);
    }

    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        Object objConvert = this.f10437c.convert(obj);
        if (objConvert == null) {
            return true;
        }
        J6.n<Object> nVar = this.e;
        if (nVar == null) {
            return false;
        }
        return nVar.d(c6, objConvert);
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        Object objConvert = this.f10437c.convert(obj);
        if (objConvert == null) {
            c6.o(abstractC3745f);
            return;
        }
        J6.n<Object> nVarX = this.e;
        if (nVarX == null) {
            nVarX = c6.x(objConvert.getClass());
        }
        nVarX.f(objConvert, abstractC3745f, c6);
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        Object objConvert = this.f10437c.convert(obj);
        J6.n<Object> nVarX = this.e;
        if (nVarX == null) {
            nVarX = c6.x(obj.getClass());
        }
        nVarX.g(objConvert, abstractC3745f, c6, hVar);
    }
}
