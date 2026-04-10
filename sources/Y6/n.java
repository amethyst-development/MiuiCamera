package Y6;

import J6.AbstractC0891a;
import J6.B;
import J6.C;
import J6.InterfaceC0893c;
import Z6.AbstractC1130a;
import Z6.Q;
import java.io.IOException;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class n extends AbstractC1130a<String[]> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f10284f;
    public final J6.n<Object> e;

    static {
        a7.o.e.getClass();
        a7.o.n(String.class);
        f10284f = new n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n() {
        super(String[].class);
        this.e = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // Z6.AbstractC1130a, X6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n<?> a(C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.n<Object> nVarG;
        Object objD;
        if (interfaceC0893c != null) {
            AbstractC0891a abstractC0891aD = c6.f3931a.d();
            R6.j jVarA = interfaceC0893c.a();
            nVarG = (jVarA == null || (objD = abstractC0891aD.d(jVarA)) == null) ? null : c6.G(jVarA, objD);
        }
        InterfaceC3687k.a aVar = InterfaceC3687k.a.f30271c;
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, String[].class);
        Boolean boolB = dVarK != null ? dVarK.b(aVar) : null;
        J6.n<Object> nVar = this.e;
        if (nVarG == null) {
            nVarG = nVar;
        }
        J6.n<Object> nVarJ = Q.j(c6, interfaceC0893c, nVarG);
        if (nVarJ == null) {
            nVarJ = c6.q(String.class, interfaceC0893c);
        }
        J6.n<Object> nVar2 = b7.i.v(nVarJ) ? null : nVarJ;
        return (nVar2 == nVar && Objects.equals(boolB, this.d)) ? this : new n(this, interfaceC0893c, nVar2, boolB);
    }

    @Override // J6.n
    public final boolean d(C c6, Object obj) {
        return ((String[]) obj).length == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r0 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // J6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        String[] strArr = (String[]) obj;
        if (strArr.length == 1) {
            Boolean bool = this.d;
            if (bool == null) {
                if (!c6.f3931a.r(B.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
                r(strArr, abstractC3745f, c6);
                return;
            }
        }
        abstractC3745f.K(strArr);
        r(strArr, abstractC3745f, c6);
        abstractC3745f.p();
    }

    @Override // X6.h
    public final X6.h<?> o(U6.h hVar) {
        return this;
    }

    @Override // Z6.AbstractC1130a
    public final J6.n<?> q(InterfaceC0893c interfaceC0893c, Boolean bool) {
        return new n(this, interfaceC0893c, this.e, bool);
    }

    /* JADX DEBUG: Method merged with bridge method: r(Ljava/lang/Object;Lz6/f;LJ6/C;)V */
    @Override // Z6.AbstractC1130a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void r(String[] strArr, AbstractC3745f abstractC3745f, C c6) throws IOException {
        int length = strArr.length;
        if (length == 0) {
            return;
        }
        int i10 = 0;
        J6.n<Object> nVar = this.e;
        if (nVar == null) {
            while (i10 < length) {
                String str = strArr[i10];
                if (str == null) {
                    abstractC3745f.t();
                } else {
                    abstractC3745f.O(str);
                }
                i10++;
            }
            return;
        }
        int length2 = strArr.length;
        while (i10 < length2) {
            String str2 = strArr[i10];
            if (str2 == null) {
                c6.o(abstractC3745f);
            } else {
                nVar.f(str2, abstractC3745f, c6);
            }
            i10++;
        }
    }

    public n(n nVar, InterfaceC0893c interfaceC0893c, J6.n<?> nVar2, Boolean bool) {
        super(nVar, interfaceC0893c, bool);
        this.e = nVar2;
    }
}
