package Y6;

import J6.B;
import J6.C;
import J6.InterfaceC0893c;
import Z6.H;
import Z6.Q;
import java.io.IOException;
import java.util.List;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class g extends H<List<String>> {
    public static final g d = new g(List.class);

    public static void p(List list, AbstractC3745f abstractC3745f, C c6, int i10) throws IOException {
        for (int i11 = 0; i11 < i10; i11++) {
            try {
                String str = (String) list.get(i11);
                if (str == null) {
                    c6.o(abstractC3745f);
                } else {
                    abstractC3745f.O(str);
                }
            } catch (Exception e) {
                Q.m(c6, e, list, i11);
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r4 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // J6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        List list = (List) obj;
        int size = list.size();
        if (size == 1) {
            Boolean bool = this.f10435c;
            if (bool == null) {
                if (!c6.f3931a.r(B.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
                p(list, abstractC3745f, c6, 1);
                return;
            }
        }
        abstractC3745f.K(list);
        p(list, abstractC3745f, c6, size);
        abstractC3745f.p();
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        List list = (List) obj;
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(list, EnumC3751l.START_ARRAY));
        abstractC3745f.j(list);
        p(list, abstractC3745f, c6, list.size());
        hVar.f(abstractC3745f, cVarE);
    }

    @Override // Z6.H
    public final J6.n<?> o(InterfaceC0893c interfaceC0893c, Boolean bool) {
        return new g(this, bool);
    }
}
