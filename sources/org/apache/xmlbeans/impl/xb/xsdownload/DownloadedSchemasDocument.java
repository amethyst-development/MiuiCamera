package org.apache.xmlbeans.impl.xb.xsdownload;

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
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface DownloadedSchemasDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdownload.DownloadedSchemasDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdownload$DownloadedSchemasDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdownload$DownloadedSchemasDocument$DownloadedSchemas;

        public static /* synthetic */ Class class$(String str) throws Throwable {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException e) {
                throw C0542c0.l(e);
            }
        }
    }

    public interface DownloadedSchemas extends XmlObject {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static DownloadedSchemas newInstance() {
                return (DownloadedSchemas) XmlBeans.getContextTypeLoader().newInstance(DownloadedSchemas.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static DownloadedSchemas newInstance(XmlOptions xmlOptions) {
                return (DownloadedSchemas) XmlBeans.getContextTypeLoader().newInstance(DownloadedSchemas.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdownload$DownloadedSchemasDocument$DownloadedSchemas;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdownload.DownloadedSchemasDocument$DownloadedSchemas");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdownload$DownloadedSchemasDocument$DownloadedSchemas = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLTOOLS", "downloadedschemasb3efelemtype");
        }

        DownloadedSchemaEntry addNewEntry();

        String getDefaultDirectory();

        DownloadedSchemaEntry getEntryArray(int i10);

        DownloadedSchemaEntry[] getEntryArray();

        DownloadedSchemaEntry insertNewEntry(int i10);

        boolean isSetDefaultDirectory();

        void removeEntry(int i10);

        void setDefaultDirectory(String str);

        void setEntryArray(int i10, DownloadedSchemaEntry downloadedSchemaEntry);

        void setEntryArray(DownloadedSchemaEntry[] downloadedSchemaEntryArr);

        int sizeOfEntryArray();

        void unsetDefaultDirectory();

        XmlToken xgetDefaultDirectory();

        void xsetDefaultDirectory(XmlToken xmlToken);
    }

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static DownloadedSchemasDocument newInstance() {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().newInstance(DownloadedSchemasDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, DownloadedSchemasDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static DownloadedSchemasDocument parse(String str) throws XmlException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(str, DownloadedSchemasDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static DownloadedSchemasDocument newInstance(XmlOptions xmlOptions) {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().newInstance(DownloadedSchemasDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, DownloadedSchemasDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static DownloadedSchemasDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(str, DownloadedSchemasDocument.type, xmlOptions);
        }

        public static DownloadedSchemasDocument parse(File file) throws XmlException, IOException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(file, DownloadedSchemasDocument.type, (XmlOptions) null);
        }

        public static DownloadedSchemasDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(file, DownloadedSchemasDocument.type, xmlOptions);
        }

        public static DownloadedSchemasDocument parse(URL url) throws XmlException, IOException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(url, DownloadedSchemasDocument.type, (XmlOptions) null);
        }

        public static DownloadedSchemasDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(url, DownloadedSchemasDocument.type, xmlOptions);
        }

        public static DownloadedSchemasDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(inputStream, DownloadedSchemasDocument.type, (XmlOptions) null);
        }

        public static DownloadedSchemasDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(inputStream, DownloadedSchemasDocument.type, xmlOptions);
        }

        public static DownloadedSchemasDocument parse(Reader reader) throws XmlException, IOException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(reader, DownloadedSchemasDocument.type, (XmlOptions) null);
        }

        public static DownloadedSchemasDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(reader, DownloadedSchemasDocument.type, xmlOptions);
        }

        public static DownloadedSchemasDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, DownloadedSchemasDocument.type, (XmlOptions) null);
        }

        public static DownloadedSchemasDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, DownloadedSchemasDocument.type, xmlOptions);
        }

        public static DownloadedSchemasDocument parse(Node node) throws XmlException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(node, DownloadedSchemasDocument.type, (XmlOptions) null);
        }

        public static DownloadedSchemasDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(node, DownloadedSchemasDocument.type, xmlOptions);
        }

        public static DownloadedSchemasDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, DownloadedSchemasDocument.type, (XmlOptions) null);
        }

        public static DownloadedSchemasDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (DownloadedSchemasDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, DownloadedSchemasDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdownload$DownloadedSchemasDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdownload.DownloadedSchemasDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdownload$DownloadedSchemasDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLTOOLS", "downloadedschemas2dd7doctype");
    }

    DownloadedSchemas addNewDownloadedSchemas();

    DownloadedSchemas getDownloadedSchemas();

    void setDownloadedSchemas(DownloadedSchemas downloadedSchemas);
}
