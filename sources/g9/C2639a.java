package g9;

import I6.n;
import J6.t;
import L6.q;
import X6.j;
import fc.C2588a;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import y6.EnumC3675P;
import y6.InterfaceC3682f;
import y6.InterfaceC3694r;
import z6.AbstractC3745f;
import z6.C3743d;
import z6.C3749j;

/* JADX INFO: renamed from: g9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2639a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f22223a = a(false);
    public static final InterfaceC2640b b;

    static {
        a(true);
        try {
            b = (InterfaceC2640b) C2639a.class.getClassLoader().loadClass("com.xiaomi.ai.api.AIApiNameMapping").newInstance();
        } catch (Throwable th2) {
            throw new IllegalStateException(th2);
        }
    }

    public static t a(boolean z4) {
        j.a aVar = new j.a();
        if (!z4) {
            aVar.f3933f = new l(Object.class);
        }
        t tVar = new t();
        tVar.e = aVar;
        tVar.o(EnumC3675P.b, InterfaceC3682f.a.f30267c);
        tVar.o(EnumC3675P.f30261a, InterfaceC3682f.a.f30266a);
        InterfaceC3694r.a aVar2 = InterfaceC3694r.a.f30290a;
        tVar.f4023c.b = InterfaceC3694r.b.a(aVar2, aVar2);
        J6.h hVar = J6.h.FAIL_ON_UNKNOWN_PROPERTIES;
        J6.f fVar = tVar.f4025g;
        fVar.getClass();
        int i10 = ~hVar.b;
        int i11 = fVar.f3948n;
        int i12 = i10 & i11;
        if (i12 != i11) {
            fVar = new J6.f(fVar, fVar.f4789a, i12);
        }
        tVar.f4025g = fVar;
        int i13 = J6.h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE.b;
        int i14 = fVar.f3948n;
        int i15 = i13 | i14;
        if (i15 != i14) {
            fVar = new J6.f(fVar, fVar.f4789a, i15);
        }
        tVar.f4025g = fVar;
        tVar.n(new T8.b());
        q qVarI = tVar.i(C2588a.class);
        InterfaceC3694r.a aVar3 = InterfaceC3694r.a.f30291c;
        qVarI.f4771a = InterfaceC3694r.b.a(aVar3, aVar3);
        InterfaceC3694r.b bVarA = InterfaceC3694r.b.a(aVar3, aVar3);
        tVar.i(List.class).f4771a = bVarA;
        tVar.i(Set.class).f4771a = bVarA;
        tVar.i(Map.class).f4771a = bVarA;
        return tVar;
    }

    public static String b() {
        UUID uuidRandomUUID = UUID.randomUUID();
        return Long.toHexString(uuidRandomUUID.getMostSignificantBits()) + Long.toHexString(uuidRandomUUID.getLeastSignificantBits());
    }

    public static <T> f<T> c(String str) throws C3749j {
        t tVar = f22223a;
        J6.l lVarL = tVar.l(str);
        g gVar = (g) tVar.q(lVarL.t("header"), g.class);
        Class<?> clsA = b.a(gVar.f22228a, gVar.b);
        Object objQ = clsA != null ? tVar.q(lVarL.t("payload"), clsA) : null;
        if (objQ == null) {
            return new f<>(gVar, lVarL.t("payload") == null ? tVar.k() : lVarL.t("payload"));
        }
        return new f<>(gVar, objQ);
    }

    public static String d(Object obj) throws C3749j {
        t tVar = f22223a;
        tVar.getClass();
        C3743d c3743d = tVar.f4022a;
        C6.i iVar = new C6.i(c3743d.c());
        try {
            AbstractC3745f abstractC3745fD = c3743d.d(iVar);
            tVar.d.p(abstractC3745fD);
            tVar.h(abstractC3745fD, obj);
            n nVar = iVar.f1689a;
            String strG = nVar.g();
            nVar.m();
            return strG;
        } catch (C3749j e) {
            throw e;
        } catch (IOException e2) {
            throw J6.k.g(e2);
        }
    }
}
