package rg;

import A3.s2;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
import rg.c0;
import rg.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 extends Lambda implements lf.l<d0.a, AbstractC3250C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f28008a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(d0 d0Var) {
        super(1);
        this.f28008a = d0Var;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final AbstractC3250C invoke(d0.a aVar) {
        f0 f0VarF;
        d0.a aVar2 = aVar;
        Bf.Z typeParameter = aVar2.f28005a;
        d0 d0Var = this.f28008a;
        d0Var.getClass();
        Pf.a aVar3 = aVar2.b;
        Set<Bf.Z> setB = aVar3.b();
        if (setB != null && setB.contains(typeParameter.a())) {
            return d0Var.a(aVar3);
        }
        J jM = typeParameter.m();
        kotlin.jvm.internal.l.e(jM, "typeParameter.defaultType");
        LinkedHashSet<Bf.Z> linkedHashSet = new LinkedHashSet();
        s2.h(jM, jM, linkedHashSet, setB);
        int iH = Xe.F.H(Xe.m.y(linkedHashSet, 10));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
        for (Bf.Z z4 : linkedHashSet) {
            if (setB == null || !setB.contains(z4)) {
                aVar3.getClass();
                kotlin.jvm.internal.l.f(typeParameter, "typeParameter");
                Set<Bf.Z> set = aVar3.e;
                f0VarF = d0Var.f28003a.f(z4, aVar3, d0Var, d0Var.b(z4, Pf.a.a(aVar3, null, false, set != null ? Xe.I.C(set, typeParameter) : Jg.i.z(typeParameter), null, 47)));
            } else {
                f0VarF = o0.l(z4, aVar3);
            }
            linkedHashMap.put(z4.i(), f0VarF);
        }
        c0.a aVar4 = c0.b;
        m0 m0VarE = m0.e(new b0(linkedHashMap, false));
        List<AbstractC3250C> upperBounds = typeParameter.getUpperBounds();
        kotlin.jvm.internal.l.e(upperBounds, "typeParameter.upperBounds");
        Ye.g gVarC = d0Var.c(m0VarE, upperBounds, aVar3);
        if (gVarC.f10329a.isEmpty()) {
            return d0Var.a(aVar3);
        }
        if (gVarC.f10329a.f10317i == 1) {
            return (AbstractC3250C) Xe.u.i0(gVarC);
        }
        throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
    }
}
