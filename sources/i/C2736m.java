package i;

import h.C2661c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: renamed from: i.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2736m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f22542a = new Object();
    public static final DocumentBuilderFactory b = a();

    public static DocumentBuilderFactory a() {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        documentBuilderFactoryNewInstance.setIgnoringComments(true);
        try {
            documentBuilderFactoryNewInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://xerces.apache.org/xerces2-j/features.html#disallow-doctype-decl", false);
            documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://xerces.apache.org/xerces2-j/features.html#external-parameter-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            documentBuilderFactoryNewInstance.setXIncludeAware(false);
            documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
        } catch (Exception unused) {
        }
        return documentBuilderFactoryNewInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object[] b(Node node, boolean z4, Object[] objArr) {
        NodeList childNodes = node.getChildNodes();
        for (int i10 = 0; i10 < childNodes.getLength(); i10++) {
            Node nodeItem = childNodes.item(i10);
            if (7 == nodeItem.getNodeType()) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) nodeItem;
                if ("xpacket".equals(processingInstruction.getTarget())) {
                    objArr[2] = processingInstruction.getData();
                } else if (3 != nodeItem.getNodeType() && 7 != nodeItem.getNodeType()) {
                    String namespaceURI = nodeItem.getNamespaceURI();
                    String localName = nodeItem.getLocalName();
                    if (("xmpmeta".equals(localName) || "xapmeta".equals(localName)) && "adobe:ns:meta/".equals(namespaceURI)) {
                        return b(nodeItem, false, objArr);
                    }
                    if (!z4 && "RDF".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                        objArr[0] = nodeItem;
                        objArr[1] = f22542a;
                        return objArr;
                    }
                    Object[] objArrB = b(nodeItem, z4, objArr);
                    if (objArrB != null) {
                        return objArrB;
                    }
                }
            }
        }
        return null;
    }

    public static Document c(InputSource inputSource) throws C2661c {
        try {
            DocumentBuilder documentBuilderNewDocumentBuilder = b.newDocumentBuilder();
            documentBuilderNewDocumentBuilder.setErrorHandler(null);
            return documentBuilderNewDocumentBuilder.parse(inputSource);
        } catch (IOException e) {
            throw new C2661c("Error reading the XML-file", 204, e);
        } catch (ParserConfigurationException e2) {
            throw new C2661c("XML Parser not correctly configured", 0, e2);
        } catch (SAXException e4) {
            throw new C2661c("XML parsing failure", 201, e4);
        }
    }

    public static Document d(C2725b c2725b, k.d dVar) throws C2661c {
        InputSource inputSource = new InputSource(new ByteArrayInputStream(c2725b.f22515a, 0, c2725b.b));
        try {
            if (dVar.c(64)) {
                try {
                    b.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                } catch (Throwable unused) {
                }
            }
            return c(inputSource);
        } catch (C2661c e) {
            int i10 = e.f22295a;
            if (i10 != 201 && i10 != 204) {
                throw e;
            }
            if (dVar.c(16) && "UTF-8".equals(c2725b.b())) {
                byte[] bArr = new byte[8];
                int i11 = (c2725b.b * 4) / 3;
                C2725b c2725b2 = new C2725b();
                c2725b2.f22516c = null;
                c2725b2.f22515a = new byte[i11];
                c2725b2.b = 0;
                int i12 = 0;
                char c6 = 0;
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    int i15 = c2725b.b;
                    if (i12 >= i15) {
                        if (c6 == 11) {
                            for (int i16 = 0; i16 < i14; i16++) {
                                byte[] bArrF = Ae.b.f(bArr[i16]);
                                int length = bArrF.length;
                                c2725b2.a(c2725b2.b + length);
                                System.arraycopy(bArrF, 0, c2725b2.f22515a, c2725b2.b, length);
                                c2725b2.b += length;
                            }
                        }
                        c2725b = c2725b2;
                    } else {
                        if (i12 >= i15) {
                            throw new IndexOutOfBoundsException("The index exceeds the valid buffer area");
                        }
                        byte b4 = c2725b.f22515a[i12];
                        int i17 = b4 & 255;
                        if (c6 == 11) {
                            if (i13 <= 0 || (b4 & 192) != 128) {
                                byte[] bArrF2 = Ae.b.f(bArr[0]);
                                int length2 = bArrF2.length;
                                c2725b2.a(c2725b2.b + length2);
                                System.arraycopy(bArrF2, 0, c2725b2.f22515a, c2725b2.b, length2);
                                c2725b2.b += length2;
                                i12 -= i14;
                            } else {
                                int i18 = i14 + 1;
                                bArr[i14] = (byte) i17;
                                i13--;
                                if (i13 == 0) {
                                    c2725b2.a(c2725b2.b + i18);
                                    System.arraycopy(bArr, 0, c2725b2.f22515a, c2725b2.b, i18);
                                    c2725b2.b += i18;
                                } else {
                                    i14 = i18;
                                }
                            }
                            c6 = 0;
                            i14 = 0;
                        } else if (i17 < 127) {
                            byte b10 = (byte) i17;
                            c2725b2.a(c2725b2.b + 1);
                            byte[] bArr2 = c2725b2.f22515a;
                            int i19 = c2725b2.b;
                            c2725b2.b = i19 + 1;
                            bArr2[i19] = b10;
                        } else if (i17 >= 192) {
                            i13 = -1;
                            for (int i20 = i17; i13 < 8 && (i20 & 128) == 128; i20 <<= 1) {
                                i13++;
                            }
                            bArr[i14] = (byte) i17;
                            i14++;
                            c6 = 11;
                        } else {
                            byte[] bArrF3 = Ae.b.f((byte) i17);
                            int length3 = bArrF3.length;
                            c2725b2.a(c2725b2.b + length3);
                            System.arraycopy(bArrF3, 0, c2725b2.f22515a, c2725b2.b, length3);
                            c2725b2.b += length3;
                        }
                        i12++;
                    }
                }
            }
            if (!dVar.c(8)) {
                return c(new InputSource(new ByteArrayInputStream(c2725b.f22515a, 0, c2725b.b)));
            }
            try {
                C2727d c2727d = new C2727d(new InputStreamReader(new ByteArrayInputStream(c2725b.f22515a, 0, c2725b.b), c2725b.b()), 8);
                c2727d.f22518a = 0;
                c2727d.b = 0;
                c2727d.f22519c = 0;
                return c(new InputSource(c2727d));
            } catch (UnsupportedEncodingException unused2) {
                throw new C2661c("Unsupported Encoding", 9, e);
            }
        }
    }
}
