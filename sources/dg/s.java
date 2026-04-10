package dg;

import A.B2;
import A.B3;
import Bf.InterfaceC0748a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    /* JADX INFO: Add missing generic type declarations: [H] */
    public static final class a<H> extends Lambda implements lf.l<H, We.s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ag.g<H> f21541a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ag.g<H> gVar) {
            super(1);
            this.f21541a = gVar;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final We.s invoke(Object it) {
            kotlin.jvm.internal.l.e(it, "it");
            this.f21541a.add(it);
            return We.s.f9920a;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: java.util.Collection<? extends H> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <H> Collection<H> a(Collection<? extends H> collection, lf.l<? super H, ? extends InterfaceC0748a> descriptorByHandle) {
        kotlin.jvm.internal.l.f(collection, "<this>");
        kotlin.jvm.internal.l.f(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        Ag.g gVar = new Ag.g();
        while (!linkedList.isEmpty()) {
            Object objU = Xe.u.U(linkedList);
            Ag.g gVar2 = new Ag.g();
            ArrayList<B2> arrayListG = m.g(objU, linkedList, descriptorByHandle, new a(gVar2));
            if (arrayListG.size() == 1 && gVar2.isEmpty()) {
                Object objI0 = Xe.u.i0(arrayListG);
                kotlin.jvm.internal.l.e(objI0, "overridableGroup.single()");
                gVar.add(objI0);
            } else {
                B3 b32 = (Object) m.s(arrayListG, descriptorByHandle);
                InterfaceC0748a interfaceC0748aInvoke = descriptorByHandle.invoke(b32);
                for (B2 it : arrayListG) {
                    kotlin.jvm.internal.l.e(it, "it");
                    if (!m.k(interfaceC0748aInvoke, descriptorByHandle.invoke(it))) {
                        gVar2.add(it);
                    }
                }
                if (!gVar2.isEmpty()) {
                    gVar.addAll(gVar2);
                }
                gVar.add(b32);
            }
        }
        return gVar;
    }
}
