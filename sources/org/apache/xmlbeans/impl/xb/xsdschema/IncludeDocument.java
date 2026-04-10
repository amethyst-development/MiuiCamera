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
public interface IncludeDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.IncludeDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$IncludeDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$IncludeDocument$Include;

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
        public static IncludeDocument newInstance() {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().newInstance(IncludeDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, IncludeDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static IncludeDocument parse(String str) throws XmlException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(str, IncludeDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static IncludeDocument newInstance(XmlOptions xmlOptions) {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().newInstance(IncludeDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, IncludeDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static IncludeDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(str, IncludeDocument.type, xmlOptions);
        }

        public static IncludeDocument parse(File file) throws XmlException, IOException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(file, IncludeDocument.type, (XmlOptions) null);
        }

        public static IncludeDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(file, IncludeDocument.type, xmlOptions);
        }

        public static IncludeDocument parse(URL url) throws XmlException, IOException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(url, IncludeDocument.type, (XmlOptions) null);
        }

        public static IncludeDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(url, IncludeDocument.type, xmlOptions);
        }

        public static IncludeDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(inputStream, IncludeDocument.type, (XmlOptions) null);
        }

        public static IncludeDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(inputStream, IncludeDocument.type, xmlOptions);
        }

        public static IncludeDocument parse(Reader reader) throws XmlException, IOException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(reader, IncludeDocument.type, (XmlOptions) null);
        }

        public static IncludeDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(reader, IncludeDocument.type, xmlOptions);
        }

        public static IncludeDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, IncludeDocument.type, (XmlOptions) null);
        }

        public static IncludeDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, IncludeDocument.type, xmlOptions);
        }

        public static IncludeDocument parse(Node node) throws XmlException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(node, IncludeDocument.type, (XmlOptions) null);
        }

        public static IncludeDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(node, IncludeDocument.type, xmlOptions);
        }

        public static IncludeDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, IncludeDocument.type, (XmlOptions) null);
        }

        public static IncludeDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (IncludeDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, IncludeDocument.type, xmlOptions);
        }
    }

    public interface Include extends Annotated {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Include newInstance() {
                return (Include) XmlBeans.getContextTypeLoader().newInstance(Include.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Include newInstance(XmlOptions xmlOptions) {
                return (Include) XmlBeans.getContextTypeLoader().newInstance(Include.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$IncludeDocument$Include;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.IncludeDocument$Include");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$IncludeDocument$Include = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "include59d9elemtype");
        }

        String getSchemaLocation();

        void setSchemaLocation(String str);

        XmlAnyURI xgetSchemaLocation();

        void xsetSchemaLocation(XmlAnyURI xmlAnyURI);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$IncludeDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.IncludeDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$IncludeDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "includeaf6ddoctype");
    }

    Include addNewInclude();

    Include getInclude();

    void setInclude(Include include);
}
