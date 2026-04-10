package org.apache.xmlbeans.impl.xb.xmlconfig;

import A.C0542c0;
import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface Nsconfig extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xmlconfig.Nsconfig$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$Nsconfig;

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
        public static Nsconfig newInstance() {
            return (Nsconfig) XmlBeans.getContextTypeLoader().newInstance(Nsconfig.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Nsconfig.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Nsconfig parse(String str) throws XmlException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(str, Nsconfig.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Nsconfig newInstance(XmlOptions xmlOptions) {
            return (Nsconfig) XmlBeans.getContextTypeLoader().newInstance(Nsconfig.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Nsconfig.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Nsconfig parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(str, Nsconfig.type, xmlOptions);
        }

        public static Nsconfig parse(File file) throws XmlException, IOException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(file, Nsconfig.type, (XmlOptions) null);
        }

        public static Nsconfig parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(file, Nsconfig.type, xmlOptions);
        }

        public static Nsconfig parse(URL url) throws XmlException, IOException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(url, Nsconfig.type, (XmlOptions) null);
        }

        public static Nsconfig parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(url, Nsconfig.type, xmlOptions);
        }

        public static Nsconfig parse(InputStream inputStream) throws XmlException, IOException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(inputStream, Nsconfig.type, (XmlOptions) null);
        }

        public static Nsconfig parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(inputStream, Nsconfig.type, xmlOptions);
        }

        public static Nsconfig parse(Reader reader) throws XmlException, IOException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(reader, Nsconfig.type, (XmlOptions) null);
        }

        public static Nsconfig parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(reader, Nsconfig.type, xmlOptions);
        }

        public static Nsconfig parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Nsconfig.type, (XmlOptions) null);
        }

        public static Nsconfig parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Nsconfig.type, xmlOptions);
        }

        public static Nsconfig parse(Node node) throws XmlException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(node, Nsconfig.type, (XmlOptions) null);
        }

        public static Nsconfig parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(node, Nsconfig.type, xmlOptions);
        }

        public static Nsconfig parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Nsconfig.type, (XmlOptions) null);
        }

        public static Nsconfig parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (Nsconfig) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Nsconfig.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$Nsconfig;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.Nsconfig");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$Nsconfig = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "nsconfigaebatype");
    }

    String getPackage();

    String getPrefix();

    String getSuffix();

    Object getUri();

    List getUriprefix();

    boolean isSetPackage();

    boolean isSetPrefix();

    boolean isSetSuffix();

    boolean isSetUri();

    boolean isSetUriprefix();

    void setPackage(String str);

    void setPrefix(String str);

    void setSuffix(String str);

    void setUri(Object obj);

    void setUriprefix(List list);

    void unsetPackage();

    void unsetPrefix();

    void unsetSuffix();

    void unsetUri();

    void unsetUriprefix();

    XmlString xgetPackage();

    XmlString xgetPrefix();

    XmlString xgetSuffix();

    NamespaceList xgetUri();

    NamespacePrefixList xgetUriprefix();

    void xsetPackage(XmlString xmlString);

    void xsetPrefix(XmlString xmlString);

    void xsetSuffix(XmlString xmlString);

    void xsetUri(NamespaceList namespaceList);

    void xsetUriprefix(NamespacePrefixList namespacePrefixList);
}
