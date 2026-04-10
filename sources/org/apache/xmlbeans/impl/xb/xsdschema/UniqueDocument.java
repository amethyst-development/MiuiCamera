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
public interface UniqueDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.UniqueDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$UniqueDocument;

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
        public static UniqueDocument newInstance() {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().newInstance(UniqueDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, UniqueDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static UniqueDocument parse(String str) throws XmlException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(str, UniqueDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static UniqueDocument newInstance(XmlOptions xmlOptions) {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().newInstance(UniqueDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, UniqueDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static UniqueDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(str, UniqueDocument.type, xmlOptions);
        }

        public static UniqueDocument parse(File file) throws XmlException, IOException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(file, UniqueDocument.type, (XmlOptions) null);
        }

        public static UniqueDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(file, UniqueDocument.type, xmlOptions);
        }

        public static UniqueDocument parse(URL url) throws XmlException, IOException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(url, UniqueDocument.type, (XmlOptions) null);
        }

        public static UniqueDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(url, UniqueDocument.type, xmlOptions);
        }

        public static UniqueDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(inputStream, UniqueDocument.type, (XmlOptions) null);
        }

        public static UniqueDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(inputStream, UniqueDocument.type, xmlOptions);
        }

        public static UniqueDocument parse(Reader reader) throws XmlException, IOException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(reader, UniqueDocument.type, (XmlOptions) null);
        }

        public static UniqueDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(reader, UniqueDocument.type, xmlOptions);
        }

        public static UniqueDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, UniqueDocument.type, (XmlOptions) null);
        }

        public static UniqueDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, UniqueDocument.type, xmlOptions);
        }

        public static UniqueDocument parse(Node node) throws XmlException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(node, UniqueDocument.type, (XmlOptions) null);
        }

        public static UniqueDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(node, UniqueDocument.type, xmlOptions);
        }

        public static UniqueDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, UniqueDocument.type, (XmlOptions) null);
        }

        public static UniqueDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (UniqueDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, UniqueDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$UniqueDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.UniqueDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$UniqueDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "unique3752doctype");
    }

    Keybase addNewUnique();

    Keybase getUnique();

    void setUnique(Keybase keybase);
}
