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
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface NamespacePrefixList extends XmlAnySimpleType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xmlconfig.NamespacePrefixList$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xmlconfig$NamespacePrefixList;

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
        public static NamespacePrefixList newInstance() {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().newInstance(NamespacePrefixList.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, NamespacePrefixList.type, null);
        }

        public static NamespacePrefixList newValue(Object obj) {
            return (NamespacePrefixList) NamespacePrefixList.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static NamespacePrefixList parse(String str) throws XmlException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(str, NamespacePrefixList.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static NamespacePrefixList newInstance(XmlOptions xmlOptions) {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().newInstance(NamespacePrefixList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, NamespacePrefixList.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static NamespacePrefixList parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(str, NamespacePrefixList.type, xmlOptions);
        }

        public static NamespacePrefixList parse(File file) throws XmlException, IOException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(file, NamespacePrefixList.type, (XmlOptions) null);
        }

        public static NamespacePrefixList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(file, NamespacePrefixList.type, xmlOptions);
        }

        public static NamespacePrefixList parse(URL url) throws XmlException, IOException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(url, NamespacePrefixList.type, (XmlOptions) null);
        }

        public static NamespacePrefixList parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(url, NamespacePrefixList.type, xmlOptions);
        }

        public static NamespacePrefixList parse(InputStream inputStream) throws XmlException, IOException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(inputStream, NamespacePrefixList.type, (XmlOptions) null);
        }

        public static NamespacePrefixList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(inputStream, NamespacePrefixList.type, xmlOptions);
        }

        public static NamespacePrefixList parse(Reader reader) throws XmlException, IOException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(reader, NamespacePrefixList.type, (XmlOptions) null);
        }

        public static NamespacePrefixList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(reader, NamespacePrefixList.type, xmlOptions);
        }

        public static NamespacePrefixList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, NamespacePrefixList.type, (XmlOptions) null);
        }

        public static NamespacePrefixList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, NamespacePrefixList.type, xmlOptions);
        }

        public static NamespacePrefixList parse(Node node) throws XmlException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(node, NamespacePrefixList.type, (XmlOptions) null);
        }

        public static NamespacePrefixList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(node, NamespacePrefixList.type, xmlOptions);
        }

        public static NamespacePrefixList parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, NamespacePrefixList.type, (XmlOptions) null);
        }

        public static NamespacePrefixList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (NamespacePrefixList) XmlBeans.getContextTypeLoader().parse(xMLInputStream, NamespacePrefixList.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$NamespacePrefixList;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xmlconfig.NamespacePrefixList");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xmlconfig$NamespacePrefixList = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLCONFIG", "namespaceprefixlistec0ctype");
    }

    List getListValue();

    List listValue();

    void set(List list);

    void setListValue(List list);

    List xgetListValue();

    List xlistValue();
}
