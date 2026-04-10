package Kf;

import Bf.InterfaceC0752e;
import ag.C1196c;
import ag.C1199f;
import fg.AbstractC2610g;
import fg.C2605b;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Kf.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0904e extends AbstractC0901b<Cf.c> {
    public static List l(AbstractC2610g abstractC2610g) {
        if (!(abstractC2610g instanceof C2605b)) {
            return abstractC2610g instanceof fg.j ? Bg.l.q(((fg.j) abstractC2610g).f22165c.c()) : Xe.w.f10168a;
        }
        Iterable iterable = (Iterable) ((C2605b) abstractC2610g).f22162a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Xe.q.H(arrayList, l((AbstractC2610g) it.next()));
        }
        return arrayList;
    }

    @Override // Kf.AbstractC0901b
    public final ArrayList a(Object obj, boolean z4) {
        Cf.c cVar = (Cf.c) obj;
        kotlin.jvm.internal.l.f(cVar, "<this>");
        Map<C1199f, AbstractC2610g<?>> mapB = cVar.b();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<C1199f, AbstractC2610g<?>> entry : mapB.entrySet()) {
            Xe.q.H(arrayList, (!z4 || kotlin.jvm.internal.l.a(entry.getKey(), B.b)) ? l(entry.getValue()) : Xe.w.f10168a);
        }
        return arrayList;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // Kf.AbstractC0901b
    public final C1196c e(Cf.c cVar) {
        Cf.c cVar2 = cVar;
        kotlin.jvm.internal.l.f(cVar2, "<this>");
        return cVar2.c();
    }

    @Override // Kf.AbstractC0901b
    public final InterfaceC0752e f(Object obj) {
        Cf.c cVar = (Cf.c) obj;
        kotlin.jvm.internal.l.f(cVar, "<this>");
        InterfaceC0752e interfaceC0752eD = C2718b.d(cVar);
        kotlin.jvm.internal.l.c(interfaceC0752eD);
        return interfaceC0752eD;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Iterable' to match base method */
    @Override // Kf.AbstractC0901b
    public final Iterable<Cf.c> g(Cf.c cVar) {
        Cf.h annotations;
        Cf.c cVar2 = cVar;
        kotlin.jvm.internal.l.f(cVar2, "<this>");
        InterfaceC0752e interfaceC0752eD = C2718b.d(cVar2);
        return (interfaceC0752eD == null || (annotations = interfaceC0752eD.getAnnotations()) == null) ? Xe.w.f10168a : annotations;
    }
}
