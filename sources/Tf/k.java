package Tf;

import Bf.E;
import Uf.a;
import bg.C1385j;
import java.util.Set;
import ng.C3057h;

/* JADX INFO: loaded from: classes6.dex */
public final class k {
    public static final Set<a.EnumC0112a> b = Jg.i.z(a.EnumC0112a.CLASS);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<a.EnumC0112a> f8659c = Xe.k.V(new a.EnumC0112a[]{a.EnumC0112a.FILE_FACADE, a.EnumC0112a.MULTIFILE_CLASS_PART});
    public static final Zf.e d;
    public static final Zf.e e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ng.l f8660a;

    static {
        new Zf.e(false, new int[]{1, 1, 2});
        d = new Zf.e(false, new int[]{1, 1, 11});
        e = new Zf.e(false, new int[]{1, 1, 13});
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pg.m a(E descriptor, r kotlinClass) {
        We.j<Zf.f, Vf.k> jVarH;
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(kotlinClass, "kotlinClass");
        Uf.a aVarB = kotlinClass.b();
        String[] strArr = aVarB.f8795c;
        if (strArr == null) {
            strArr = aVarB.d;
        }
        if (strArr != null) {
            if (!f8659c.contains(aVarB.f8794a)) {
                strArr = null;
            }
        }
        if (strArr == null) {
            return null;
        }
        String[] strArr2 = kotlinClass.b().e;
        try {
            if (strArr2 == null) {
                return null;
            }
            try {
                jVarH = Zf.h.h(strArr, strArr2);
            } catch (C1385j e2) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e2);
            }
        } catch (Throwable th2) {
            c().f26855c.getClass();
            if (kotlinClass.b().b.b(Ag.c.y(c().f26855c))) {
                throw th2;
            }
            jVarH = null;
        }
        if (jVarH == null) {
            return null;
        }
        Zf.f fVar = jVarH.f9910a;
        Vf.k kVar = jVarH.b;
        d(kotlinClass);
        e(kotlinClass);
        m mVar = new m(kotlinClass, kVar, fVar, b(kotlinClass));
        return new pg.m(descriptor, kVar, fVar, kotlinClass.b().b, mVar, c(), "scope for " + mVar + " in " + descriptor, j.f8658a);
    }

    public final pg.i b(r rVar) {
        c().f26855c.getClass();
        pg.i iVar = pg.i.f27533a;
        int i10 = rVar.b().f8797g;
        if (((i10 & 64) != 0) && (i10 & 32) == 0) {
            return pg.i.b;
        }
        int i11 = rVar.b().f8797g;
        return ((i11 & 16) == 0 || (i11 & 32) != 0) ? iVar : pg.i.f27534c;
    }

    public final ng.l c() {
        ng.l lVar = this.f8660a;
        if (lVar != null) {
            return lVar;
        }
        kotlin.jvm.internal.l.n("components");
        throw null;
    }

    public final ng.t<Zf.e> d(r rVar) {
        c().f26855c.getClass();
        if (rVar.b().b.b(Ag.c.y(c().f26855c))) {
            return null;
        }
        Zf.e eVar = rVar.b().b;
        Zf.e eVar2 = Zf.e.f10611g;
        Zf.e eVarY = Ag.c.y(c().f26855c);
        Zf.e eVarY2 = Ag.c.y(c().f26855c);
        Zf.e eVar3 = rVar.b().b;
        eVarY2.getClass();
        Zf.e eVar4 = eVar3.f10613f ? eVar2 : Zf.e.f10612h;
        eVar4.getClass();
        int i10 = eVarY2.b;
        int i11 = eVar4.b;
        return new ng.t<>(eVar, eVar2, eVarY, (i11 <= i10 && (i11 < i10 || eVar4.f10173c <= eVarY2.f10173c)) ? eVarY2 : eVar4, rVar.getLocation(), rVar.d());
    }

    public final boolean e(r rVar) {
        c().f26855c.getClass();
        c().f26855c.getClass();
        return (rVar.b().f8797g & 2) != 0 && rVar.b().b.equals(d);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C3057h f(r rVar) {
        String[] strArr;
        We.j<Zf.f, Vf.b> jVarF;
        Uf.a aVarB = rVar.b();
        String[] strArr2 = aVarB.f8795c;
        if (strArr2 == null) {
            strArr2 = aVarB.d;
        }
        if (strArr2 != null) {
            if (!b.contains(aVarB.f8794a)) {
                strArr2 = null;
            }
        }
        if (strArr2 == null || (strArr = rVar.b().e) == null) {
            return null;
        }
        try {
            try {
                jVarF = Zf.h.f(strArr2, strArr);
            } catch (C1385j e2) {
                throw new IllegalStateException("Could not read data from " + rVar.getLocation(), e2);
            }
        } catch (Throwable th2) {
            c().f26855c.getClass();
            if (rVar.b().b.b(Ag.c.y(c().f26855c))) {
                throw th2;
            }
            jVarF = null;
        }
        if (jVarF == null) {
            return null;
        }
        Zf.f fVar = jVarF.f9910a;
        Vf.b bVar = jVarF.b;
        d(rVar);
        e(rVar);
        return new C3057h(fVar, bVar, rVar.b().b, new s(rVar, b(rVar)));
    }
}
