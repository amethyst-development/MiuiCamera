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
public interface MinInclusiveDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.MinInclusiveDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$MinInclusiveDocument;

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
        public static MinInclusiveDocument newInstance() {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().newInstance(MinInclusiveDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, MinInclusiveDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static MinInclusiveDocument parse(String str) throws XmlException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(str, MinInclusiveDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static MinInclusiveDocument newInstance(XmlOptions xmlOptions) {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().newInstance(MinInclusiveDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, MinInclusiveDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static MinInclusiveDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(str, MinInclusiveDocument.type, xmlOptions);
        }

        public static MinInclusiveDocument parse(File file) throws XmlException, IOException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(file, MinInclusiveDocument.type, (XmlOptions) null);
        }

        public static MinInclusiveDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(file, MinInclusiveDocument.type, xmlOptions);
        }

        public static MinInclusiveDocument parse(URL url) throws XmlException, IOException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(url, MinInclusiveDocument.type, (XmlOptions) null);
        }

        public static MinInclusiveDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(url, MinInclusiveDocument.type, xmlOptions);
        }

        public static MinInclusiveDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(inputStream, MinInclusiveDocument.type, (XmlOptions) null);
        }

        public static MinInclusiveDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(inputStream, MinInclusiveDocument.type, xmlOptions);
        }

        public static MinInclusiveDocument parse(Reader reader) throws XmlException, IOException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(reader, MinInclusiveDocument.type, (XmlOptions) null);
        }

        public static MinInclusiveDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(reader, MinInclusiveDocument.type, xmlOptions);
        }

        public static MinInclusiveDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, MinInclusiveDocument.type, (XmlOptions) null);
        }

        public static MinInclusiveDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, MinInclusiveDocument.type, xmlOptions);
        }

        public static MinInclusiveDocument parse(Node node) throws XmlException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(node, MinInclusiveDocument.type, (XmlOptions) null);
        }

        public static MinInclusiveDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(node, MinInclusiveDocument.type, xmlOptions);
        }

        public static MinInclusiveDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, MinInclusiveDocument.type, (XmlOptions) null);
        }

        public static MinInclusiveDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (MinInclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, MinInclusiveDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$MinInclusiveDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.MinInclusiveDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$MinInclusiveDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "mininclusive8b49doctype");
    }

    Facet addNewMinInclusive();

    Facet getMinInclusive();

    void setMinInclusive(Facet facet);
}
