package Bg;

import java.util.Iterator;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public class q extends l {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Iterator f1268a;

        public a(Iterator it) {
            this.f1268a = it;
        }

        @Override // Bg.h
        public final Iterator<T> iterator() {
            return this.f1268a;
        }
    }

    public static <T> h<T> A(InterfaceC2906a<? extends T> nextFunction) {
        kotlin.jvm.internal.l.f(nextFunction, "nextFunction");
        return y(new g(nextFunction, new n(nextFunction)));
    }

    public static h B(lf.l nextFunction, Object obj) {
        kotlin.jvm.internal.l.f(nextFunction, "nextFunction");
        return obj == null ? d.f1249a : new g(new m(obj, 0), nextFunction);
    }

    public static <T> h<T> x(Iterator<? extends T> it) {
        kotlin.jvm.internal.l.f(it, "<this>");
        return y(new a(it));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Bg.h<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> h<T> y(h<? extends T> hVar) {
        return hVar instanceof Bg.a ? hVar : new Bg.a(hVar);
    }

    public static final f z(h hVar) {
        o oVar = new o(0);
        if (!(hVar instanceof y)) {
            return new f(hVar, new p(0), oVar);
        }
        y yVar = (y) hVar;
        return new f(yVar.f1277a, yVar.b, oVar);
    }
}
