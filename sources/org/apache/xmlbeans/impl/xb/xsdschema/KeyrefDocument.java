package org.apache.xmlbeans.impl.xb.xsdschema;

import A.C0542c0;
import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface KeyrefDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.KeyrefDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$KeyrefDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$KeyrefDocument$Keyref;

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
        public static KeyrefDocument newInstance() {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().newInstance(KeyrefDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, KeyrefDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static KeyrefDocument parse(String str) throws XmlException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(str, KeyrefDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static KeyrefDocument newInstance(XmlOptions xmlOptions) {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().newInstance(KeyrefDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, KeyrefDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static KeyrefDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(str, KeyrefDocument.type, xmlOptions);
        }

        public static KeyrefDocument parse(File file) throws XmlException, IOException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(file, KeyrefDocument.type, (XmlOptions) null);
        }

        public static KeyrefDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(file, KeyrefDocument.type, xmlOptions);
        }

        public static KeyrefDocument parse(URL url) throws XmlException, IOException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(url, KeyrefDocument.type, (XmlOptions) null);
        }

        public static KeyrefDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(url, KeyrefDocument.type, xmlOptions);
        }

        public static KeyrefDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(inputStream, KeyrefDocument.type, (XmlOptions) null);
        }

        public static KeyrefDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(inputStream, KeyrefDocument.type, xmlOptions);
        }

        public static KeyrefDocument parse(Reader reader) throws XmlException, IOException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(reader, KeyrefDocument.type, (XmlOptions) null);
        }

        public static KeyrefDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(reader, KeyrefDocument.type, xmlOptions);
        }

        public static KeyrefDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, KeyrefDocument.type, (XmlOptions) null);
        }

        public static KeyrefDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, KeyrefDocument.type, xmlOptions);
        }

        public static KeyrefDocument parse(Node node) throws XmlException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(node, KeyrefDocument.type, (XmlOptions) null);
        }

        public static KeyrefDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(node, KeyrefDocument.type, xmlOptions);
        }

        public static KeyrefDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, KeyrefDocument.type, (XmlOptions) null);
        }

        public static KeyrefDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (KeyrefDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, KeyrefDocument.type, xmlOptions);
        }
    }

    public interface Keyref extends Keybase {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Keyref newInstance() {
                return (Keyref) XmlBeans.getContextTypeLoader().newInstance(Keyref.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Keyref newInstance(XmlOptions xmlOptions) {
                return (Keyref) XmlBeans.getContextTypeLoader().newInstance(Keyref.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$KeyrefDocument$Keyref;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.KeyrefDocument$Keyref");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$KeyrefDocument$Keyref = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "keyref7a1felemtype");
        }

        QName getRefer();

        void setRefer(QName qName);

        XmlQName xgetRefer();

        void xsetRefer(XmlQName xmlQName);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$KeyrefDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.KeyrefDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$KeyrefDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "keyref45afdoctype");
    }

    Keyref addNewKeyref();

    Keyref getKeyref();

    void setKeyref(Keyref keyref);
}
