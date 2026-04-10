package O6;

import N6.C0963c;
import com.xiaomi.onetrack.api.al;
import java.io.IOException;
import java.util.Set;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class J extends M6.c {
    @Override // M6.c
    public final Object M0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (this.f5126i != null) {
            return m0(abstractC3748i, gVar);
        }
        J6.j<Object> jVar = this.f5124g;
        M6.x xVar = this.f5123f;
        if (jVar != null) {
            return xVar.w(gVar, jVar.e(abstractC3748i, gVar));
        }
        J6.i iVar = this.d;
        boolean zV = iVar.v();
        Class<?> cls = iVar.f3983a;
        if (zV) {
            gVar.x(cls, xVar, "abstract type (need to add/enable type information?)", new Object[0]);
            throw null;
        }
        boolean zH = xVar.h();
        boolean zJ = xVar.j();
        if (!zH && !zJ) {
            gVar.x(cls, xVar, "Throwable needs a default constructor, a single-String-arg constructor; or explicit @JsonCreator", new Object[0]);
            throw null;
        }
        Throwable th2 = null;
        Object[] objArr = null;
        Throwable[] thArr = null;
        int i10 = 0;
        while (!abstractC3748i.P(EnumC3751l.END_OBJECT)) {
            String strD = abstractC3748i.d();
            C0963c c0963c = this.f5129l;
            M6.u uVarF = c0963c.f(strD);
            abstractC3748i.Y();
            if (uVarF != null) {
                if (th2 != null) {
                    uVarF.g(abstractC3748i, gVar, th2);
                } else {
                    if (objArr == null) {
                        int i11 = c0963c.f5625c;
                        objArr = new Object[i11 + i11];
                    }
                    int i12 = i10 + 1;
                    objArr[i10] = uVarF;
                    i10 += 2;
                    objArr[i12] = uVarF.f(abstractC3748i, gVar);
                }
            } else if (al.f19808o.equalsIgnoreCase(strD) && zH) {
                th2 = (Throwable) xVar.t(gVar, abstractC3748i.M());
            } else {
                Set<String> set = this.f5132o;
                if (set != null && set.contains(strD)) {
                    abstractC3748i.c0();
                } else if ("suppressed".equalsIgnoreCase(strD)) {
                    thArr = (Throwable[]) gVar.P(Throwable[].class, abstractC3748i);
                } else if ("localizedMessage".equalsIgnoreCase(strD)) {
                    abstractC3748i.c0();
                } else {
                    M6.t tVar = this.f5131n;
                    if (tVar != null) {
                        tVar.c(gVar, th2, strD, abstractC3748i);
                    } else {
                        B0(gVar, th2, strD, abstractC3748i);
                    }
                }
            }
            abstractC3748i.Y();
        }
        if (th2 == null) {
            th2 = zH ? (Throwable) xVar.t(gVar, null) : (Throwable) xVar.v(gVar);
        }
        if (objArr != null) {
            for (int i13 = 0; i13 < i10; i13 += 2) {
                ((M6.u) objArr[i13]).x(th2, objArr[i13 + 1]);
            }
        }
        if (thArr != null) {
            for (Throwable th3 : thArr) {
                th2.addSuppressed(th3);
            }
        }
        return th2;
    }

    @Override // M6.c, M6.d, J6.j
    public final J6.j<Object> p(b7.t tVar) {
        return new J(this, tVar);
    }
}
