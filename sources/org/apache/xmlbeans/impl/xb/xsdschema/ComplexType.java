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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlNCName;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.xb.xsdschema.ComplexContentDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleContentDocument;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface ComplexType extends Annotated {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.ComplexType$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexType;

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
        public static ComplexType newInstance() {
            return (ComplexType) XmlBeans.getContextTypeLoader().newInstance(ComplexType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ComplexType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ComplexType parse(String str) throws XmlException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(str, ComplexType.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ComplexType newInstance(XmlOptions xmlOptions) {
            return (ComplexType) XmlBeans.getContextTypeLoader().newInstance(ComplexType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ComplexType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ComplexType parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(str, ComplexType.type, xmlOptions);
        }

        public static ComplexType parse(File file) throws XmlException, IOException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(file, ComplexType.type, (XmlOptions) null);
        }

        public static ComplexType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(file, ComplexType.type, xmlOptions);
        }

        public static ComplexType parse(URL url) throws XmlException, IOException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(url, ComplexType.type, (XmlOptions) null);
        }

        public static ComplexType parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(url, ComplexType.type, xmlOptions);
        }

        public static ComplexType parse(InputStream inputStream) throws XmlException, IOException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(inputStream, ComplexType.type, (XmlOptions) null);
        }

        public static ComplexType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(inputStream, ComplexType.type, xmlOptions);
        }

        public static ComplexType parse(Reader reader) throws XmlException, IOException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(reader, ComplexType.type, (XmlOptions) null);
        }

        public static ComplexType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(reader, ComplexType.type, xmlOptions);
        }

        public static ComplexType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ComplexType.type, (XmlOptions) null);
        }

        public static ComplexType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ComplexType.type, xmlOptions);
        }

        public static ComplexType parse(Node node) throws XmlException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(node, ComplexType.type, (XmlOptions) null);
        }

        public static ComplexType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(node, ComplexType.type, xmlOptions);
        }

        public static ComplexType parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ComplexType.type, (XmlOptions) null);
        }

        public static ComplexType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ComplexType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ComplexType.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexType;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ComplexType");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexType = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "complextype5dbbtype");
    }

    All addNewAll();

    Wildcard addNewAnyAttribute();

    Attribute addNewAttribute();

    AttributeGroupRef addNewAttributeGroup();

    ExplicitGroup addNewChoice();

    ComplexContentDocument.ComplexContent addNewComplexContent();

    GroupRef addNewGroup();

    ExplicitGroup addNewSequence();

    SimpleContentDocument.SimpleContent addNewSimpleContent();

    boolean getAbstract();

    All getAll();

    Wildcard getAnyAttribute();

    Attribute getAttributeArray(int i10);

    Attribute[] getAttributeArray();

    AttributeGroupRef getAttributeGroupArray(int i10);

    AttributeGroupRef[] getAttributeGroupArray();

    Object getBlock();

    ExplicitGroup getChoice();

    ComplexContentDocument.ComplexContent getComplexContent();

    Object getFinal();

    GroupRef getGroup();

    boolean getMixed();

    String getName();

    ExplicitGroup getSequence();

    SimpleContentDocument.SimpleContent getSimpleContent();

    Attribute insertNewAttribute(int i10);

    AttributeGroupRef insertNewAttributeGroup(int i10);

    boolean isSetAbstract();

    boolean isSetAll();

    boolean isSetAnyAttribute();

    boolean isSetBlock();

    boolean isSetChoice();

    boolean isSetComplexContent();

    boolean isSetFinal();

    boolean isSetGroup();

    boolean isSetMixed();

    boolean isSetName();

    boolean isSetSequence();

    boolean isSetSimpleContent();

    void removeAttribute(int i10);

    void removeAttributeGroup(int i10);

    void setAbstract(boolean z4);

    void setAll(All all);

    void setAnyAttribute(Wildcard wildcard);

    void setAttributeArray(int i10, Attribute attribute);

    void setAttributeArray(Attribute[] attributeArr);

    void setAttributeGroupArray(int i10, AttributeGroupRef attributeGroupRef);

    void setAttributeGroupArray(AttributeGroupRef[] attributeGroupRefArr);

    void setBlock(Object obj);

    void setChoice(ExplicitGroup explicitGroup);

    void setComplexContent(ComplexContentDocument.ComplexContent complexContent);

    void setFinal(Object obj);

    void setGroup(GroupRef groupRef);

    void setMixed(boolean z4);

    void setName(String str);

    void setSequence(ExplicitGroup explicitGroup);

    void setSimpleContent(SimpleContentDocument.SimpleContent simpleContent);

    int sizeOfAttributeArray();

    int sizeOfAttributeGroupArray();

    void unsetAbstract();

    void unsetAll();

    void unsetAnyAttribute();

    void unsetBlock();

    void unsetChoice();

    void unsetComplexContent();

    void unsetFinal();

    void unsetGroup();

    void unsetMixed();

    void unsetName();

    void unsetSequence();

    void unsetSimpleContent();

    XmlBoolean xgetAbstract();

    DerivationSet xgetBlock();

    DerivationSet xgetFinal();

    XmlBoolean xgetMixed();

    XmlNCName xgetName();

    void xsetAbstract(XmlBoolean xmlBoolean);

    void xsetBlock(DerivationSet derivationSet);

    void xsetFinal(DerivationSet derivationSet);

    void xsetMixed(XmlBoolean xmlBoolean);

    void xsetName(XmlNCName xmlNCName);
}
