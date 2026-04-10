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
public interface MinLengthDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.MinLengthDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$MinLengthDocument;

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
        public static MinLengthDocument newInstance() {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().newInstance(MinLengthDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, MinLengthDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static MinLengthDocument parse(String str) throws XmlException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(str, MinLengthDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static MinLengthDocument newInstance(XmlOptions xmlOptions) {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().newInstance(MinLengthDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, MinLengthDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static MinLengthDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(str, MinLengthDocument.type, xmlOptions);
        }

        public static MinLengthDocument parse(File file) throws XmlException, IOException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(file, MinLengthDocument.type, (XmlOptions) null);
        }

        public static MinLengthDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(file, MinLengthDocument.type, xmlOptions);
        }

        public static MinLengthDocument parse(URL url) throws XmlException, IOException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(url, MinLengthDocument.type, (XmlOptions) null);
        }

        public static MinLengthDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(url, MinLengthDocument.type, xmlOptions);
        }

        public static MinLengthDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(inputStream, MinLengthDocument.type, (XmlOptions) null);
        }

        public static MinLengthDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(inputStream, MinLengthDocument.type, xmlOptions);
        }

        public static MinLengthDocument parse(Reader reader) throws XmlException, IOException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(reader, MinLengthDocument.type, (XmlOptions) null);
        }

        public static MinLengthDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(reader, MinLengthDocument.type, xmlOptions);
        }

        public static MinLengthDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, MinLengthDocument.type, (XmlOptions) null);
        }

        public static MinLengthDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, MinLengthDocument.type, xmlOptions);
        }

        public static MinLengthDocument parse(Node node) throws XmlException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(node, MinLengthDocument.type, (XmlOptions) null);
        }

        public static MinLengthDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(node, MinLengthDocument.type, xmlOptions);
        }

        public static MinLengthDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, MinLengthDocument.type, (XmlOptions) null);
        }

        public static MinLengthDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (MinLengthDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, MinLengthDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$MinLengthDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.MinLengthDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$MinLengthDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "minlengthe7fddoctype");
    }

    NumFacet addNewMinLength();

    NumFacet getMinLength();

    void setMinLength(NumFacet numFacet);
}
