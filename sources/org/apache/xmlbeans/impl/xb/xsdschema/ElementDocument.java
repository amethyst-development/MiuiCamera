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
public interface ElementDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.ElementDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ElementDocument;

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
        public static ElementDocument newInstance() {
            return (ElementDocument) XmlBeans.getContextTypeLoader().newInstance(ElementDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ElementDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ElementDocument parse(String str) throws XmlException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(str, ElementDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ElementDocument newInstance(XmlOptions xmlOptions) {
            return (ElementDocument) XmlBeans.getContextTypeLoader().newInstance(ElementDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ElementDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ElementDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(str, ElementDocument.type, xmlOptions);
        }

        public static ElementDocument parse(File file) throws XmlException, IOException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(file, ElementDocument.type, (XmlOptions) null);
        }

        public static ElementDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(file, ElementDocument.type, xmlOptions);
        }

        public static ElementDocument parse(URL url) throws XmlException, IOException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(url, ElementDocument.type, (XmlOptions) null);
        }

        public static ElementDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(url, ElementDocument.type, xmlOptions);
        }

        public static ElementDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ElementDocument.type, (XmlOptions) null);
        }

        public static ElementDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ElementDocument.type, xmlOptions);
        }

        public static ElementDocument parse(Reader reader) throws XmlException, IOException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(reader, ElementDocument.type, (XmlOptions) null);
        }

        public static ElementDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(reader, ElementDocument.type, xmlOptions);
        }

        public static ElementDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ElementDocument.type, (XmlOptions) null);
        }

        public static ElementDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ElementDocument.type, xmlOptions);
        }

        public static ElementDocument parse(Node node) throws XmlException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(node, ElementDocument.type, (XmlOptions) null);
        }

        public static ElementDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(node, ElementDocument.type, xmlOptions);
        }

        public static ElementDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ElementDocument.type, (XmlOptions) null);
        }

        public static ElementDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ElementDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ElementDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ElementDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ElementDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ElementDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "element7f99doctype");
    }

    TopLevelElement addNewElement();

    TopLevelElement getElement();

    void setElement(TopLevelElement topLevelElement);
}
