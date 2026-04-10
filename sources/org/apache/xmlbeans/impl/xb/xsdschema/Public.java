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
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface Public extends XmlToken {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.Public$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$Public;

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
        public static Public newInstance() {
            return (Public) XmlBeans.getContextTypeLoader().newInstance(Public.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Public.type, null);
        }

        public static Public newValue(Object obj) {
            return (Public) Public.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Public parse(String str) throws XmlException {
            return (Public) XmlBeans.getContextTypeLoader().parse(str, Public.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Public newInstance(XmlOptions xmlOptions) {
            return (Public) XmlBeans.getContextTypeLoader().newInstance(Public.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Public.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Public parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (Public) XmlBeans.getContextTypeLoader().parse(str, Public.type, xmlOptions);
        }

        public static Public parse(File file) throws XmlException, IOException {
            return (Public) XmlBeans.getContextTypeLoader().parse(file, Public.type, (XmlOptions) null);
        }

        public static Public parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Public) XmlBeans.getContextTypeLoader().parse(file, Public.type, xmlOptions);
        }

        public static Public parse(URL url) throws XmlException, IOException {
            return (Public) XmlBeans.getContextTypeLoader().parse(url, Public.type, (XmlOptions) null);
        }

        public static Public parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Public) XmlBeans.getContextTypeLoader().parse(url, Public.type, xmlOptions);
        }

        public static Public parse(InputStream inputStream) throws XmlException, IOException {
            return (Public) XmlBeans.getContextTypeLoader().parse(inputStream, Public.type, (XmlOptions) null);
        }

        public static Public parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Public) XmlBeans.getContextTypeLoader().parse(inputStream, Public.type, xmlOptions);
        }

        public static Public parse(Reader reader) throws XmlException, IOException {
            return (Public) XmlBeans.getContextTypeLoader().parse(reader, Public.type, (XmlOptions) null);
        }

        public static Public parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Public) XmlBeans.getContextTypeLoader().parse(reader, Public.type, xmlOptions);
        }

        public static Public parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (Public) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Public.type, (XmlOptions) null);
        }

        public static Public parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (Public) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Public.type, xmlOptions);
        }

        public static Public parse(Node node) throws XmlException {
            return (Public) XmlBeans.getContextTypeLoader().parse(node, Public.type, (XmlOptions) null);
        }

        public static Public parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (Public) XmlBeans.getContextTypeLoader().parse(node, Public.type, xmlOptions);
        }

        public static Public parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (Public) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Public.type, (XmlOptions) null);
        }

        public static Public parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (Public) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Public.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Public;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.Public");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Public = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "publicf3catype");
    }
}
