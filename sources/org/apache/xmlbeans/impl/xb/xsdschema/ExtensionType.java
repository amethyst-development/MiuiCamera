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
public interface ExtensionType extends Annotated {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.ExtensionType$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ExtensionType;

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
        public static ExtensionType newInstance() {
            return (ExtensionType) XmlBeans.getContextTypeLoader().newInstance(ExtensionType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ExtensionType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ExtensionType parse(String str) throws XmlException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(str, ExtensionType.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ExtensionType newInstance(XmlOptions xmlOptions) {
            return (ExtensionType) XmlBeans.getContextTypeLoader().newInstance(ExtensionType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ExtensionType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ExtensionType parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(str, ExtensionType.type, xmlOptions);
        }

        public static ExtensionType parse(File file) throws XmlException, IOException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(file, ExtensionType.type, (XmlOptions) null);
        }

        public static ExtensionType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(file, ExtensionType.type, xmlOptions);
        }

        public static ExtensionType parse(URL url) throws XmlException, IOException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(url, ExtensionType.type, (XmlOptions) null);
        }

        public static ExtensionType parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(url, ExtensionType.type, xmlOptions);
        }

        public static ExtensionType parse(InputStream inputStream) throws XmlException, IOException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(inputStream, ExtensionType.type, (XmlOptions) null);
        }

        public static ExtensionType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(inputStream, ExtensionType.type, xmlOptions);
        }

        public static ExtensionType parse(Reader reader) throws XmlException, IOException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(reader, ExtensionType.type, (XmlOptions) null);
        }

        public static ExtensionType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(reader, ExtensionType.type, xmlOptions);
        }

        public static ExtensionType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ExtensionType.type, (XmlOptions) null);
        }

        public static ExtensionType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ExtensionType.type, xmlOptions);
        }

        public static ExtensionType parse(Node node) throws XmlException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(node, ExtensionType.type, (XmlOptions) null);
        }

        public static ExtensionType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(node, ExtensionType.type, xmlOptions);
        }

        public static ExtensionType parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ExtensionType.type, (XmlOptions) null);
        }

        public static ExtensionType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ExtensionType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ExtensionType.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ExtensionType;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ExtensionType");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ExtensionType = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "extensiontypeed4ctype");
    }

    All addNewAll();

    Wildcard addNewAnyAttribute();

    Attribute addNewAttribute();

    AttributeGroupRef addNewAttributeGroup();

    ExplicitGroup addNewChoice();

    GroupRef addNewGroup();

    ExplicitGroup addNewSequence();

    All getAll();

    Wildcard getAnyAttribute();

    Attribute getAttributeArray(int i10);

    Attribute[] getAttributeArray();

    AttributeGroupRef getAttributeGroupArray(int i10);

    AttributeGroupRef[] getAttributeGroupArray();

    QName getBase();

    ExplicitGroup getChoice();

    GroupRef getGroup();

    ExplicitGroup getSequence();

    Attribute insertNewAttribute(int i10);

    AttributeGroupRef insertNewAttributeGroup(int i10);

    boolean isSetAll();

    boolean isSetAnyAttribute();

    boolean isSetChoice();

    boolean isSetGroup();

    boolean isSetSequence();

    void removeAttribute(int i10);

    void removeAttributeGroup(int i10);

    void setAll(All all);

    void setAnyAttribute(Wildcard wildcard);

    void setAttributeArray(int i10, Attribute attribute);

    void setAttributeArray(Attribute[] attributeArr);

    void setAttributeGroupArray(int i10, AttributeGroupRef attributeGroupRef);

    void setAttributeGroupArray(AttributeGroupRef[] attributeGroupRefArr);

    void setBase(QName qName);

    void setChoice(ExplicitGroup explicitGroup);

    void setGroup(GroupRef groupRef);

    void setSequence(ExplicitGroup explicitGroup);

    int sizeOfAttributeArray();

    int sizeOfAttributeGroupArray();

    void unsetAll();

    void unsetAnyAttribute();

    void unsetChoice();

    void unsetGroup();

    void unsetSequence();

    XmlQName xgetBase();

    void xsetBase(XmlQName xmlQName);
}
