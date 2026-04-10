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
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface LocalElement extends Element {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.LocalElement$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$LocalElement;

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
        public static LocalElement newInstance() {
            return (LocalElement) XmlBeans.getContextTypeLoader().newInstance(LocalElement.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, LocalElement.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static LocalElement parse(String str) throws XmlException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(str, LocalElement.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static LocalElement newInstance(XmlOptions xmlOptions) {
            return (LocalElement) XmlBeans.getContextTypeLoader().newInstance(LocalElement.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, LocalElement.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static LocalElement parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(str, LocalElement.type, xmlOptions);
        }

        public static LocalElement parse(File file) throws XmlException, IOException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(file, LocalElement.type, (XmlOptions) null);
        }

        public static LocalElement parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(file, LocalElement.type, xmlOptions);
        }

        public static LocalElement parse(URL url) throws XmlException, IOException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(url, LocalElement.type, (XmlOptions) null);
        }

        public static LocalElement parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(url, LocalElement.type, xmlOptions);
        }

        public static LocalElement parse(InputStream inputStream) throws XmlException, IOException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(inputStream, LocalElement.type, (XmlOptions) null);
        }

        public static LocalElement parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(inputStream, LocalElement.type, xmlOptions);
        }

        public static LocalElement parse(Reader reader) throws XmlException, IOException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(reader, LocalElement.type, (XmlOptions) null);
        }

        public static LocalElement parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(reader, LocalElement.type, xmlOptions);
        }

        public static LocalElement parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, LocalElement.type, (XmlOptions) null);
        }

        public static LocalElement parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, LocalElement.type, xmlOptions);
        }

        public static LocalElement parse(Node node) throws XmlException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(node, LocalElement.type, (XmlOptions) null);
        }

        public static LocalElement parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(node, LocalElement.type, xmlOptions);
        }

        public static LocalElement parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(xMLInputStream, LocalElement.type, (XmlOptions) null);
        }

        public static LocalElement parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (LocalElement) XmlBeans.getContextTypeLoader().parse(xMLInputStream, LocalElement.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$LocalElement;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.LocalElement");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$LocalElement = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "localelement2ce2type");
    }
}
