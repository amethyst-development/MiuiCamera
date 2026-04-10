package Ef;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0751d;
import Bf.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import rg.m0;

/* JADX INFO: loaded from: classes6.dex */
public final class W extends Lambda implements InterfaceC2906a<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f2320a;
    public final /* synthetic */ InterfaceC0751d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(V v2, InterfaceC0751d interfaceC0751d) {
        super(0);
        this.f2320a = v2;
        this.b = interfaceC0751d;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final V invoke() {
        V v2 = this.f2320a;
        qg.l lVar = v2.f2316c0;
        InterfaceC0751d interfaceC0751d = this.b;
        Cf.h annotations = interfaceC0751d.getAnnotations();
        InterfaceC0749b.a kind = interfaceC0751d.getKind();
        kotlin.jvm.internal.l.e(kind, "underlyingConstructorDescriptor.kind");
        pg.p pVar = v2.f2317d0;
        Bf.U source = pVar.getSource();
        kotlin.jvm.internal.l.e(source, "typeAliasDescriptor.source");
        V v10 = new V(lVar, v2.f2317d0, interfaceC0751d, v2, annotations, kind, source);
        V.f2314g0.getClass();
        m0 m0VarD = pVar.h() == null ? null : m0.d(pVar.W());
        if (m0VarD == null) {
            return null;
        }
        Bf.P pZ = interfaceC0751d.Z();
        AbstractC0801d abstractC0801dB = pZ != null ? pZ.b(m0VarD) : null;
        List<Bf.P> listW0 = interfaceC0751d.w0();
        kotlin.jvm.internal.l.e(listW0, "underlyingConstructorDes…contextReceiverParameters");
        List<Bf.P> list = listW0;
        ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Bf.P) it.next()).b(m0VarD));
        }
        List<Bf.Z> listN = pVar.n();
        List<d0> listE = v2.e();
        AbstractC3250C abstractC3250C = v2.f2383g;
        kotlin.jvm.internal.l.c(abstractC3250C);
        v10.F0(null, abstractC0801dB, arrayList, listN, listE, abstractC3250C, Bf.A.f1182a, pVar.e);
        return v10;
    }
}
