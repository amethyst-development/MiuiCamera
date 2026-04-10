package i;

import A.S;
import P9.B;
import h.C2661c;
import h.C2663e;
import j.C2782a;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import okhttp3.HttpUrl;
import org.apache.xmlbeans.impl.common.Sax2Dom;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashSet f22556g = new HashSet(Arrays.asList("xml:lang", "rdf:resource", "rdf:ID", "rdf:bagID", "rdf:nodeID"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2735l f22557a;
    public C2726c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OutputStreamWriter f22558c;
    public k.f d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22559f;

    public static boolean c(C2737n c2737n) {
        return (c2737n.o() || c2737n.k().c(2) || c2737n.k().f() || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(c2737n.f22543a)) ? false : true;
    }

    public final void a(int i10) throws IOException, C2661c {
        int i11;
        if (this.d.c(512)) {
            int i12 = (i10 * this.e) + this.b.b;
            int i13 = this.f22559f;
            if (i12 > i13) {
                throw new C2661c("Can't fit into specified packet size", 107);
            }
            this.f22559f = i13 - i12;
        }
        this.f22559f /= this.e;
        int length = this.d.f23123c.length();
        int i14 = this.f22559f;
        if (i14 < length) {
            while (i14 > 0) {
                this.f22558c.write(32);
                i14--;
            }
            return;
        }
        int i15 = i14 - length;
        while (true) {
            this.f22559f = i15;
            i11 = this.f22559f;
            int i16 = length + 100;
            if (i11 < i16) {
                break;
            }
            for (int i17 = 100; i17 > 0; i17--) {
                this.f22558c.write(32);
            }
            o();
            i15 = this.f22559f - i16;
        }
        while (i11 > 0) {
            this.f22558c.write(32);
            i11--;
        }
        o();
    }

    public final void b(String str, boolean z4) throws IOException {
        String str2;
        if (str == null) {
            str = "";
        }
        boolean[] zArr = C2731h.f22521a;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '<' || cCharAt == '>' || cCharAt == '&' || cCharAt == '\t' || cCharAt == '\n' || cCharAt == '\r' || (z4 && cCharAt == '\"')) {
                StringBuffer stringBuffer = new StringBuffer((str.length() * 4) / 3);
                for (int i11 = 0; i11 < str.length(); i11++) {
                    char cCharAt2 = str.charAt(i11);
                    if (cCharAt2 == '\t' || cCharAt2 == '\n' || cCharAt2 == '\r') {
                        stringBuffer.append("&#x");
                        stringBuffer.append(Integer.toHexString(cCharAt2).toUpperCase());
                        cCharAt2 = ';';
                    } else {
                        if (cCharAt2 == '\"') {
                            str2 = z4 ? "&quot;" : "\"";
                        } else if (cCharAt2 == '&') {
                            str2 = "&amp;";
                        } else if (cCharAt2 == '<') {
                            str2 = "&lt;";
                        } else if (cCharAt2 == '>') {
                            str2 = "&gt;";
                        }
                        stringBuffer.append(str2);
                    }
                    stringBuffer.append(cCharAt2);
                }
                str = stringBuffer.toString();
                m(str);
            }
        }
        m(str);
    }

    public final void d() throws C2661c {
        k.f fVar = this.d;
        int i10 = fVar.f23122a;
        if (((i10 & 3) == 3) | ((i10 & 3) == 2)) {
            this.e = 2;
        }
        if (fVar.c(512)) {
            if (this.d.c(16) || this.d.c(256)) {
                throw new C2661c("Inconsistent options for exact size serialize", 103);
            }
            if (((this.e - 1) & this.d.b) != 0) {
                throw new C2661c("Exact size must be a multiple of the Unicode element", 103);
            }
            return;
        }
        if (this.d.c(32)) {
            if (this.d.c(16) | this.d.c(256)) {
                throw new C2661c("Inconsistent options for read-only packet", 103);
            }
        } else {
            if (!this.d.c(16)) {
                if (this.f22559f == 0) {
                    this.f22559f = this.e * 2048;
                }
                if (this.d.c(256)) {
                    C2735l c2735l = this.f22557a;
                    c2735l.getClass();
                    try {
                        C2728e.c("http://ns.adobe.com/xap/1.0/");
                        C2728e.b("Thumbnails");
                        if (C2738o.d(c2735l.f22541a, C2782a.a("http://ns.adobe.com/xap/1.0/", "Thumbnails"), false, null) != null) {
                            return;
                        }
                    } catch (C2661c unused) {
                    }
                    this.f22559f = (this.e * 10000) + this.f22559f;
                    return;
                }
                return;
            }
            if (this.d.c(256)) {
                throw new C2661c("Inconsistent options for non-packet serialize", 103);
            }
        }
        this.f22559f = 0;
    }

    public final void e(String str, String str2, HashSet hashSet, int i10) throws IOException {
        if (str2 == null) {
            int iIndexOf = str.indexOf(58);
            if (iIndexOf >= 0) {
                String strSubstring = str.substring(0, iIndexOf);
                str.substring(iIndexOf + 1);
                str = strSubstring;
            } else {
                str = "";
            }
            if (str == null || str.length() <= 0) {
                return;
            }
            str2 = C2663e.f22296a.c(str.concat(":"));
            e(str, str2, hashSet, i10);
        }
        if (hashSet.contains(str)) {
            return;
        }
        o();
        n(i10);
        m(Sax2Dom.XMLNS_STRING);
        m(str);
        m("=\"");
        m(str2);
        l(34);
        hashSet.add(str);
    }

    public final void f(C2737n c2737n, HashSet hashSet, int i10) throws IOException {
        if (c2737n.k().c(Integer.MIN_VALUE)) {
            e(S.i(c2737n.b, 1, 0), c2737n.f22543a, hashSet, i10);
        } else if (c2737n.k().c(256)) {
            Iterator itP = c2737n.p();
            while (itP.hasNext()) {
                e(((C2737n) itP.next()).f22543a, null, hashSet, i10);
            }
        }
        Iterator itP2 = c2737n.p();
        while (itP2.hasNext()) {
            f((C2737n) itP2.next(), hashSet, i10);
        }
        Iterator itQ = c2737n.q();
        while (itQ.hasNext()) {
            C2737n c2737n2 = (C2737n) itQ.next();
            e(c2737n2.f22543a, null, hashSet, i10);
            f(c2737n2, hashSet, i10);
        }
    }

    public final void g(C2737n c2737n, boolean z4, int i10) throws IOException {
        if (z4 || c2737n.n()) {
            n(i10);
            m(z4 ? "<rdf:" : "</rdf:");
            m(c2737n.k().c(2048) ? "Alt" : c2737n.k().c(1024) ? "Seq" : "Bag");
            m((!z4 || c2737n.n()) ? ">" : "/>");
            o();
        }
    }

    public final String h() throws IOException, C2661c {
        int i10;
        String str;
        B b;
        boolean zJ = true;
        if (!this.d.c(16)) {
            n(0);
            m("<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>");
            o();
        }
        if (this.d.c(4096)) {
            i10 = 0;
        } else {
            n(0);
            m("<x:xmpmeta xmlns:x=\"adobe:ns:meta/\" x:xmptk=\"");
            this.d.getClass();
            C2740q c2740q = C2663e.f22296a;
            synchronized (C2663e.class) {
                try {
                    if (C2663e.b == null) {
                        try {
                            C2663e.b = new B(7);
                        } catch (Throwable th2) {
                            System.out.println(th2);
                        }
                    }
                    b = C2663e.b;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            b.getClass();
            m("Adobe XMP Core 5.1.0-jc003");
            m("\">");
            o();
            i10 = 1;
        }
        n(i10);
        m("<rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">");
        o();
        if (!this.d.c(128)) {
            int i11 = i10 + 1;
            n(i11);
            m("<rdf:Description rdf:about=");
            p();
            HashSet hashSet = new HashSet();
            hashSet.add("xml");
            hashSet.add("rdf");
            Iterator itP = this.f22557a.f22541a.p();
            while (itP.hasNext()) {
                f((C2737n) itP.next(), hashSet, i10 + 3);
            }
            Iterator itP2 = this.f22557a.f22541a.p();
            while (itP2.hasNext()) {
                zJ &= j(i10 + 2, (C2737n) itP2.next());
            }
            if (zJ) {
                str = "/>";
            } else {
                l(62);
                o();
                Iterator itP3 = this.f22557a.f22541a.p();
                while (itP3.hasNext()) {
                    k(i10 + 2, (C2737n) itP3.next());
                }
                n(i11);
                str = "</rdf:Description>";
            }
            m(str);
            o();
        } else if (this.f22557a.f22541a.j() > 0) {
            C2737n c2737n = this.f22557a.f22541a;
            int i12 = 1 + i10;
            n(i12);
            m("<rdf:Description rdf:about=");
            p();
            HashSet hashSet2 = new HashSet();
            hashSet2.add("xml");
            hashSet2.add("rdf");
            f(c2737n, hashSet2, i10 + 3);
            l(62);
            o();
            Iterator itP4 = this.f22557a.f22541a.p();
            while (itP4.hasNext()) {
                Iterator itP5 = ((C2737n) itP4.next()).p();
                while (itP5.hasNext()) {
                    i((C2737n) itP5.next(), this.d.c(128), false, i10 + 2);
                }
            }
            n(i12);
            m("</rdf:Description>");
            o();
        } else {
            n(1 + i10);
            m("<rdf:Description rdf:about=");
            p();
            m("/>");
            o();
        }
        n(i10);
        m("</rdf:RDF>");
        o();
        if (!this.d.c(4096)) {
            n(i10 - 1);
            m("</x:xmpmeta>");
            o();
        }
        if (this.d.c(16)) {
            return "";
        }
        this.d.getClass();
        StringBuilder sbG = androidx.constraintlayout.core.a.g("<?xpacket end=\"");
        sbG.append(this.d.c(32) ? 'r' : 'w');
        return androidx.concurrent.futures.a.g(sbG.toString(), "\"?>");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b5 A[PHI: r3
      0x00b5: PHI (r3v5 int) = (r3v1 int), (r3v7 int) binds: [B:72:0x01ad, B:30:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(C2737n c2737n, boolean z4, boolean z7, int i10) throws IOException, C2661c {
        HashSet hashSet;
        boolean z10;
        String str;
        int i11 = i10;
        String str2 = c2737n.f22543a;
        if (z7) {
            str2 = "rdf:value";
        } else if (HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str2)) {
            str2 = "rdf:li";
        }
        n(i11);
        l(60);
        m(str2);
        Iterator itQ = c2737n.q();
        boolean z11 = false;
        boolean z12 = false;
        boolean zEquals = false;
        while (true) {
            boolean zHasNext = itQ.hasNext();
            hashSet = f22556g;
            z10 = true;
            if (!zHasNext) {
                break;
            }
            C2737n c2737n2 = (C2737n) itQ.next();
            if (hashSet.contains(c2737n2.f22543a)) {
                zEquals = "rdf:resource".equals(c2737n2.f22543a);
                if (!z7) {
                    l(32);
                    m(c2737n2.f22543a);
                    m("=\"");
                    b(c2737n2.b, true);
                    l(34);
                }
            } else {
                z12 = true;
            }
        }
        if (!z12 || z7) {
            if (c2737n.k().f()) {
                if (c2737n.k().c(512)) {
                    l(62);
                    o();
                    int i12 = i11 + 1;
                    g(c2737n, true, i12);
                    if (c2737n.k().c(4096)) {
                        C2738o.h(c2737n);
                    }
                    Iterator itP = c2737n.p();
                    while (itP.hasNext()) {
                        i((C2737n) itP.next(), z4, false, i11 + 2);
                    }
                    g(c2737n, false, i12);
                } else if (zEquals) {
                    Iterator itP2 = c2737n.p();
                    while (itP2.hasNext()) {
                        C2737n c2737n3 = (C2737n) itP2.next();
                        if (!c(c2737n3)) {
                            throw new C2661c("Can't mix rdf:resource and complex fields", 202);
                        }
                        o();
                        n(i11 + 1);
                        l(32);
                        m(c2737n3.f22543a);
                        m("=\"");
                        b(c2737n3.b, true);
                        l(34);
                    }
                    m("/>");
                } else if (c2737n.n()) {
                    if (z4) {
                        m(">");
                        o();
                        i11++;
                        n(i11);
                        m("<rdf:Description");
                        m(">");
                    } else {
                        m(" rdf:parseType=\"Resource\">");
                    }
                    o();
                    Iterator itP3 = c2737n.p();
                    while (itP3.hasNext()) {
                        i((C2737n) itP3.next(), z4, false, i11 + 1);
                    }
                    if (z4) {
                        n(i11);
                        m("</rdf:Description>");
                        o();
                        i11--;
                    }
                } else if (z4) {
                    m(">");
                    o();
                    n(i11 + 1);
                    m("<rdf:Description/>");
                    z11 = true;
                } else {
                    str = " rdf:parseType=\"Resource\"/>";
                    m(str);
                }
                z11 = true;
            } else if (c2737n.k().c(2)) {
                m(" rdf:resource=\"");
                b(c2737n.b, true);
                str = "\"/>";
                m(str);
            } else {
                String str3 = c2737n.b;
                if (str3 != null && !"".equals(str3)) {
                    l(62);
                    b(c2737n.b, false);
                    z10 = false;
                    z11 = true;
                }
                m("/>");
            }
            o();
        } else {
            if (zEquals) {
                throw new C2661c("Can't mix rdf:resource and general qualifiers", 202);
            }
            if (z4) {
                m(">");
                o();
                i11++;
                n(i11);
                m("<rdf:Description");
                m(">");
            } else {
                m(" rdf:parseType=\"Resource\">");
            }
            o();
            int i13 = i11 + 1;
            i(c2737n, z4, true, i13);
            Iterator itQ2 = c2737n.q();
            while (itQ2.hasNext()) {
                C2737n c2737n4 = (C2737n) itQ2.next();
                if (!hashSet.contains(c2737n4.f22543a)) {
                    i(c2737n4, z4, false, i13);
                }
            }
            if (z4) {
            }
            z11 = true;
        }
        if (z11) {
            if (z10) {
                n(i11);
            }
            m("</");
            m(str2);
            l(62);
            o();
        }
    }

    public final boolean j(int i10, C2737n c2737n) throws IOException {
        Iterator itP = c2737n.p();
        boolean z4 = true;
        while (itP.hasNext()) {
            C2737n c2737n2 = (C2737n) itP.next();
            if (c(c2737n2)) {
                o();
                n(i10);
                m(c2737n2.f22543a);
                m("=\"");
                b(c2737n2.b, true);
                l(34);
            } else {
                z4 = false;
            }
        }
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0004 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(int i10, C2737n c2737n) throws IOException, C2661c {
        boolean z4;
        boolean zBooleanValue;
        Boolean bool;
        Iterator itP = c2737n.p();
        while (itP.hasNext()) {
            C2737n c2737n2 = (C2737n) itP.next();
            if (!c(c2737n2)) {
                String str = c2737n2.f22543a;
                if (HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str)) {
                    str = "rdf:li";
                }
                n(i10);
                l(60);
                m(str);
                Iterator itQ = c2737n2.q();
                boolean z7 = false;
                boolean z10 = false;
                boolean zEquals = false;
                while (true) {
                    z4 = true;
                    if (!itQ.hasNext()) {
                        break;
                    }
                    C2737n c2737n3 = (C2737n) itQ.next();
                    if (f22556g.contains(c2737n3.f22543a)) {
                        zEquals = "rdf:resource".equals(c2737n3.f22543a);
                        l(32);
                        m(c2737n3.f22543a);
                        m("=\"");
                        b(c2737n3.b, true);
                        l(34);
                    } else {
                        z10 = true;
                    }
                }
                if (z10) {
                    m(" rdf:parseType=\"Resource\">");
                    o();
                    int i11 = i10 + 1;
                    i(c2737n2, false, true, i11);
                    Iterator itQ2 = c2737n2.q();
                    while (itQ2.hasNext()) {
                        i((C2737n) itQ2.next(), false, false, i11);
                    }
                } else {
                    if (!c2737n2.k().f()) {
                        Boolean bool2 = Boolean.TRUE;
                        if (c2737n2.k().c(2)) {
                            m(" rdf:resource=\"");
                            b(c2737n2.b, true);
                            m("\"/>");
                        } else {
                            String str2 = c2737n2.b;
                            if (str2 == null || str2.length() == 0) {
                                m("/>");
                            } else {
                                l(62);
                                b(c2737n2.b, false);
                                bool = Boolean.FALSE;
                                Object[] objArr = {bool2, bool};
                                boolean zBooleanValue2 = ((Boolean) objArr[0]).booleanValue();
                                zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                                z4 = zBooleanValue2;
                            }
                        }
                        o();
                        bool2 = Boolean.FALSE;
                        bool = bool2;
                        Object[] objArr2 = {bool2, bool};
                        boolean zBooleanValue22 = ((Boolean) objArr2[0]).booleanValue();
                        zBooleanValue = ((Boolean) objArr2[1]).booleanValue();
                        z4 = zBooleanValue22;
                    } else if (c2737n2.k().c(512)) {
                        l(62);
                        o();
                        int i12 = i10 + 1;
                        g(c2737n2, true, i12);
                        if (c2737n2.k().c(4096)) {
                            C2738o.h(c2737n2);
                        }
                        k(i10 + 2, c2737n2);
                        g(c2737n2, false, i12);
                    } else {
                        Iterator itP2 = c2737n2.p();
                        boolean z11 = false;
                        boolean z12 = false;
                        while (itP2.hasNext()) {
                            if (c((C2737n) itP2.next())) {
                                z11 = true;
                            } else {
                                z12 = true;
                            }
                            if (z11 && z12) {
                                break;
                            }
                        }
                        if (zEquals && z12) {
                            throw new C2661c("Can't mix rdf:resource qualifier and element fields", 202);
                        }
                        if (!c2737n2.n()) {
                            m(" rdf:parseType=\"Resource\"/>");
                        } else if (z12) {
                            if (z11) {
                                l(62);
                                o();
                                int i13 = i10 + 1;
                                n(i13);
                                m("<rdf:Description");
                                j(i10 + 2, c2737n2);
                                m(">");
                                o();
                                k(i13, c2737n2);
                                n(i13);
                                m("</rdf:Description>");
                                o();
                            } else {
                                m(" rdf:parseType=\"Resource\">");
                                o();
                                k(i10 + 1, c2737n2);
                            }
                            z7 = true;
                            zBooleanValue = true;
                            z4 = z7;
                        } else {
                            j(i10 + 1, c2737n2);
                            m("/>");
                        }
                        o();
                        zBooleanValue = true;
                        z4 = z7;
                    }
                    if (z4) {
                        if (zBooleanValue) {
                            n(i10);
                        }
                        m("</");
                        m(str);
                        l(62);
                        o();
                    }
                }
                zBooleanValue = true;
                if (z4) {
                }
            }
        }
    }

    public final void l(int i10) throws IOException {
        this.f22558c.write(i10);
    }

    public final void m(String str) throws IOException {
        this.f22558c.write(str);
    }

    public final void n(int i10) throws IOException {
        this.d.getClass();
        while (i10 > 0) {
            this.f22558c.write(this.d.d);
            i10--;
        }
    }

    public final void o() throws IOException {
        this.f22558c.write(this.d.f23123c);
    }

    public final void p() throws IOException {
        l(34);
        String str = this.f22557a.f22541a.f22543a;
        if (str != null) {
            b(str, true);
        }
        l(34);
    }
}
