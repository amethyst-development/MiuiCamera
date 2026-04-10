package h;

import Eg.E0;
import P9.B;
import com.google.android.material.internal.ViewUtils;
import i.C2725b;
import i.C2729f;
import i.C2731h;
import i.C2732i;
import i.C2735l;
import i.C2736m;
import i.C2737n;
import i.C2738o;
import i.C2739p;
import i.C2740q;
import i.r;
import j.C2782a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;
import k.C2824a;
import okhttp3.HttpUrl;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

/* JADX INFO: renamed from: h.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2663e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2740q f22296a;
    public static B b;

    static {
        C2740q c2740q = new C2740q();
        c2740q.f22552a = new HashMap();
        c2740q.b = new HashMap();
        c2740q.f22553c = new HashMap();
        c2740q.d = Pattern.compile("[/*?\\[\\]]");
        try {
            c2740q.g();
            c2740q.f();
            f22296a = c2740q;
            b = null;
        } catch (C2661c unused) {
            throw new RuntimeException("The XMPSchemaRegistry cannot be initialized!");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r16v0, resolved type: byte[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03d3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2735l a(byte[] bArr) throws C2661c {
        Document documentD;
        C2737n c2737nH;
        char c6;
        boolean z4;
        char c10 = 2;
        Object obj = C2736m.f22542a;
        if (bArr == 0) {
            throw new C2661c("Parameter must not be null", 4);
        }
        if ((bArr instanceof String) && ((String) bArr).length() == 0) {
            throw new C2661c("Parameter must not be null or empty", 4);
        }
        k.d dVar = new k.d();
        dVar.e(88, true);
        String str = null;
        boolean z7 = false;
        if (bArr instanceof InputStream) {
            InputStream inputStream = (InputStream) bArr;
            if (dVar.c(16) || dVar.c(8)) {
                try {
                    C2725b c2725b = new C2725b();
                    c2725b.f22516c = null;
                    c2725b.b = 0;
                    c2725b.f22515a = new byte[16384];
                    while (true) {
                        int i10 = inputStream.read(c2725b.f22515a, c2725b.b, 16384);
                        if (i10 <= 0) {
                            break;
                        }
                        int i11 = c2725b.b + i10;
                        c2725b.b = i11;
                        if (i10 != 16384) {
                            break;
                        }
                        c2725b.a(i11 + 16384);
                    }
                    documentD = C2736m.d(c2725b, dVar);
                } catch (IOException e) {
                    throw new C2661c("Error reading the XML-file", 204, e);
                }
            } else {
                documentD = C2736m.c(new InputSource(inputStream));
            }
        } else {
            C2725b c2725b2 = new C2725b();
            c2725b2.f22516c = null;
            c2725b2.f22515a = bArr;
            c2725b2.b = bArr.length;
            documentD = C2736m.d(c2725b2, dVar);
        }
        Object[] objArrB = C2736m.b(documentD, dVar.c(1), new Object[3]);
        if (objArrB == null || objArrB[1] != C2736m.f22542a) {
            return new C2735l();
        }
        Node node = (Node) objArrB[0];
        C2735l c2735l = new C2735l();
        if (!node.hasAttributes()) {
            throw new C2661c("Invalid attributes of rdf:RDF element", 202);
        }
        C2737n c2737n = c2735l.f22541a;
        for (int i12 = 0; i12 < node.getChildNodes().getLength(); i12++) {
            Node nodeItem = node.getChildNodes().item(i12);
            if (!C2729f.e(nodeItem)) {
                C2729f.h(c2735l, c2737n, nodeItem, true);
            }
        }
        if (dVar.c(32)) {
            return c2735l;
        }
        HashMap map = C2739p.f22551a;
        C2737n c2737n2 = c2735l.f22541a;
        C2738o.e(c2737n2, "http://purl.org/dc/elements/1.1/", null, true);
        C2737n c2737n3 = c2735l.f22541a;
        Iterator itP = c2737n3.p();
        while (itP.hasNext()) {
            C2737n c2737n4 = (C2737n) itP.next();
            if ("http://purl.org/dc/elements/1.1/".equals(c2737n4.f22543a)) {
                int i13 = 1;
                while (i13 <= c2737n4.j()) {
                    C2737n c2737nH2 = c2737n4.h(i13);
                    k.e eVar = (k.e) C2739p.f22551a.get(c2737nH2.f22543a);
                    if (eVar != null) {
                        if ((c2737nH2.k().f23122a & ViewUtils.EDGE_TO_EDGE_FLAGS) == 0) {
                            C2737n c2737n5 = new C2737n(c2737nH2.f22543a, str, eVar);
                            c2737nH2.f22543a = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
                            c2737n5.b(c2737nH2);
                            c2737n5.f22544c = c2737n4;
                            ((ArrayList) c2737n4.i()).set(i13 - 1, c2737n5);
                            if (eVar.c(4096) && !c2737nH2.k().c(64)) {
                                c2737nH2.c(new C2737n("xml:lang", "x-default", null));
                            }
                        } else {
                            c2737nH2.k().e(7680, false);
                            k.e eVarK = c2737nH2.k();
                            int i14 = eVarK.f23122a | eVar.f23122a;
                            eVarK.b(i14);
                            eVarK.f23122a = i14;
                            if (eVar.c(4096)) {
                                C2739p.b(c2737nH2);
                            }
                        }
                    }
                    i13++;
                    c10 = 2;
                    str = null;
                    z7 = false;
                }
                c6 = c10;
                z4 = z7;
            } else if ("http://ns.adobe.com/exif/1.0/".equals(c2737n4.f22543a)) {
                C2737n c2737nC = C2738o.c(c2737n4, "exif:GPSTimeStamp", false);
                if (c2737nC != null) {
                    try {
                        C2732i c2732iA = C2665g.a(c2737nC.b);
                        if (c2732iA.f22522a == 0 && c2732iA.b == 0 && c2732iA.f22523c == 0) {
                            C2737n c2737nC2 = C2738o.c(c2737n4, "exif:DateTimeOriginal", false);
                            if (c2737nC2 == null) {
                                c2737nC2 = C2738o.c(c2737n4, "exif:DateTimeDigitized", false);
                            }
                            C2732i c2732iA2 = C2665g.a(c2737nC2.b);
                            GregorianCalendar calendar = c2732iA.getCalendar();
                            calendar.set(1, c2732iA2.f22522a);
                            calendar.set(2, c2732iA2.b);
                            calendar.set(5, c2732iA2.f22523c);
                            c2737nC.b = E0.o(new C2732i(calendar));
                        }
                    } catch (C2661c unused) {
                    }
                }
                C2737n c2737nC3 = C2738o.c(c2737n4, "exif:UserComment", false);
                if (c2737nC3 != null) {
                    C2739p.b(c2737nC3);
                }
                z4 = false;
                c6 = 2;
            } else {
                if ("http://ns.adobe.com/xmp/1.0/DynamicMedia/".equals(c2737n4.f22543a)) {
                    C2737n c2737nC4 = C2738o.c(c2737n4, "xmpDM:copyright", false);
                    if (c2737nC4 != null) {
                        try {
                            C2737n c2737nE = C2738o.e(c2737n3, "http://purl.org/dc/elements/1.1/", null, true);
                            String str2 = c2737nC4.b;
                            C2737n c2737nC5 = C2738o.c(c2737nE, "dc:rights", false);
                            if (c2737nC5 == null || !c2737nC5.n()) {
                                c6 = 2;
                                c2735l.m("\n\n" + str2);
                            } else {
                                int iG = C2738o.g(c2737nC5, "x-default");
                                if (iG < 0) {
                                    c2735l.m(c2737nC5.h(1).b);
                                    iG = C2738o.g(c2737nC5, "x-default");
                                }
                                C2737n c2737nH3 = c2737nC5.h(iG);
                                String str3 = c2737nH3.b;
                                int iIndexOf = str3.indexOf("\n\n");
                                if (iIndexOf < 0) {
                                    if (!str2.equals(str3)) {
                                        c2737nH3.b = str3 + "\n\n" + str2;
                                    }
                                    c6 = 2;
                                } else {
                                    c6 = 2;
                                    int i15 = iIndexOf + 2;
                                    if (!str3.substring(i15).equals(str2)) {
                                        c2737nH3.b = str3.substring(0, i15) + str2;
                                    }
                                }
                            }
                            C2737n c2737n6 = c2737nC4.f22544c;
                            ((ArrayList) c2737n6.i()).remove(c2737nC4);
                            if (c2737n6.d.isEmpty()) {
                                try {
                                    c2737n6.d = null;
                                } catch (C2661c unused2) {
                                }
                            }
                        } catch (C2661c unused3) {
                            c6 = 2;
                        }
                    } else {
                        c6 = 2;
                    }
                } else {
                    c6 = 2;
                    if ("http://ns.adobe.com/xap/1.0/rights/".equals(c2737n4.f22543a)) {
                        z4 = false;
                        C2737n c2737nC6 = C2738o.c(c2737n4, "xmpRights:UsageTerms", false);
                        if (c2737nC6 != null) {
                            C2739p.b(c2737nC6);
                        }
                    }
                }
                z4 = false;
            }
            z7 = z4;
            c10 = c6;
            str = null;
        }
        boolean z10 = z7;
        if (c2737n2.f22547h) {
            c2737n2.f22547h = z10;
            boolean zC = dVar.c(4);
            for (C2737n c2737n7 : Collections.unmodifiableList(new ArrayList(c2737n2.i()))) {
                if (c2737n7.f22547h) {
                    Iterator itP2 = c2737n7.p();
                    while (itP2.hasNext()) {
                        C2737n c2737n8 = (C2737n) itP2.next();
                        if (c2737n8.f22548i) {
                            c2737n8.f22548i = false;
                            l.a aVarA = f22296a.a(c2737n8.f22543a);
                            if (aVarA != null) {
                                C2737n c2737nE2 = C2738o.e(c2737n2, aVarA.getNamespace(), null, true);
                                c2737nE2.f22546g = false;
                                C2737n c2737nC7 = C2738o.c(c2737nE2, aVarA.getPrefix() + aVarA.a(), false);
                                C2824a c2824aB = aVarA.b();
                                if (c2737nC7 != null) {
                                    if (c2824aB.f23122a == 0) {
                                        if (zC) {
                                            C2739p.a(c2737n8, c2737nC7, true);
                                        }
                                    } else if (aVarA.b().c(4096)) {
                                        int iG2 = C2738o.g(c2737nC7, "x-default");
                                        c2737nH = iG2 != -1 ? c2737nC7.h(iG2) : null;
                                        if (c2737nH != null) {
                                            C2739p.c(itP2, c2737n8, c2737nC7);
                                        } else if (zC) {
                                            C2739p.a(c2737n8, c2737nH, true);
                                        }
                                    } else {
                                        if (c2737nC7.n()) {
                                            c2737nH = c2737nC7.h(1);
                                        }
                                        if (c2737nH != null) {
                                        }
                                    }
                                    itP2.remove();
                                } else if (c2824aB.f23122a == 0) {
                                    c2737n8.f22543a = aVarA.getPrefix() + aVarA.a();
                                    c2737nE2.b(c2737n8);
                                    itP2.remove();
                                } else {
                                    C2737n c2737n9 = new C2737n(aVarA.getPrefix() + aVarA.a(), null, new k.e(aVarA.b().f23122a));
                                    c2737nE2.b(c2737n9);
                                    C2739p.c(itP2, c2737n8, c2737n9);
                                }
                            }
                        }
                    }
                    c2737n7.f22547h = false;
                }
            }
        }
        String str4 = c2737n2.f22543a;
        if (str4 != null && str4.length() >= 36) {
            String lowerCase = c2737n2.f22543a.toLowerCase();
            if (lowerCase.startsWith("uuid:")) {
                lowerCase = lowerCase.substring(5);
            }
            boolean[] zArr = C2731h.f22521a;
            if (lowerCase != null) {
                boolean z11 = true;
                int i16 = 0;
                int i17 = 0;
                while (i17 < lowerCase.length()) {
                    if (lowerCase.charAt(i17) == '-') {
                        i16++;
                        z11 = z11 && (i17 == 8 || i17 == 13 || i17 == 18 || i17 == 23);
                    }
                    i17++;
                }
                if (z11 && 4 == i16 && 36 == i17) {
                    C2737n c2737nD = C2738o.d(c2737n2, C2782a.a("http://ns.adobe.com/xap/1.0/mm/", "InstanceID"), true, null);
                    if (c2737nD == null) {
                        throw new C2661c("Failure creating xmpMM:InstanceID", 9);
                    }
                    c2737nD.f22545f = null;
                    c2737nD.b = "uuid:".concat(lowerCase);
                    c2737nD.d = null;
                    k.e eVarK2 = c2737nD.k();
                    eVarK2.e(16, false);
                    eVarK2.e(64, false);
                    eVarK2.e(128, false);
                    c2737nD.e = null;
                    c2737n2.f22543a = null;
                }
            }
        }
        Iterator itP3 = c2737n2.p();
        while (itP3.hasNext()) {
            if (!((C2737n) itP3.next()).n()) {
                itP3.remove();
            }
        }
        return c2735l;
    }

    public static byte[] b(InterfaceC2662d interfaceC2662d, k.f fVar) throws C2661c {
        if (!(interfaceC2662d instanceof C2735l)) {
            throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(2048);
        r.a((C2735l) interfaceC2662d, byteArrayOutputStream, fVar);
        return byteArrayOutputStream.toByteArray();
    }
}
