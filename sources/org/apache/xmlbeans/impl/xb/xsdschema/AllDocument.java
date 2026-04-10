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
public interface AllDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.AllDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$AllDocument;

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
        public static AllDocument newInstance() {
            return (AllDocument) XmlBeans.getContextTypeLoader().newInstance(AllDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AllDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static AllDocument parse(String str) throws XmlException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(str, AllDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AllDocument newInstance(XmlOptions xmlOptions) {
            return (AllDocument) XmlBeans.getContextTypeLoader().newInstance(AllDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AllDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AllDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(str, AllDocument.type, xmlOptions);
        }

        public static AllDocument parse(File file) throws XmlException, IOException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(file, AllDocument.type, (XmlOptions) null);
        }

        public static AllDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(file, AllDocument.type, xmlOptions);
        }

        public static AllDocument parse(URL url) throws XmlException, IOException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(url, AllDocument.type, (XmlOptions) null);
        }

        public static AllDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(url, AllDocument.type, xmlOptions);
        }

        public static AllDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(inputStream, AllDocument.type, (XmlOptions) null);
        }

        public static AllDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(inputStream, AllDocument.type, xmlOptions);
        }

        public static AllDocument parse(Reader reader) throws XmlException, IOException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(reader, AllDocument.type, (XmlOptions) null);
        }

        public static AllDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(reader, AllDocument.type, xmlOptions);
        }

        public static AllDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AllDocument.type, (XmlOptions) null);
        }

        public static AllDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AllDocument.type, xmlOptions);
        }

        public static AllDocument parse(Node node) throws XmlException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(node, AllDocument.type, (XmlOptions) null);
        }

        public static AllDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(node, AllDocument.type, xmlOptions);
        }

        public static AllDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AllDocument.type, (XmlOptions) null);
        }

        public static AllDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (AllDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AllDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AllDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.AllDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AllDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "all7214doctype");
    }

    All addNewAll();

    All getAll();

    void setAll(All all);
}
