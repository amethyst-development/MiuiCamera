package ng;

import Bf.U;
import ag.C1195b;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: ng.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3043D implements InterfaceC3058i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xf.d f26818a;
    public final Wf.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f26819c;
    public final LinkedHashMap d;

    public C3043D(Vf.l lVar, Xf.d dVar, Wf.a aVar, p pVar) {
        this.f26818a = dVar;
        this.b = aVar;
        this.f26819c = pVar;
        List<Vf.b> list = lVar.f9253g;
        kotlin.jvm.internal.l.e(list, "proto.class_List");
        List<Vf.b> list2 = list;
        int iH = Xe.F.H(Xe.m.y(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iH < 16 ? 16 : iH);
        for (Object obj : list2) {
            linkedHashMap.put(Ag.a.q(this.f26818a, ((Vf.b) obj).e), obj);
        }
        this.d = linkedHashMap;
    }

    @Override // ng.InterfaceC3058i
    public final C3057h a(C1195b classId) {
        kotlin.jvm.internal.l.f(classId, "classId");
        Vf.b bVar = (Vf.b) this.d.get(classId);
        if (bVar == null) {
            return null;
        }
        this.f26819c.invoke(classId);
        return new C3057h(this.f26818a, bVar, this.b, U.f1202v);
    }
}
