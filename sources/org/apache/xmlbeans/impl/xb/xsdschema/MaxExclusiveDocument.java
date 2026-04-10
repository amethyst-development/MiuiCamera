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
public interface MaxExclusiveDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.MaxExclusiveDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$MaxExclusiveDocument;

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
        public static MaxExclusiveDocument newInstance() {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().newInstance(MaxExclusiveDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, MaxExclusiveDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static MaxExclusiveDocument parse(String str) throws XmlException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(str, MaxExclusiveDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static MaxExclusiveDocument newInstance(XmlOptions xmlOptions) {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().newInstance(MaxExclusiveDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, MaxExclusiveDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static MaxExclusiveDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(str, MaxExclusiveDocument.type, xmlOptions);
        }

        public static MaxExclusiveDocument parse(File file) throws XmlException, IOException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(file, MaxExclusiveDocument.type, (XmlOptions) null);
        }

        public static MaxExclusiveDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(file, MaxExclusiveDocument.type, xmlOptions);
        }

        public static MaxExclusiveDocument parse(URL url) throws XmlException, IOException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(url, MaxExclusiveDocument.type, (XmlOptions) null);
        }

        public static MaxExclusiveDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(url, MaxExclusiveDocument.type, xmlOptions);
        }

        public static MaxExclusiveDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(inputStream, MaxExclusiveDocument.type, (XmlOptions) null);
        }

        public static MaxExclusiveDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(inputStream, MaxExclusiveDocument.type, xmlOptions);
        }

        public static MaxExclusiveDocument parse(Reader reader) throws XmlException, IOException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(reader, MaxExclusiveDocument.type, (XmlOptions) null);
        }

        public static MaxExclusiveDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(reader, MaxExclusiveDocument.type, xmlOptions);
        }

        public static MaxExclusiveDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, MaxExclusiveDocument.type, (XmlOptions) null);
        }

        public static MaxExclusiveDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, MaxExclusiveDocument.type, xmlOptions);
        }

        public static MaxExclusiveDocument parse(Node node) throws XmlException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(node, MaxExclusiveDocument.type, (XmlOptions) null);
        }

        public static MaxExclusiveDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(node, MaxExclusiveDocument.type, xmlOptions);
        }

        public static MaxExclusiveDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, MaxExclusiveDocument.type, (XmlOptions) null);
        }

        public static MaxExclusiveDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (MaxExclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, MaxExclusiveDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$MaxExclusiveDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.MaxExclusiveDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$MaxExclusiveDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "maxexclusive6d69doctype");
    }

    Facet addNewMaxExclusive();

    Facet getMaxExclusive();

    void setMaxExclusive(Facet facet);
}
