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
public interface OpenAttrs extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.OpenAttrs$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$OpenAttrs;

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
        public static OpenAttrs newInstance() {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().newInstance(OpenAttrs.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, OpenAttrs.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static OpenAttrs parse(String str) throws XmlException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(str, OpenAttrs.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static OpenAttrs newInstance(XmlOptions xmlOptions) {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().newInstance(OpenAttrs.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, OpenAttrs.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static OpenAttrs parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(str, OpenAttrs.type, xmlOptions);
        }

        public static OpenAttrs parse(File file) throws XmlException, IOException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(file, OpenAttrs.type, (XmlOptions) null);
        }

        public static OpenAttrs parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(file, OpenAttrs.type, xmlOptions);
        }

        public static OpenAttrs parse(URL url) throws XmlException, IOException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(url, OpenAttrs.type, (XmlOptions) null);
        }

        public static OpenAttrs parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(url, OpenAttrs.type, xmlOptions);
        }

        public static OpenAttrs parse(InputStream inputStream) throws XmlException, IOException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(inputStream, OpenAttrs.type, (XmlOptions) null);
        }

        public static OpenAttrs parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(inputStream, OpenAttrs.type, xmlOptions);
        }

        public static OpenAttrs parse(Reader reader) throws XmlException, IOException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(reader, OpenAttrs.type, (XmlOptions) null);
        }

        public static OpenAttrs parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(reader, OpenAttrs.type, xmlOptions);
        }

        public static OpenAttrs parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, OpenAttrs.type, (XmlOptions) null);
        }

        public static OpenAttrs parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, OpenAttrs.type, xmlOptions);
        }

        public static OpenAttrs parse(Node node) throws XmlException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(node, OpenAttrs.type, (XmlOptions) null);
        }

        public static OpenAttrs parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(node, OpenAttrs.type, xmlOptions);
        }

        public static OpenAttrs parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(xMLInputStream, OpenAttrs.type, (XmlOptions) null);
        }

        public static OpenAttrs parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (OpenAttrs) XmlBeans.getContextTypeLoader().parse(xMLInputStream, OpenAttrs.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$OpenAttrs;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.OpenAttrs");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$OpenAttrs = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "openattrs2d4dtype");
    }
}
