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
import org.apache.xmlbeans.XmlNCName;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface AttributeGroup extends Annotated {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroup$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeGroup;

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
        public static AttributeGroup newInstance() {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().newInstance(AttributeGroup.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AttributeGroup.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static AttributeGroup parse(String str) throws XmlException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(str, AttributeGroup.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AttributeGroup newInstance(XmlOptions xmlOptions) {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().newInstance(AttributeGroup.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AttributeGroup.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AttributeGroup parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(str, AttributeGroup.type, xmlOptions);
        }

        public static AttributeGroup parse(File file) throws XmlException, IOException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(file, AttributeGroup.type, (XmlOptions) null);
        }

        public static AttributeGroup parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(file, AttributeGroup.type, xmlOptions);
        }

        public static AttributeGroup parse(URL url) throws XmlException, IOException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(url, AttributeGroup.type, (XmlOptions) null);
        }

        public static AttributeGroup parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(url, AttributeGroup.type, xmlOptions);
        }

        public static AttributeGroup parse(InputStream inputStream) throws XmlException, IOException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(inputStream, AttributeGroup.type, (XmlOptions) null);
        }

        public static AttributeGroup parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(inputStream, AttributeGroup.type, xmlOptions);
        }

        public static AttributeGroup parse(Reader reader) throws XmlException, IOException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(reader, AttributeGroup.type, (XmlOptions) null);
        }

        public static AttributeGroup parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(reader, AttributeGroup.type, xmlOptions);
        }

        public static AttributeGroup parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AttributeGroup.type, (XmlOptions) null);
        }

        public static AttributeGroup parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AttributeGroup.type, xmlOptions);
        }

        public static AttributeGroup parse(Node node) throws XmlException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(node, AttributeGroup.type, (XmlOptions) null);
        }

        public static AttributeGroup parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(node, AttributeGroup.type, xmlOptions);
        }

        public static AttributeGroup parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AttributeGroup.type, (XmlOptions) null);
        }

        public static AttributeGroup parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (AttributeGroup) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AttributeGroup.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeGroup;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroup");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeGroup = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "attributegroupe530type");
    }

    Wildcard addNewAnyAttribute();

    Attribute addNewAttribute();

    AttributeGroupRef addNewAttributeGroup();

    Wildcard getAnyAttribute();

    Attribute getAttributeArray(int i10);

    Attribute[] getAttributeArray();

    AttributeGroupRef getAttributeGroupArray(int i10);

    AttributeGroupRef[] getAttributeGroupArray();

    String getName();

    QName getRef();

    Attribute insertNewAttribute(int i10);

    AttributeGroupRef insertNewAttributeGroup(int i10);

    boolean isSetAnyAttribute();

    boolean isSetName();

    boolean isSetRef();

    void removeAttribute(int i10);

    void removeAttributeGroup(int i10);

    void setAnyAttribute(Wildcard wildcard);

    void setAttributeArray(int i10, Attribute attribute);

    void setAttributeArray(Attribute[] attributeArr);

    void setAttributeGroupArray(int i10, AttributeGroupRef attributeGroupRef);

    void setAttributeGroupArray(AttributeGroupRef[] attributeGroupRefArr);

    void setName(String str);

    void setRef(QName qName);

    int sizeOfAttributeArray();

    int sizeOfAttributeGroupArray();

    void unsetAnyAttribute();

    void unsetName();

    void unsetRef();

    XmlNCName xgetName();

    XmlQName xgetRef();

    void xsetName(XmlNCName xmlNCName);

    void xsetRef(XmlQName xmlQName);
}
