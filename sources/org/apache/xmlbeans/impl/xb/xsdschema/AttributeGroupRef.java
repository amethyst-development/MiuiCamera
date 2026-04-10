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
public interface AttributeGroupRef extends AttributeGroup {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroupRef$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeGroupRef;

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
        public static AttributeGroupRef newInstance() {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().newInstance(AttributeGroupRef.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AttributeGroupRef.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static AttributeGroupRef parse(String str) throws XmlException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(str, AttributeGroupRef.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AttributeGroupRef newInstance(XmlOptions xmlOptions) {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().newInstance(AttributeGroupRef.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AttributeGroupRef.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AttributeGroupRef parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(str, AttributeGroupRef.type, xmlOptions);
        }

        public static AttributeGroupRef parse(File file) throws XmlException, IOException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(file, AttributeGroupRef.type, (XmlOptions) null);
        }

        public static AttributeGroupRef parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(file, AttributeGroupRef.type, xmlOptions);
        }

        public static AttributeGroupRef parse(URL url) throws XmlException, IOException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(url, AttributeGroupRef.type, (XmlOptions) null);
        }

        public static AttributeGroupRef parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(url, AttributeGroupRef.type, xmlOptions);
        }

        public static AttributeGroupRef parse(InputStream inputStream) throws XmlException, IOException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(inputStream, AttributeGroupRef.type, (XmlOptions) null);
        }

        public static AttributeGroupRef parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(inputStream, AttributeGroupRef.type, xmlOptions);
        }

        public static AttributeGroupRef parse(Reader reader) throws XmlException, IOException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(reader, AttributeGroupRef.type, (XmlOptions) null);
        }

        public static AttributeGroupRef parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(reader, AttributeGroupRef.type, xmlOptions);
        }

        public static AttributeGroupRef parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AttributeGroupRef.type, (XmlOptions) null);
        }

        public static AttributeGroupRef parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AttributeGroupRef.type, xmlOptions);
        }

        public static AttributeGroupRef parse(Node node) throws XmlException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(node, AttributeGroupRef.type, (XmlOptions) null);
        }

        public static AttributeGroupRef parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(node, AttributeGroupRef.type, xmlOptions);
        }

        public static AttributeGroupRef parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AttributeGroupRef.type, (XmlOptions) null);
        }

        public static AttributeGroupRef parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (AttributeGroupRef) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AttributeGroupRef.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeGroupRef;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroupRef");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeGroupRef = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "attributegroupref8375type");
    }

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroup
    QName getRef();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroup
    boolean isSetRef();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroup
    void setRef(QName qName);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroup
    void unsetRef();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroup
    XmlQName xgetRef();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroup
    void xsetRef(XmlQName xmlQName);
}
