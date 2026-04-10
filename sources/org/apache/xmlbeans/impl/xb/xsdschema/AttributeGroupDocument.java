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
public interface AttributeGroupDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroupDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeGroupDocument;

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
        public static AttributeGroupDocument newInstance() {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().newInstance(AttributeGroupDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AttributeGroupDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static AttributeGroupDocument parse(String str) throws XmlException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(str, AttributeGroupDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AttributeGroupDocument newInstance(XmlOptions xmlOptions) {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().newInstance(AttributeGroupDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AttributeGroupDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AttributeGroupDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(str, AttributeGroupDocument.type, xmlOptions);
        }

        public static AttributeGroupDocument parse(File file) throws XmlException, IOException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(file, AttributeGroupDocument.type, (XmlOptions) null);
        }

        public static AttributeGroupDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(file, AttributeGroupDocument.type, xmlOptions);
        }

        public static AttributeGroupDocument parse(URL url) throws XmlException, IOException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(url, AttributeGroupDocument.type, (XmlOptions) null);
        }

        public static AttributeGroupDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(url, AttributeGroupDocument.type, xmlOptions);
        }

        public static AttributeGroupDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(inputStream, AttributeGroupDocument.type, (XmlOptions) null);
        }

        public static AttributeGroupDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(inputStream, AttributeGroupDocument.type, xmlOptions);
        }

        public static AttributeGroupDocument parse(Reader reader) throws XmlException, IOException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(reader, AttributeGroupDocument.type, (XmlOptions) null);
        }

        public static AttributeGroupDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(reader, AttributeGroupDocument.type, xmlOptions);
        }

        public static AttributeGroupDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AttributeGroupDocument.type, (XmlOptions) null);
        }

        public static AttributeGroupDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AttributeGroupDocument.type, xmlOptions);
        }

        public static AttributeGroupDocument parse(Node node) throws XmlException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(node, AttributeGroupDocument.type, (XmlOptions) null);
        }

        public static AttributeGroupDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(node, AttributeGroupDocument.type, xmlOptions);
        }

        public static AttributeGroupDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AttributeGroupDocument.type, (XmlOptions) null);
        }

        public static AttributeGroupDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (AttributeGroupDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AttributeGroupDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeGroupDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroupDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeGroupDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "attributegroup4520doctype");
    }

    NamedAttributeGroup addNewAttributeGroup();

    NamedAttributeGroup getAttributeGroup();

    void setAttributeGroup(NamedAttributeGroup namedAttributeGroup);
}
