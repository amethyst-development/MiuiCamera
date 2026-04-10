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
public interface LocalSimpleType extends SimpleType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.LocalSimpleType$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$LocalSimpleType;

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
        public static LocalSimpleType newInstance() {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().newInstance(LocalSimpleType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, LocalSimpleType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static LocalSimpleType parse(String str) throws XmlException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(str, LocalSimpleType.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static LocalSimpleType newInstance(XmlOptions xmlOptions) {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().newInstance(LocalSimpleType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, LocalSimpleType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static LocalSimpleType parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(str, LocalSimpleType.type, xmlOptions);
        }

        public static LocalSimpleType parse(File file) throws XmlException, IOException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(file, LocalSimpleType.type, (XmlOptions) null);
        }

        public static LocalSimpleType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(file, LocalSimpleType.type, xmlOptions);
        }

        public static LocalSimpleType parse(URL url) throws XmlException, IOException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(url, LocalSimpleType.type, (XmlOptions) null);
        }

        public static LocalSimpleType parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(url, LocalSimpleType.type, xmlOptions);
        }

        public static LocalSimpleType parse(InputStream inputStream) throws XmlException, IOException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(inputStream, LocalSimpleType.type, (XmlOptions) null);
        }

        public static LocalSimpleType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(inputStream, LocalSimpleType.type, xmlOptions);
        }

        public static LocalSimpleType parse(Reader reader) throws XmlException, IOException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(reader, LocalSimpleType.type, (XmlOptions) null);
        }

        public static LocalSimpleType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(reader, LocalSimpleType.type, xmlOptions);
        }

        public static LocalSimpleType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, LocalSimpleType.type, (XmlOptions) null);
        }

        public static LocalSimpleType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, LocalSimpleType.type, xmlOptions);
        }

        public static LocalSimpleType parse(Node node) throws XmlException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(node, LocalSimpleType.type, (XmlOptions) null);
        }

        public static LocalSimpleType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(node, LocalSimpleType.type, xmlOptions);
        }

        public static LocalSimpleType parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, LocalSimpleType.type, (XmlOptions) null);
        }

        public static LocalSimpleType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (LocalSimpleType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, LocalSimpleType.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$LocalSimpleType;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.LocalSimpleType");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$LocalSimpleType = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "localsimpletype410etype");
    }
}
