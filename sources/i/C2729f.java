package i;

import h.C2661c;
import h.C2663e;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.HttpUrl;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.w3c.dom.Attr;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* JADX INFO: renamed from: i.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2729f {
    public static C2737n a(C2735l c2735l, C2737n c2737n, Node node, String str, boolean z4) throws C2661c {
        C2740q c2740q = C2663e.f22296a;
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null) {
            throw new C2661c("XML namespace required for all elements and attributes", 202);
        }
        if ("http://purl.org/dc/1.1/".equals(namespaceURI)) {
            namespaceURI = "http://purl.org/dc/elements/1.1/";
        }
        String strB = c2740q.b(namespaceURI);
        if (strB == null) {
            strB = c2740q.e(namespaceURI, node.getPrefix() != null ? node.getPrefix() : "_dflt");
        }
        StringBuilder sbG = androidx.constraintlayout.core.a.g(strB);
        sbG.append(node.getLocalName());
        String string = sbG.toString();
        k.e eVar = new k.e();
        boolean z7 = false;
        if (z4) {
            c2737n = C2738o.e(c2735l.f22541a, namespaceURI, "_dflt", true);
            c2737n.f22546g = false;
            if (c2740q.a(string) != null) {
                c2735l.f22541a.f22547h = true;
                c2737n.f22547h = true;
                z7 = true;
            }
        }
        boolean zEquals = "rdf:li".equals(string);
        boolean zEquals2 = "rdf:value".equals(string);
        C2737n c2737n2 = new C2737n(string, str, eVar);
        c2737n2.f22548i = z7;
        if (zEquals2) {
            c2737n.a(1, c2737n2);
        } else {
            c2737n.b(c2737n2);
        }
        if (zEquals2) {
            if (z4 || !c2737n.k().c(256)) {
                throw new C2661c("Misplaced rdf:value element", 202);
            }
            c2737n.f22549j = true;
        }
        if (zEquals) {
            if (!c2737n.k().c(512)) {
                throw new C2661c("Misplaced rdf:li element", 202);
            }
            c2737n2.f22543a = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        return c2737n2;
    }

    public static void b(C2737n c2737n, String str, String str2) throws C2661c {
        if ("xml:lang".equals(str)) {
            str2 = C2731h.e(str2);
        }
        c2737n.c(new C2737n(str, str2, null));
    }

    public static void c(C2737n c2737n) throws C2661c {
        int i10 = 1;
        C2737n c2737nH = c2737n.h(1);
        if (c2737nH.k().c(64)) {
            if (c2737n.k().c(64)) {
                throw new C2661c("Redundant xml:lang for rdf:value element", 203);
            }
            C2737n c2737nL = c2737nH.l(1);
            c2737nH.r(c2737nL);
            c2737n.c(c2737nL);
        }
        while (true) {
            ArrayList arrayList = c2737nH.e;
            if (i10 > (arrayList != null ? arrayList.size() : 0)) {
                break;
            }
            c2737n.c(c2737nH.l(i10));
            i10++;
        }
        for (int i11 = 2; i11 <= c2737n.j(); i11++) {
            c2737n.c(c2737n.h(i11));
        }
        c2737n.f22549j = false;
        c2737n.k().g(false);
        k.e eVarK = c2737n.k();
        k.e eVarK2 = c2737nH.k();
        if (eVarK2 != null) {
            int i12 = eVarK2.f23122a | eVarK.f23122a;
            eVarK.b(i12);
            eVarK.f23122a = i12;
        } else {
            eVarK.getClass();
        }
        c2737n.b = c2737nH.b;
        c2737n.d = null;
        Iterator itP = c2737nH.p();
        while (itP.hasNext()) {
            c2737n.b((C2737n) itP.next());
        }
    }

    public static int d(Node node) {
        String localName = node.getLocalName();
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null && (("about".equals(localName) || "ID".equals(localName)) && (node instanceof Attr) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(((Attr) node).getOwnerElement().getNamespaceURI()))) {
            namespaceURI = "http://www.w3.org/1999/02/22-rdf-syntax-ns#";
        }
        if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
            return 0;
        }
        if ("li".equals(localName)) {
            return 9;
        }
        if ("parseType".equals(localName)) {
            return 4;
        }
        if ("Description".equals(localName)) {
            return 8;
        }
        if ("about".equals(localName)) {
            return 3;
        }
        if ("resource".equals(localName)) {
            return 5;
        }
        if ("RDF".equals(localName)) {
            return 1;
        }
        if ("ID".equals(localName)) {
            return 2;
        }
        if ("nodeID".equals(localName)) {
            return 6;
        }
        if ("datatype".equals(localName)) {
            return 7;
        }
        if ("aboutEach".equals(localName)) {
            return 10;
        }
        if ("aboutEachPrefix".equals(localName)) {
            return 11;
        }
        return "bagID".equals(localName) ? 12 : 0;
    }

    public static boolean e(Node node) {
        if (node.getNodeType() != 3) {
            return false;
        }
        String nodeValue = node.getNodeValue();
        for (int i10 = 0; i10 < nodeValue.length(); i10++) {
            if (!Character.isWhitespace(nodeValue.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(C2735l c2735l, C2737n c2737n, Node node, boolean z4) throws C2661c {
        boolean z7;
        int i10;
        String nodeName;
        if (node.hasChildNodes()) {
            throw new C2661c("Nested content not allowed with rdf:resource or property attributes", 202);
        }
        Node node2 = null;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (int i11 = 0; i11 < node.getAttributes().getLength(); i11++) {
            Node nodeItem = node.getAttributes().item(i11);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                int iD = d(nodeItem);
                if (iD != 0) {
                    if (iD == 2) {
                        continue;
                    } else if (iD != 5) {
                        if (iD != 6) {
                            throw new C2661c("Unrecognized attribute of empty property element", 202);
                        }
                        if (z11) {
                            throw new C2661c("Empty property element can't have both rdf:resource and rdf:nodeID", 202);
                        }
                        z13 = true;
                    } else {
                        if (z13) {
                            throw new C2661c("Empty property element can't have both rdf:resource and rdf:nodeID", 202);
                        }
                        if (z10) {
                            throw new C2661c("Empty property element can't have both rdf:value and rdf:resource", 203);
                        }
                        if (!z10) {
                            node2 = nodeItem;
                        }
                        z11 = true;
                    }
                } else if ("value".equals(nodeItem.getLocalName()) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(nodeItem.getNamespaceURI())) {
                    if (z11) {
                        throw new C2661c("Empty property element can't have both rdf:value and rdf:resource", 203);
                    }
                    node2 = nodeItem;
                    z10 = true;
                } else if (!"xml:lang".equals(nodeItem.getNodeName())) {
                    z12 = true;
                }
            }
        }
        C2737n c2737nA = a(c2735l, c2737n, node, "", z4);
        if (!z10 && !z11) {
            if (z12) {
                c2737nA.k().g(true);
                z7 = true;
            }
            for (i10 = 0; i10 < node.getAttributes().getLength(); i10++) {
                Node nodeItem2 = node.getAttributes().item(i10);
                if (nodeItem2 != node2 && !"xmlns".equals(nodeItem2.getPrefix()) && (nodeItem2.getPrefix() != null || !"xmlns".equals(nodeItem2.getNodeName()))) {
                    int iD2 = d(nodeItem2);
                    if (iD2 == 0) {
                        nodeName = nodeItem2.getNodeName();
                        if (!z7) {
                            b(c2737nA, nodeName, nodeItem2.getNodeValue());
                        } else if ("xml:lang".equals(nodeName)) {
                            b(c2737nA, "xml:lang", nodeItem2.getNodeValue());
                        } else {
                            a(c2735l, c2737nA, nodeItem2, nodeItem2.getNodeValue(), false);
                        }
                    } else if (iD2 != 2) {
                        if (iD2 == 5) {
                            nodeName = "rdf:resource";
                            b(c2737nA, nodeName, nodeItem2.getNodeValue());
                        } else if (iD2 != 6) {
                            throw new C2661c("Unrecognized attribute of empty property element", 202);
                        }
                    }
                }
            }
        }
        c2737nA.b = node2 != null ? node2.getNodeValue() : "";
        if (!z10) {
            c2737nA.k().e(2, true);
        }
        z7 = false;
        while (i10 < node.getAttributes().getLength()) {
        }
    }

    public static void g(C2735l c2735l, C2737n c2737n, Node node, boolean z4) throws C2661c {
        C2737n c2737nA = a(c2735l, c2737n, node, null, z4);
        for (int i10 = 0; i10 < node.getAttributes().getLength(); i10++) {
            Node nodeItem = node.getAttributes().item(i10);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                String namespaceURI = nodeItem.getNamespaceURI();
                String localName = nodeItem.getLocalName();
                if ("xml:lang".equals(nodeItem.getNodeName())) {
                    b(c2737nA, "xml:lang", nodeItem.getNodeValue());
                } else if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI) || (!"ID".equals(localName) && !"datatype".equals(localName))) {
                    throw new C2661c("Invalid attribute for literal property element", 202);
                }
            }
        }
        String string = "";
        for (int i11 = 0; i11 < node.getChildNodes().getLength(); i11++) {
            Node nodeItem2 = node.getChildNodes().item(i11);
            if (nodeItem2.getNodeType() != 3) {
                throw new C2661c("Invalid child of literal property element", 202);
            }
            StringBuilder sbG = androidx.constraintlayout.core.a.g(string);
            sbG.append(nodeItem2.getNodeValue());
            string = sbG.toString();
        }
        c2737nA.b = string;
    }

    public static void h(C2735l c2735l, C2737n c2737n, Node node, boolean z4) throws C2661c {
        int iD = d(node);
        if (iD != 8 && iD != 0) {
            throw new C2661c("Node element must be rdf:Description or typed node", 202);
        }
        if (z4 && iD == 0) {
            throw new C2661c("Top level typed node not allowed", 203);
        }
        int i10 = 0;
        for (int i11 = 0; i11 < node.getAttributes().getLength(); i11++) {
            Node nodeItem = node.getAttributes().item(i11);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                int iD2 = d(nodeItem);
                if (iD2 == 0) {
                    a(c2735l, c2737n, nodeItem, nodeItem.getNodeValue(), z4);
                } else {
                    if (iD2 != 6 && iD2 != 2 && iD2 != 3) {
                        throw new C2661c("Invalid nodeElement attribute", 202);
                    }
                    if (i10 > 0) {
                        throw new C2661c("Mutally exclusive about, ID, nodeID attributes", 202);
                    }
                    i10++;
                    if (z4 && iD2 == 3) {
                        String str = c2737n.f22543a;
                        if (str == null || str.length() <= 0) {
                            c2737n.f22543a = nodeItem.getNodeValue();
                        } else if (!c2737n.f22543a.equals(nodeItem.getNodeValue())) {
                            throw new C2661c("Mismatched top level rdf:about values", 203);
                        }
                    }
                }
            }
        }
        i(c2735l, c2737n, node, z4);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(C2735l c2735l, C2737n c2737n, Node node, boolean z4) throws C2661c {
        boolean z7;
        boolean z10;
        for (int i10 = 0; i10 < node.getChildNodes().getLength(); i10++) {
            Node nodeItem = node.getChildNodes().item(i10);
            if (!e(nodeItem)) {
                if (nodeItem.getNodeType() != 1) {
                    throw new C2661c("Expected property element node not found", 202);
                }
                int iD = d(nodeItem);
                if (!((iD == 8 || (10 <= iD && iD <= 12)) ? false : !(1 <= iD && iD <= 7))) {
                    throw new C2661c("Invalid property element name", 202);
                }
                NamedNodeMap attributes = nodeItem.getAttributes();
                ArrayList arrayList = null;
                for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                    Node nodeItem2 = attributes.item(i11);
                    if ("xmlns".equals(nodeItem2.getPrefix()) || (nodeItem2.getPrefix() == null && "xmlns".equals(nodeItem2.getNodeName()))) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(nodeItem2.getNodeName());
                    }
                }
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        attributes.removeNamedItem((String) it.next());
                    }
                }
                if (attributes.getLength() > 3) {
                    f(c2735l, c2737n, nodeItem, z4);
                } else {
                    for (int i12 = 0; i12 < attributes.getLength(); i12++) {
                        Node nodeItem3 = attributes.item(i12);
                        String localName = nodeItem3.getLocalName();
                        String namespaceURI = nodeItem3.getNamespaceURI();
                        String nodeValue = nodeItem3.getNodeValue();
                        if (!"xml:lang".equals(nodeItem3.getNodeName()) || ("ID".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI))) {
                            if ("datatype".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                                g(c2735l, c2737n, nodeItem, z4);
                            } else if ("parseType".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                                if ("Literal".equals(nodeValue)) {
                                    throw new C2661c("ParseTypeLiteral property element not allowed", 203);
                                }
                                if (!"Resource".equals(nodeValue)) {
                                    if (!"Collection".equals(nodeValue)) {
                                        throw new C2661c("ParseTypeOther property element not allowed", 203);
                                    }
                                    throw new C2661c("ParseTypeCollection property element not allowed", 203);
                                }
                                C2737n c2737nA = a(c2735l, c2737n, nodeItem, "", z4);
                                c2737nA.k().g(true);
                                for (int i13 = 0; i13 < nodeItem.getAttributes().getLength(); i13++) {
                                    Node nodeItem4 = nodeItem.getAttributes().item(i13);
                                    if (!"xmlns".equals(nodeItem4.getPrefix()) && (nodeItem4.getPrefix() != null || !"xmlns".equals(nodeItem4.getNodeName()))) {
                                        String localName2 = nodeItem4.getLocalName();
                                        String namespaceURI2 = nodeItem4.getNamespaceURI();
                                        if ("xml:lang".equals(nodeItem4.getNodeName())) {
                                            b(c2737nA, "xml:lang", nodeItem4.getNodeValue());
                                        } else if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI2) || (!"ID".equals(localName2) && !"parseType".equals(localName2))) {
                                            throw new C2661c("Invalid attribute for ParseTypeResource property element", 202);
                                        }
                                    }
                                }
                                i(c2735l, c2737nA, nodeItem, false);
                                if (c2737nA.f22549j) {
                                    c(c2737nA);
                                }
                            }
                        }
                    }
                    if (nodeItem.hasChildNodes()) {
                        int i14 = 0;
                        while (true) {
                            if (i14 >= nodeItem.getChildNodes().getLength()) {
                                g(c2735l, c2737n, nodeItem, z4);
                                break;
                            }
                            if (nodeItem.getChildNodes().item(i14).getNodeType() == 3) {
                                i14++;
                            } else if (z4 && "iX:changes".equals(nodeItem.getNodeName())) {
                                z7 = false;
                            } else {
                                C2737n c2737nA2 = a(c2735l, c2737n, nodeItem, "", z4);
                                for (int i15 = 0; i15 < nodeItem.getAttributes().getLength(); i15++) {
                                    Node nodeItem5 = nodeItem.getAttributes().item(i15);
                                    if (!"xmlns".equals(nodeItem5.getPrefix()) && (nodeItem5.getPrefix() != null || !"xmlns".equals(nodeItem5.getNodeName()))) {
                                        String localName3 = nodeItem5.getLocalName();
                                        String namespaceURI3 = nodeItem5.getNamespaceURI();
                                        if ("xml:lang".equals(nodeItem5.getNodeName())) {
                                            b(c2737nA2, "xml:lang", nodeItem5.getNodeValue());
                                        } else if (!"ID".equals(localName3) || !"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI3)) {
                                            throw new C2661c("Invalid attribute for resource property element", 202);
                                        }
                                    }
                                }
                                boolean z11 = false;
                                for (int i16 = 0; i16 < nodeItem.getChildNodes().getLength(); i16++) {
                                    Node nodeItem6 = nodeItem.getChildNodes().item(i16);
                                    if (!e(nodeItem6)) {
                                        if (nodeItem6.getNodeType() != 1 || z11) {
                                            if (!z11) {
                                                throw new C2661c("Children of resource property element must be XML elements", 202);
                                            }
                                            throw new C2661c("Invalid child of resource property element", 202);
                                        }
                                        boolean zEquals = "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(nodeItem6.getNamespaceURI());
                                        String localName4 = nodeItem6.getLocalName();
                                        if (zEquals && "Bag".equals(localName4)) {
                                            c2737nA2.k().e(512, true);
                                        } else if (zEquals && "Seq".equals(localName4)) {
                                            k.e eVarK = c2737nA2.k();
                                            eVarK.e(512, true);
                                            eVarK.e(1024, true);
                                        } else if (zEquals && "Alt".equals(localName4)) {
                                            k.e eVarK2 = c2737nA2.k();
                                            eVarK2.e(512, true);
                                            eVarK2.e(1024, true);
                                            eVarK2.e(2048, true);
                                        } else {
                                            c2737nA2.k().g(true);
                                            if (!zEquals && !"Description".equals(localName4)) {
                                                String namespaceURI4 = nodeItem6.getNamespaceURI();
                                                if (namespaceURI4 == null) {
                                                    throw new C2661c("All XML elements must be in a namespace", 203);
                                                }
                                                b(c2737nA2, "rdf:type", namespaceURI4 + NameUtil.COLON + localName4);
                                            }
                                        }
                                        h(c2735l, c2737nA2, nodeItem6, false);
                                        if (c2737nA2.f22549j) {
                                            c(c2737nA2);
                                        } else if (c2737nA2.k().c(2048) && c2737nA2.k().c(2048) && c2737nA2.n()) {
                                            Iterator itP = c2737nA2.p();
                                            while (itP.hasNext()) {
                                                if (((C2737n) itP.next()).k().c(64)) {
                                                    z10 = true;
                                                    c2737nA2.k().e(4096, true);
                                                    C2738o.h(c2737nA2);
                                                    break;
                                                }
                                            }
                                        }
                                        z10 = true;
                                        z11 = z10;
                                    }
                                }
                                z7 = false;
                                if (!z11) {
                                    throw new C2661c("Missing child of resource property element", 202);
                                }
                            }
                        }
                    } else {
                        f(c2735l, c2737n, nodeItem, z4);
                    }
                }
            }
        }
    }
}
