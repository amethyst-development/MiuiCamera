package Xf;

import bg.AbstractC1383h;
import bg.C1382g;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class e {
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: bg.h$e<M extends bg.h$c<M>, T> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <M extends AbstractC1383h.c<M>, T> T a(AbstractC1383h.c<M> cVar, AbstractC1383h.e<M, T> extension) {
        l.f(cVar, "<this>");
        l.f(extension, "extension");
        if (cVar.g(extension)) {
            return (T) cVar.f(extension);
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: bg.h$e<M extends bg.h$c<M>, java.util.List<T>> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <M extends AbstractC1383h.c<M>, T> T b(AbstractC1383h.c<M> cVar, AbstractC1383h.e<M, List<T>> extension, int i10) {
        l.f(cVar, "<this>");
        l.f(extension, "extension");
        cVar.k(extension);
        C1382g<AbstractC1383h.d> c1382g = cVar.f11519a;
        c1382g.getClass();
        AbstractC1383h.d dVar = extension.d;
        if (!dVar.f11522c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objE = c1382g.e(dVar);
        if (i10 >= (objE == null ? 0 : ((List) objE).size())) {
            return null;
        }
        cVar.k(extension);
        if (!dVar.f11522c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objE2 = c1382g.e(dVar);
        if (objE2 != null) {
            return (T) extension.a(((List) objE2).get(i10));
        }
        throw new IndexOutOfBoundsException();
    }
}
