package Cf;

import Bg.f;
import Bg.w;
import Xe.u;
import ag.C1196c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<h> f1743a;

    public static final class a extends Lambda implements lf.l<h, c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1196c f1744a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1196c c1196c) {
            super(1);
            this.f1744a = c1196c;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final c invoke(h hVar) {
            h it = hVar;
            kotlin.jvm.internal.l.f(it, "it");
            return it.a(this.f1744a);
        }
    }

    public static final class b extends Lambda implements lf.l<h, Bg.h<? extends c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f1745a = new b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Bg.h<? extends c> invoke(h hVar) {
            h it = hVar;
            kotlin.jvm.internal.l.f(it, "it");
            return u.N(it);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends Cf.h> */
    /* JADX WARN: Multi-variable type inference failed */
    public k(List<? extends h> list) {
        this.f1743a = list;
    }

    @Override // Cf.h
    public final c a(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        return (c) w.G(w.J(u.N(this.f1743a), new a(fqName)));
    }

    @Override // Cf.h
    public final boolean e(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        Iterator it = u.N(this.f1743a).f10166a.iterator();
        while (it.hasNext()) {
            if (((h) it.next()).e(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // Cf.h
    public final boolean isEmpty() {
        List<h> list = this.f1743a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((h) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator<c> iterator() {
        return new f.a(w.H(u.N(this.f1743a), b.f1745a));
    }

    public k(h... hVarArr) {
        this.f1743a = Xe.k.T(hVarArr);
    }
}
