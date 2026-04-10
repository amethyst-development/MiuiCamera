package yf;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Ef.I;
import ag.C1196c;
import ag.C1199f;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements lf.l<C1199f, InterfaceC0752e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f30424a;

    public i(j jVar) {
        this.f30424a = jVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final InterfaceC0752e invoke(C1199f c1199f) {
        C1199f c1199f2 = c1199f;
        I iK = this.f30424a.k();
        C1196c c1196c = m.f30450k;
        kg.i iVarL = iK.x(c1196c).l();
        if (iVarL == null) {
            j.a(11);
            throw null;
        }
        InterfaceC0755h interfaceC0755hE = ((kg.a) iVarL).e(c1199f2, Jf.b.f4081a);
        if (interfaceC0755hE == null) {
            throw new AssertionError("Built-in class " + c1196c.c(c1199f2) + " is not found");
        }
        if (interfaceC0755hE instanceof InterfaceC0752e) {
            return (InterfaceC0752e) interfaceC0755hE;
        }
        throw new AssertionError("Must be a class descriptor " + c1199f2 + ", but was " + interfaceC0755hE);
    }
}
