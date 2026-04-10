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
public interface MinExclusiveDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.MinExclusiveDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$MinExclusiveDocument;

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
        public static MinExclusiveDocument newInstance() {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().newInstance(MinExclusiveDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, MinExclusiveDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static MinExclusiveDocument parse(String str) throws XmlException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(str, MinExclusiveDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static MinExclusiveDocument newInstance(XmlOptions xmlOptions) {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().newInstance(MinExclusiveDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, MinExclusiveDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static MinExclusiveDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(str, MinExclusiveDocument.type, xmlOptions);
        }

        public static MinExclusiveDocument parse(File file) throws XmlException, IOException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(file, MinExclusiveDocument.type, (XmlOptions) null);
        }

        public static MinExclusiveDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(file, MinExclusiveDocument.type, xmlOptions);
        }

        public static MinExclusiveDocument parse(URL url) throws XmlException, IOException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(url, MinExclusiveDocument.type, (XmlOptions) null);
        }

        public static MinExclusiveDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(url, MinExclusiveDocument.type, xmlOptions);
        }

        public static MinExclusiveDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(inputStream, MinExclusiveDocument.type, (XmlOptions) null);
        }

        public static MinExclusiveDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(inputStream, MinExclusiveDocument.type, xmlOptions);
        }

        public static MinExclusiveDocument parse(Reader reader) throws XmlException, IOException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(reader, MinExclusiveDocument.type, (XmlOptions) null);
        }

        public static MinExclusiveDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(reader, MinExclusiveDocument.type, xmlOptions);
        }

        public static MinExclusiveDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, MinExclusiveDocument.type, (XmlOptions) null);
        }

        public static MinExclusiveDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, MinExclusiveDocument.type, xmlOptions);
        }

        public static MinExclusiveDocument parse(Node node) throws XmlException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(node, MinExclusiveDocument.type, (XmlOptions) null);
        }

        public static MinExclusiveDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(node, MinExclusiveDocument.type, xmlOptions);
        }

        public static MinExclusiveDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, MinExclusiveDocument.type, (XmlOptions) null);
        }

        public static MinExclusiveDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (MinExclusiveDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, MinExclusiveDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$MinExclusiveDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.MinExclusiveDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$MinExclusiveDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "minexclusive64d7doctype");
    }

    Facet addNewMinExclusive();

    Facet getMinExclusive();

    void setMinExclusive(Facet facet);
}
