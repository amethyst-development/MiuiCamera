package i;

import h.C2661c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: i.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2739p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f22551a = new HashMap();

    static {
        k.e eVar = new k.e();
        eVar.e(512, true);
        f22551a.put("dc:contributor", eVar);
        f22551a.put("dc:language", eVar);
        f22551a.put("dc:publisher", eVar);
        f22551a.put("dc:relation", eVar);
        f22551a.put("dc:subject", eVar);
        f22551a.put("dc:type", eVar);
        k.e eVar2 = new k.e();
        eVar2.e(512, true);
        eVar2.e(1024, true);
        f22551a.put("dc:creator", eVar2);
        f22551a.put("dc:date", eVar2);
        k.e eVar3 = new k.e();
        eVar3.e(512, true);
        eVar3.e(1024, true);
        eVar3.e(2048, true);
        eVar3.e(4096, true);
        f22551a.put("dc:description", eVar3);
        f22551a.put("dc:rights", eVar3);
        f22551a.put("dc:title", eVar3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (r6 == (r3 != null ? r3.size() : 0)) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(C2737n c2737n, C2737n c2737n2, boolean z4) throws C2661c {
        if (!c2737n.b.equals(c2737n2.b) || c2737n.j() != c2737n2.j()) {
            throw new C2661c("Mismatch between alias and base nodes", 203);
        }
        if (!z4) {
            if (c2737n.f22543a.equals(c2737n2.f22543a) && c2737n.k().equals(c2737n2.k())) {
                ArrayList arrayList = c2737n.e;
                int size = arrayList != null ? arrayList.size() : 0;
                ArrayList arrayList2 = c2737n2.e;
            }
            throw new C2661c("Mismatch between alias and base nodes", 203);
        }
        Iterator itP = c2737n.p();
        Iterator itP2 = c2737n2.p();
        while (itP.hasNext() && itP2.hasNext()) {
            a((C2737n) itP.next(), (C2737n) itP2.next(), false);
        }
        Iterator itQ = c2737n.q();
        Iterator itQ2 = c2737n2.q();
        while (itQ.hasNext() && itQ2.hasNext()) {
            a((C2737n) itQ.next(), (C2737n) itQ2.next(), false);
        }
    }

    public static void b(C2737n c2737n) throws C2661c {
        if (c2737n.k().c(512)) {
            k.e eVarK = c2737n.k();
            eVarK.e(1024, true);
            eVarK.e(2048, true);
            eVarK.e(4096, true);
            Iterator itP = c2737n.p();
            while (itP.hasNext()) {
                C2737n c2737n2 = (C2737n) itP.next();
                if (!c2737n2.k().f()) {
                    if (!c2737n2.k().c(64)) {
                        String str = c2737n2.b;
                        if (str != null && str.length() != 0) {
                            c2737n2.c(new C2737n("xml:lang", "x-repair", null));
                        }
                    }
                }
                itP.remove();
            }
        }
    }

    public static void c(Iterator it, C2737n c2737n, C2737n c2737n2) throws C2661c {
        if (c2737n2.k().c(4096)) {
            if (c2737n.k().c(64)) {
                throw new C2661c("Alias to x-default already has a language qualifier", 203);
            }
            c2737n.c(new C2737n("xml:lang", "x-default", null));
        }
        it.remove();
        c2737n.f22543a = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        c2737n2.b(c2737n);
    }
}
