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
public interface LengthDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.LengthDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$LengthDocument;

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
        public static LengthDocument newInstance() {
            return (LengthDocument) XmlBeans.getContextTypeLoader().newInstance(LengthDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, LengthDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static LengthDocument parse(String str) throws XmlException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(str, LengthDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static LengthDocument newInstance(XmlOptions xmlOptions) {
            return (LengthDocument) XmlBeans.getContextTypeLoader().newInstance(LengthDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, LengthDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static LengthDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(str, LengthDocument.type, xmlOptions);
        }

        public static LengthDocument parse(File file) throws XmlException, IOException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(file, LengthDocument.type, (XmlOptions) null);
        }

        public static LengthDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(file, LengthDocument.type, xmlOptions);
        }

        public static LengthDocument parse(URL url) throws XmlException, IOException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(url, LengthDocument.type, (XmlOptions) null);
        }

        public static LengthDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(url, LengthDocument.type, xmlOptions);
        }

        public static LengthDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(inputStream, LengthDocument.type, (XmlOptions) null);
        }

        public static LengthDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(inputStream, LengthDocument.type, xmlOptions);
        }

        public static LengthDocument parse(Reader reader) throws XmlException, IOException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(reader, LengthDocument.type, (XmlOptions) null);
        }

        public static LengthDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(reader, LengthDocument.type, xmlOptions);
        }

        public static LengthDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, LengthDocument.type, (XmlOptions) null);
        }

        public static LengthDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, LengthDocument.type, xmlOptions);
        }

        public static LengthDocument parse(Node node) throws XmlException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(node, LengthDocument.type, (XmlOptions) null);
        }

        public static LengthDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(node, LengthDocument.type, xmlOptions);
        }

        public static LengthDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, LengthDocument.type, (XmlOptions) null);
        }

        public static LengthDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (LengthDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, LengthDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$LengthDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.LengthDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$LengthDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "length7edddoctype");
    }

    NumFacet addNewLength();

    NumFacet getLength();

    void setLength(NumFacet numFacet);
}
