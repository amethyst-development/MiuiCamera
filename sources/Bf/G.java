package Bf;

import ag.C1196c;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class G implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1193a;

    public static final class a extends Lambda implements lf.l<E, C1196c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1194a = new a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final C1196c invoke(E e) {
            E it = e;
            kotlin.jvm.internal.l.f(it, "it");
            return it.c();
        }
    }

    public static final class b extends Lambda implements lf.l<C1196c, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1196c f1195a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1196c c1196c) {
            super(1);
            this.f1195a = c1196c;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(C1196c c1196c) {
            C1196c it = c1196c;
            kotlin.jvm.internal.l.f(it, "it");
            return Boolean.valueOf(!it.d() && kotlin.jvm.internal.l.a(it.e(), this.f1195a));
        }
    }

    public G(ArrayList arrayList) {
        this.f1193a = arrayList;
    }

    @Override // Bf.H
    public final boolean a(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        ArrayList arrayList = this.f1193a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.l.a(((E) it.next()).c(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // Bf.F
    public final List<E> b(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        ArrayList arrayList = this.f1193a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (kotlin.jvm.internal.l.a(((E) obj).c(), fqName)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @Override // Bf.H
    public final void c(C1196c fqName, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        for (Object obj : this.f1193a) {
            if (kotlin.jvm.internal.l.a(((E) obj).c(), fqName)) {
                arrayList.add(obj);
            }
        }
    }

    @Override // Bf.F
    public final Collection<C1196c> g(C1196c fqName, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        return Bg.w.K(Bg.w.E(Bg.w.I(Xe.u.N(this.f1193a), a.f1194a), new b(fqName)));
    }
}
