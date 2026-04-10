package Sf;

import A.B2;
import Bf.Z;
import Sf.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;
import rg.I;
import rg.a0;
import rg.f0;
import rg.q0;
import sg.InterfaceC3354b;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends Lambda implements lf.l<a.C0099a, Iterable<? extends a.C0099a>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a<Object> f8426a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar) {
        super(1);
        this.f8426a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Iterable<? extends a.C0099a> invoke(a.C0099a c0099a) {
        a0 a0VarZ;
        a.C0099a c0099a2;
        Cf.a aVarG;
        a.C0099a it = c0099a;
        kotlin.jvm.internal.l.f(it, "it");
        a<Object> aVar = this.f8426a;
        boolean z4 = ((u) aVar).e;
        sg.o oVar = sg.o.f28369a;
        ug.g gVar = it.f8422a;
        if (z4) {
            if (((gVar == null || (aVarG = InterfaceC3354b.a.g(gVar)) == null || !(aVarG instanceof I)) ? null : (I) aVarG) != null) {
                return null;
            }
        }
        if (gVar == null || (a0VarZ = oVar.z(gVar)) == null) {
            return null;
        }
        List<Z> parameters = a0VarZ.getParameters();
        kotlin.jvm.internal.l.e(parameters, "this.parameters");
        List<Z> list = parameters;
        if (!(gVar instanceof AbstractC3250C)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(gVar);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, gVar.getClass(), sb2).toString());
        }
        List<f0> listB0 = ((AbstractC3250C) gVar).B0();
        Iterator<T> it2 = list.iterator();
        Iterator<T> it3 = listB0.iterator();
        ArrayList arrayList = new ArrayList(Math.min(Xe.m.y(list, 10), Xe.m.y(listB0, 10)));
        while (it2.hasNext() && it3.hasNext()) {
            Object next = it2.next();
            ug.j jVar = (ug.j) it3.next();
            ug.l lVar = (ug.l) next;
            boolean zJ = InterfaceC3354b.a.J(jVar);
            Kf.x xVar = it.b;
            if (zJ) {
                c0099a2 = new a.C0099a(null, xVar, lVar);
            } else {
                q0 q0VarO = InterfaceC3354b.a.o(jVar);
                aVar.getClass();
                c0099a2 = new a.C0099a(q0VarO, ((u) aVar).e().b(xVar, q0VarO.getAnnotations()), lVar);
            }
            arrayList.add(c0099a2);
        }
        return arrayList;
    }
}
