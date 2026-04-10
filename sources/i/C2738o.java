package i;

import h.C2661c;
import h.C2663e;
import j.C2783b;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: i.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2738o {
    public static void a(C2737n c2737n, String str, String str2) throws C2661c {
        C2737n c2737n2 = new C2737n(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, str2, null);
        C2737n c2737n3 = new C2737n("xml:lang", str, null);
        c2737n2.c(c2737n3);
        if ("x-default".equals(c2737n3.b)) {
            c2737n.a(1, c2737n2);
        } else {
            c2737n.b(c2737n2);
        }
    }

    public static void b(C2737n c2737n) {
        C2737n c2737n2 = c2737n.f22544c;
        if (c2737n.k().c(32)) {
            c2737n2.r(c2737n);
        } else {
            ((ArrayList) c2737n2.i()).remove(c2737n);
            if (c2737n2.d.isEmpty()) {
                c2737n2.d = null;
            }
        }
        if (c2737n2.n() || !c2737n2.k().c(Integer.MIN_VALUE)) {
            return;
        }
        C2737n c2737n3 = c2737n2.f22544c;
        ((ArrayList) c2737n3.i()).remove(c2737n2);
        if (c2737n3.d.isEmpty()) {
            c2737n3.d = null;
        }
    }

    public static C2737n c(C2737n c2737n, String str, boolean z4) throws C2661c {
        if (!c2737n.k().c(Integer.MIN_VALUE) && !c2737n.k().c(256)) {
            if (!c2737n.f22546g) {
                throw new C2661c("Named children only allowed for schemas and structs", 102);
            }
            if (c2737n.k().c(512)) {
                throw new C2661c("Named children not allowed for arrays", 102);
            }
            if (z4) {
                c2737n.k().g(true);
            }
        }
        C2737n c2737nF = C2737n.f(str, c2737n.i());
        if (c2737nF != null || !z4) {
            return c2737nF;
        }
        C2737n c2737n2 = new C2737n(str, null, new k.e());
        c2737n2.f22546g = true;
        c2737n.b(c2737n2);
        return c2737n2;
    }

    public static C2737n d(C2737n c2737n, Af.m mVar, boolean z4, k.e eVar) throws C2661c {
        C2737n c2737n2;
        if (((ArrayList) mVar.b).size() == 0) {
            throw new C2661c("Empty XMPPath", 102);
        }
        C2737n c2737nE = e(c2737n, mVar.p(0).f22910a, null, z4);
        if (c2737nE == null) {
            return null;
        }
        if (c2737nE.f22546g) {
            c2737nE.f22546g = false;
            c2737n2 = c2737nE;
        } else {
            c2737n2 = null;
        }
        for (int i10 = 1; i10 < ((ArrayList) mVar.b).size(); i10++) {
            try {
                c2737nE = f(c2737nE, mVar.p(i10), z4);
                if (c2737nE == null) {
                    if (z4) {
                        b(c2737n2);
                    }
                    return null;
                }
                if (c2737nE.f22546g) {
                    c2737nE.f22546g = false;
                    if (i10 == 1 && mVar.p(i10).f22911c && mVar.p(i10).d != 0) {
                        c2737nE.k().e(mVar.p(i10).d, true);
                    } else if (i10 < ((ArrayList) mVar.b).size() - 1 && mVar.p(i10).b == 1 && !c2737nE.k().f()) {
                        c2737nE.k().g(true);
                    }
                    if (c2737n2 == null) {
                        c2737n2 = c2737nE;
                    }
                }
            } catch (C2661c e) {
                if (c2737n2 != null) {
                    b(c2737n2);
                }
                throw e;
            }
        }
        if (c2737n2 != null) {
            k.e eVarK = c2737nE.k();
            if (eVar != null) {
                int i11 = eVarK.f23122a | eVar.f23122a;
                eVarK.b(i11);
                eVarK.f23122a = i11;
            } else {
                eVarK.getClass();
            }
            c2737nE.f22545f = c2737nE.k();
        }
        return c2737nE;
    }

    public static C2737n e(C2737n c2737n, String str, String str2, boolean z4) throws C2661c {
        C2737n c2737nF = C2737n.f(str, c2737n.i());
        if (c2737nF == null && z4) {
            k.e eVar = new k.e();
            eVar.e(Integer.MIN_VALUE, true);
            c2737nF = new C2737n(str, null, eVar);
            c2737nF.f22546g = true;
            C2740q c2740q = C2663e.f22296a;
            String strB = c2740q.b(str);
            if (strB == null) {
                if (str2 == null || str2.length() == 0) {
                    throw new C2661c("Unregistered schema namespace URI", 101);
                }
                strB = c2740q.e(str, str2);
            }
            c2737nF.b = strB;
            c2737n.b(c2737nF);
        }
        return c2737nF;
    }

    public static C2737n f(C2737n c2737n, C2783b c2783b, boolean z4) throws C2661c {
        int iJ;
        int i10 = c2783b.b;
        if (i10 == 1) {
            return c(c2737n, c2783b.f22910a, z4);
        }
        if (i10 == 2) {
            String strSubstring = c2783b.f22910a.substring(1);
            C2737n c2737nF = C2737n.f(strSubstring, c2737n.e);
            if (c2737nF != null || !z4) {
                return c2737nF;
            }
            C2737n c2737n2 = new C2737n(strSubstring, null, null);
            c2737n2.f22546g = true;
            c2737n.c(c2737n2);
            return c2737n2;
        }
        if (!c2737n.k().c(512)) {
            throw new C2661c("Indexing applied to non-array", 102);
        }
        if (i10 == 3) {
            String str = c2783b.f22910a;
            try {
                iJ = Integer.parseInt(str.substring(1, str.length() - 1));
                if (iJ < 1) {
                    throw new C2661c("Array index must be larger than zero", 102);
                }
                if (z4 && iJ == c2737n.j() + 1) {
                    C2737n c2737n3 = new C2737n(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, null, null);
                    c2737n3.f22546g = true;
                    c2737n.b(c2737n3);
                }
            } catch (NumberFormatException unused) {
                throw new C2661c("Array index not digits.", 102);
            }
        } else if (i10 == 4) {
            iJ = c2737n.j();
        } else {
            int i11 = -1;
            if (i10 == 6) {
                String[] strArrF = C2731h.f(c2783b.f22910a);
                String str2 = strArrF[0];
                String str3 = strArrF[1];
                for (int i12 = 1; i12 <= c2737n.j() && i11 < 0; i12++) {
                    C2737n c2737nH = c2737n.h(i12);
                    if (!c2737nH.k().c(256)) {
                        throw new C2661c("Field selector must be used on array of struct", 102);
                    }
                    int i13 = 1;
                    while (true) {
                        if (i13 <= c2737nH.j()) {
                            C2737n c2737nH2 = c2737nH.h(i13);
                            if (str2.equals(c2737nH2.f22543a) && str3.equals(c2737nH2.b)) {
                                i11 = i12;
                                break;
                            }
                            i13++;
                        }
                    }
                }
            } else {
                if (i10 != 5) {
                    throw new C2661c("Unknown array indexing step in FollowXPathStep", 9);
                }
                String[] strArrF2 = C2731h.f(c2783b.f22910a);
                String str4 = strArrF2[0];
                String str5 = strArrF2[1];
                int i14 = c2783b.d;
                if ("xml:lang".equals(str4)) {
                    int iG = g(c2737n, C2731h.e(str5));
                    if (iG >= 0 || (i14 & 4096) <= 0) {
                        iJ = iG;
                    } else {
                        C2737n c2737n4 = new C2737n(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, null, null);
                        c2737n4.c(new C2737n("xml:lang", "x-default", null));
                        c2737n.a(1, c2737n4);
                        iJ = 1;
                    }
                } else {
                    iJ = 1;
                    loop2: while (iJ < c2737n.j()) {
                        Iterator itQ = c2737n.h(iJ).q();
                        while (itQ.hasNext()) {
                            C2737n c2737n5 = (C2737n) itQ.next();
                            if (str4.equals(c2737n5.f22543a) && str5.equals(c2737n5.b)) {
                                break loop2;
                            }
                        }
                        iJ++;
                    }
                }
            }
            iJ = i11;
        }
        if (1 > iJ || iJ > c2737n.j()) {
            return null;
        }
        return c2737n.h(iJ);
    }

    public static int g(C2737n c2737n, String str) throws C2661c {
        if (!c2737n.k().c(512)) {
            throw new C2661c("Language item must be used on array", 102);
        }
        for (int i10 = 1; i10 <= c2737n.j(); i10++) {
            C2737n c2737nH = c2737n.h(i10);
            if (c2737nH.o() && "xml:lang".equals(c2737nH.l(1).f22543a) && str.equals(c2737nH.l(1).b)) {
                return i10;
            }
        }
        return -1;
    }

    public static void h(C2737n c2737n) {
        if (c2737n.k().c(4096)) {
            for (int i10 = 2; i10 <= c2737n.j(); i10++) {
                C2737n c2737nH = c2737n.h(i10);
                if (c2737nH.o() && "x-default".equals(c2737nH.l(1).b)) {
                    try {
                        ((ArrayList) c2737n.i()).remove(i10 - 1);
                        if (c2737n.d.isEmpty()) {
                            c2737n.d = null;
                        }
                        c2737n.a(1, c2737nH);
                    } catch (C2661c unused) {
                    }
                    if (i10 == 2) {
                        c2737n.h(2).b = c2737nH.b;
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static k.e i(k.e eVar, Object obj) throws C2661c {
        if (eVar == null) {
            eVar = new k.e();
        }
        if (eVar.c(4096)) {
            eVar.e(2048, true);
        }
        if (eVar.c(2048)) {
            eVar.e(1024, true);
        }
        if (eVar.c(1024)) {
            eVar.e(512, true);
        }
        if (eVar.f() && obj != null && obj.toString().length() > 0) {
            throw new C2661c("Structs and arrays can't have values", 103);
        }
        eVar.a(eVar.f23122a);
        return eVar;
    }
}
