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
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface ImportDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.ImportDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ImportDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ImportDocument$Import;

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
        public static ImportDocument newInstance() {
            return (ImportDocument) XmlBeans.getContextTypeLoader().newInstance(ImportDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ImportDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ImportDocument parse(String str) throws XmlException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(str, ImportDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ImportDocument newInstance(XmlOptions xmlOptions) {
            return (ImportDocument) XmlBeans.getContextTypeLoader().newInstance(ImportDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ImportDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ImportDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(str, ImportDocument.type, xmlOptions);
        }

        public static ImportDocument parse(File file) throws XmlException, IOException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(file, ImportDocument.type, (XmlOptions) null);
        }

        public static ImportDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(file, ImportDocument.type, xmlOptions);
        }

        public static ImportDocument parse(URL url) throws XmlException, IOException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(url, ImportDocument.type, (XmlOptions) null);
        }

        public static ImportDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(url, ImportDocument.type, xmlOptions);
        }

        public static ImportDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ImportDocument.type, (XmlOptions) null);
        }

        public static ImportDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ImportDocument.type, xmlOptions);
        }

        public static ImportDocument parse(Reader reader) throws XmlException, IOException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(reader, ImportDocument.type, (XmlOptions) null);
        }

        public static ImportDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(reader, ImportDocument.type, xmlOptions);
        }

        public static ImportDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ImportDocument.type, (XmlOptions) null);
        }

        public static ImportDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ImportDocument.type, xmlOptions);
        }

        public static ImportDocument parse(Node node) throws XmlException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(node, ImportDocument.type, (XmlOptions) null);
        }

        public static ImportDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(node, ImportDocument.type, xmlOptions);
        }

        public static ImportDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ImportDocument.type, (XmlOptions) null);
        }

        public static ImportDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ImportDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ImportDocument.type, xmlOptions);
        }
    }

    public interface Import extends Annotated {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Import newInstance() {
                return (Import) XmlBeans.getContextTypeLoader().newInstance(Import.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Import newInstance(XmlOptions xmlOptions) {
                return (Import) XmlBeans.getContextTypeLoader().newInstance(Import.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ImportDocument$Import;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ImportDocument$Import");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ImportDocument$Import = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "importe2ffelemtype");
        }

        String getNamespace();

        String getSchemaLocation();

        boolean isSetNamespace();

        boolean isSetSchemaLocation();

        void setNamespace(String str);

        void setSchemaLocation(String str);

        void unsetNamespace();

        void unsetSchemaLocation();

        XmlAnyURI xgetNamespace();

        XmlAnyURI xgetSchemaLocation();

        void xsetNamespace(XmlAnyURI xmlAnyURI);

        void xsetSchemaLocation(XmlAnyURI xmlAnyURI);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ImportDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ImportDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ImportDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "import99fedoctype");
    }

    Import addNewImport();

    Import getImport();

    void setImport(Import r12);
}
