package org.apache.xmlbeans.impl.xb.xmlconfig;

import A.C0542c0;
import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface Qnameconfig extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xmlconfig.Qnameconfig$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$Qnameconfig;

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
        public static Qnameconfig newInstance() {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().newInstance(Qnameconfig.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Qnameconfig.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Qnameconfig parse(String str) throws XmlException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(str, Qnameconfig.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Qnameconfig newInstance(XmlOptions xmlOptions) {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().newInstance(Qnameconfig.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Qnameconfig.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Qnameconfig parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(str, Qnameconfig.type, xmlOptions);
        }

        public static Qnameconfig parse(File file) throws XmlException, IOException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(file, Qnameconfig.type, (XmlOptions) null);
        }

        public static Qnameconfig parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(file, Qnameconfig.type, xmlOptions);
        }

        public static Qnameconfig parse(URL url) throws XmlException, IOException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(url, Qnameconfig.type, (XmlOptions) null);
        }

        public static Qnameconfig parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(url, Qnameconfig.type, xmlOptions);
        }

        public static Qnameconfig parse(InputStream inputStream) throws XmlException, IOException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(inputStream, Qnameconfig.type, (XmlOptions) null);
        }

        public static Qnameconfig parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(inputStream, Qnameconfig.type, xmlOptions);
        }

        public static Qnameconfig parse(Reader reader) throws XmlException, IOException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(reader, Qnameconfig.type, (XmlOptions) null);
        }

        public static Qnameconfig parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(reader, Qnameconfig.type, xmlOptions);
        }

        public static Qnameconfig parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Qnameconfig.type, (XmlOptions) null);
        }

        public static Qnameconfig parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Qnameconfig.type, xmlOptions);
        }

        public static Qnameconfig parse(Node node) throws XmlException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(node, Qnameconfig.type, (XmlOptions) null);
        }

        public static Qnameconfig parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(node, Qnameconfig.type, xmlOptions);
        }

        public static Qnameconfig parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Qnameconfig.type, (XmlOptions) null);
        }

        public static Qnameconfig parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (Qnameconfig) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Qnameconfig.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$Qnameconfig;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.Qnameconfig");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$Qnameconfig = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "qnameconfig463ftype");
    }

    String getJavaname();

    QName getName();

    boolean isSetJavaname();

    boolean isSetName();

    void setJavaname(String str);

    void setName(QName qName);

    void unsetJavaname();

    void unsetName();

    XmlString xgetJavaname();

    XmlQName xgetName();

    void xsetJavaname(XmlString xmlString);

    void xsetName(XmlQName xmlQName);
}
