package Y6;

import J6.B;
import J6.C;
import J6.InterfaceC0893c;
import Z6.H;
import Z6.Q;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class o extends H<Collection<String>> {
    public static final o d = new o(Collection.class);

    public static void p(Collection collection, AbstractC3745f abstractC3745f, C c6) throws IOException {
        int i10 = 0;
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str == null) {
                    c6.o(abstractC3745f);
                } else {
                    abstractC3745f.O(str);
                }
                i10++;
            }
        } catch (Exception e) {
            Q.m(c6, e, collection, i10);
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r2 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // J6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        Collection collection = (Collection) obj;
        if (collection.size() == 1) {
            Boolean bool = this.f10435c;
            if (bool == null) {
                if (!c6.f3931a.r(B.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
                p(collection, abstractC3745f, c6);
                return;
            }
        }
        abstractC3745f.K(collection);
        p(collection, abstractC3745f, c6);
        abstractC3745f.p();
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        Collection collection = (Collection) obj;
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(collection, EnumC3751l.START_ARRAY));
        abstractC3745f.j(collection);
        p(collection, abstractC3745f, c6);
        hVar.f(abstractC3745f, cVarE);
    }

    @Override // Z6.H
    public final J6.n<?> o(InterfaceC0893c interfaceC0893c, Boolean bool) {
        return new o(this, bool);
    }
}
