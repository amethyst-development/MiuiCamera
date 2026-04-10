package org.apache.xmlbeans.impl.xb.xsdschema;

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
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface GroupRef extends RealGroup {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.GroupRef$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$GroupRef;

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
        public static GroupRef newInstance() {
            return (GroupRef) XmlBeans.getContextTypeLoader().newInstance(GroupRef.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, GroupRef.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static GroupRef parse(String str) throws XmlException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(str, GroupRef.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static GroupRef newInstance(XmlOptions xmlOptions) {
            return (GroupRef) XmlBeans.getContextTypeLoader().newInstance(GroupRef.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, GroupRef.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static GroupRef parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(str, GroupRef.type, xmlOptions);
        }

        public static GroupRef parse(File file) throws XmlException, IOException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(file, GroupRef.type, (XmlOptions) null);
        }

        public static GroupRef parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(file, GroupRef.type, xmlOptions);
        }

        public static GroupRef parse(URL url) throws XmlException, IOException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(url, GroupRef.type, (XmlOptions) null);
        }

        public static GroupRef parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(url, GroupRef.type, xmlOptions);
        }

        public static GroupRef parse(InputStream inputStream) throws XmlException, IOException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(inputStream, GroupRef.type, (XmlOptions) null);
        }

        public static GroupRef parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(inputStream, GroupRef.type, xmlOptions);
        }

        public static GroupRef parse(Reader reader) throws XmlException, IOException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(reader, GroupRef.type, (XmlOptions) null);
        }

        public static GroupRef parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(reader, GroupRef.type, xmlOptions);
        }

        public static GroupRef parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, GroupRef.type, (XmlOptions) null);
        }

        public static GroupRef parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, GroupRef.type, xmlOptions);
        }

        public static GroupRef parse(Node node) throws XmlException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(node, GroupRef.type, (XmlOptions) null);
        }

        public static GroupRef parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(node, GroupRef.type, xmlOptions);
        }

        public static GroupRef parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(xMLInputStream, GroupRef.type, (XmlOptions) null);
        }

        public static GroupRef parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (GroupRef) XmlBeans.getContextTypeLoader().parse(xMLInputStream, GroupRef.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$GroupRef;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.GroupRef");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$GroupRef = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "groupref303ftype");
    }

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    QName getRef();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    boolean isSetRef();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void setRef(QName qName);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void unsetRef();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    XmlQName xgetRef();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void xsetRef(XmlQName xmlQName);
}
