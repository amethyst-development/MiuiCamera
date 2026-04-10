package Sf;

import A.B2;
import Bf.Z;
import Kf.C0904e;
import Of.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.D;
import rg.AbstractC3250C;
import sg.InterfaceC3354b;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a<TAnnotation> {

    /* JADX INFO: renamed from: Sf.a$a, reason: collision with other inner class name */
    public static final class C0099a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ug.g f8422a;
        public final Kf.x b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ug.l f8423c;

        public C0099a(ug.g gVar, Kf.x xVar, ug.l lVar) {
            this.f8422a = gVar;
            this.b = xVar;
            this.f8423c = lVar;
        }
    }

    public static void a(Object obj, ArrayList arrayList, d dVar) {
        arrayList.add(obj);
        Iterable<? extends C0099a> iterableInvoke = dVar.invoke(obj);
        if (iterableInvoke != null) {
            Iterator<? extends C0099a> it = iterableInvoke.iterator();
            while (it.hasNext()) {
                a(it.next(), arrayList, dVar);
            }
        }
    }

    public static k c(ug.g gVar) {
        sg.o oVar = sg.o.f28369a;
        if (InterfaceC3354b.a.E(oVar.p(gVar))) {
            return k.b;
        }
        if (InterfaceC3354b.a.E(oVar.U(gVar))) {
            return null;
        }
        return k.f8437c;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x00b2 */
    /* JADX DEBUG: Type inference failed for r0v17. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r2v1. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r3v0. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r3v1. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public final l b(ug.l lVar) {
        ?? arrayList;
        k kVar;
        kotlin.jvm.internal.l.f(lVar, "<this>");
        if (!(lVar instanceof z)) {
            return null;
        }
        if (!(lVar instanceof Z)) {
            StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb2.append(lVar);
            sb2.append(", ");
            throw new IllegalArgumentException(B2.h(D.f23411a, lVar.getClass(), sb2).toString());
        }
        List<AbstractC3250C> upperBounds = ((Z) lVar).getUpperBounds();
        kotlin.jvm.internal.l.e(upperBounds, "this.upperBounds");
        List<AbstractC3250C> list = upperBounds;
        boolean z4 = list instanceof Collection;
        if (!z4 || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!InterfaceC3354b.a.A((ug.g) it.next())) {
                    if (!z4 || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (c((ug.g) it2.next()) != null) {
                                arrayList = upperBounds;
                                break;
                            }
                        }
                    }
                    if (!z4 || !list.isEmpty()) {
                        for (ug.g gVar : list) {
                            kotlin.jvm.internal.l.f(gVar, "<this>");
                            if (E2.x.h((AbstractC3250C) gVar) != null) {
                                arrayList = new ArrayList();
                                for (ug.g gVar2 : list) {
                                    kotlin.jvm.internal.l.f(gVar2, "<this>");
                                    AbstractC3250C abstractC3250CH = E2.x.h((AbstractC3250C) gVar2);
                                    if (abstractC3250CH != null) {
                                        arrayList.add(abstractC3250CH);
                                    }
                                }
                                Iterable iterable = (Iterable) arrayList;
                                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                    kVar = k.b;
                                } else {
                                    Iterator it3 = iterable.iterator();
                                    while (it3.hasNext()) {
                                        if (!InterfaceC3354b.a.G((ug.g) it3.next())) {
                                            kVar = k.f8437c;
                                            break;
                                        }
                                    }
                                    kVar = k.b;
                                }
                                return new l(kVar, arrayList != upperBounds);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [We.f, java.lang.Object] */
    public final ArrayList d(ug.g gVar) {
        u uVar = (u) this;
        Kf.x xVar = (Kf.x) uVar.f8478c.d.getValue();
        C0904e c0904eE = uVar.e();
        kotlin.jvm.internal.l.f(gVar, "<this>");
        C0099a c0099a = new C0099a(gVar, c0904eE.b(xVar, ((AbstractC3250C) gVar).getAnnotations()), null);
        d dVar = new d(this);
        ArrayList arrayList = new ArrayList(1);
        a(c0099a, arrayList, dVar);
        return arrayList;
    }
}
