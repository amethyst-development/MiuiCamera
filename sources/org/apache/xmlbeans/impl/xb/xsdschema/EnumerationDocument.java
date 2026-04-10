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
public interface EnumerationDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.EnumerationDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$EnumerationDocument;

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
        public static EnumerationDocument newInstance() {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().newInstance(EnumerationDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, EnumerationDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static EnumerationDocument parse(String str) throws XmlException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(str, EnumerationDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static EnumerationDocument newInstance(XmlOptions xmlOptions) {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().newInstance(EnumerationDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, EnumerationDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static EnumerationDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(str, EnumerationDocument.type, xmlOptions);
        }

        public static EnumerationDocument parse(File file) throws XmlException, IOException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(file, EnumerationDocument.type, (XmlOptions) null);
        }

        public static EnumerationDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(file, EnumerationDocument.type, xmlOptions);
        }

        public static EnumerationDocument parse(URL url) throws XmlException, IOException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(url, EnumerationDocument.type, (XmlOptions) null);
        }

        public static EnumerationDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(url, EnumerationDocument.type, xmlOptions);
        }

        public static EnumerationDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(inputStream, EnumerationDocument.type, (XmlOptions) null);
        }

        public static EnumerationDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(inputStream, EnumerationDocument.type, xmlOptions);
        }

        public static EnumerationDocument parse(Reader reader) throws XmlException, IOException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(reader, EnumerationDocument.type, (XmlOptions) null);
        }

        public static EnumerationDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(reader, EnumerationDocument.type, xmlOptions);
        }

        public static EnumerationDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, EnumerationDocument.type, (XmlOptions) null);
        }

        public static EnumerationDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, EnumerationDocument.type, xmlOptions);
        }

        public static EnumerationDocument parse(Node node) throws XmlException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(node, EnumerationDocument.type, (XmlOptions) null);
        }

        public static EnumerationDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(node, EnumerationDocument.type, xmlOptions);
        }

        public static EnumerationDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, EnumerationDocument.type, (XmlOptions) null);
        }

        public static EnumerationDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (EnumerationDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, EnumerationDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$EnumerationDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.EnumerationDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$EnumerationDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "enumeration052edoctype");
    }

    NoFixedFacet addNewEnumeration();

    NoFixedFacet getEnumeration();

    void setEnumeration(NoFixedFacet noFixedFacet);
}
