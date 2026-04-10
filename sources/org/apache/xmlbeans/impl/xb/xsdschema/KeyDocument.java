package org.apache.xmlbeans.impl.xb.xsdschema;

import A.C0542c0;
import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface KeyDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.KeyDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$KeyDocument;

        public static /* synthetic */ Class class$(String str) throws Throwable {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException e) {
                throw C0542c0.l(e);
            }
        }
    }

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static KeyDocument newInstance() {
            return (KeyDocument) XmlBeans.getContextTypeLoader().newInstance(KeyDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, KeyDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static KeyDocument parse(String str) throws XmlException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(str, KeyDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static KeyDocument newInstance(XmlOptions xmlOptions) {
            return (KeyDocument) XmlBeans.getContextTypeLoader().newInstance(KeyDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, KeyDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static KeyDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(str, KeyDocument.type, xmlOptions);
        }

        public static KeyDocument parse(File file) throws XmlException, IOException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(file, KeyDocument.type, (XmlOptions) null);
        }

        public static KeyDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(file, KeyDocument.type, xmlOptions);
        }

        public static KeyDocument parse(URL url) throws XmlException, IOException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(url, KeyDocument.type, (XmlOptions) null);
        }

        public static KeyDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(url, KeyDocument.type, xmlOptions);
        }

        public static KeyDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(inputStream, KeyDocument.type, (XmlOptions) null);
        }

        public static KeyDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(inputStream, KeyDocument.type, xmlOptions);
        }

        public static KeyDocument parse(Reader reader) throws XmlException, IOException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(reader, KeyDocument.type, (XmlOptions) null);
        }

        public static KeyDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(reader, KeyDocument.type, xmlOptions);
        }

        public static KeyDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, KeyDocument.type, (XmlOptions) null);
        }

        public static KeyDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, KeyDocument.type, xmlOptions);
        }

        public static KeyDocument parse(Node node) throws XmlException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(node, KeyDocument.type, (XmlOptions) null);
        }

        public static KeyDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(node, KeyDocument.type, xmlOptions);
        }

        public static KeyDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, KeyDocument.type, (XmlOptions) null);
        }

        public static KeyDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (KeyDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, KeyDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$KeyDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.KeyDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$KeyDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "key5d16doctype");
    }

    Keybase addNewKey();

    Keybase getKey();

    void setKey(Keybase keybase);
}
