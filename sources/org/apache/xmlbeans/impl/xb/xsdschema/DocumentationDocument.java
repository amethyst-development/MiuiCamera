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
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlLanguage;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface DocumentationDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.DocumentationDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$DocumentationDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$DocumentationDocument$Documentation;

        public static /* synthetic */ Class class$(String str) throws Throwable {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException e) {
                throw C0542c0.l(e);
            }
        }
    }

    public interface Documentation extends XmlObject {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Documentation newInstance() {
                return (Documentation) XmlBeans.getContextTypeLoader().newInstance(Documentation.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Documentation newInstance(XmlOptions xmlOptions) {
                return (Documentation) XmlBeans.getContextTypeLoader().newInstance(Documentation.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$DocumentationDocument$Documentation;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.DocumentationDocument$Documentation");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$DocumentationDocument$Documentation = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "documentationa475elemtype");
        }

        String getLang();

        String getSource();

        boolean isSetLang();

        boolean isSetSource();

        void setLang(String str);

        void setSource(String str);

        void unsetLang();

        void unsetSource();

        XmlLanguage xgetLang();

        XmlAnyURI xgetSource();

        void xsetLang(XmlLanguage xmlLanguage);

        void xsetSource(XmlAnyURI xmlAnyURI);
    }

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static DocumentationDocument newInstance() {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().newInstance(DocumentationDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, DocumentationDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static DocumentationDocument parse(String str) throws XmlException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(str, DocumentationDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static DocumentationDocument newInstance(XmlOptions xmlOptions) {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().newInstance(DocumentationDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, DocumentationDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static DocumentationDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(str, DocumentationDocument.type, xmlOptions);
        }

        public static DocumentationDocument parse(File file) throws XmlException, IOException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(file, DocumentationDocument.type, (XmlOptions) null);
        }

        public static DocumentationDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(file, DocumentationDocument.type, xmlOptions);
        }

        public static DocumentationDocument parse(URL url) throws XmlException, IOException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(url, DocumentationDocument.type, (XmlOptions) null);
        }

        public static DocumentationDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(url, DocumentationDocument.type, xmlOptions);
        }

        public static DocumentationDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(inputStream, DocumentationDocument.type, (XmlOptions) null);
        }

        public static DocumentationDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(inputStream, DocumentationDocument.type, xmlOptions);
        }

        public static DocumentationDocument parse(Reader reader) throws XmlException, IOException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(reader, DocumentationDocument.type, (XmlOptions) null);
        }

        public static DocumentationDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(reader, DocumentationDocument.type, xmlOptions);
        }

        public static DocumentationDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, DocumentationDocument.type, (XmlOptions) null);
        }

        public static DocumentationDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, DocumentationDocument.type, xmlOptions);
        }

        public static DocumentationDocument parse(Node node) throws XmlException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(node, DocumentationDocument.type, (XmlOptions) null);
        }

        public static DocumentationDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(node, DocumentationDocument.type, xmlOptions);
        }

        public static DocumentationDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, DocumentationDocument.type, (XmlOptions) null);
        }

        public static DocumentationDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (DocumentationDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, DocumentationDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$DocumentationDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.DocumentationDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$DocumentationDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "documentation6cdbdoctype");
    }

    Documentation addNewDocumentation();

    Documentation getDocumentation();

    void setDocumentation(Documentation documentation);
}
