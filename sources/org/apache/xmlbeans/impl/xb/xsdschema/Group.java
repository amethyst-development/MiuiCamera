package org.apache.xmlbeans.impl.xb.xsdschema;

import A.C0542c0;
import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigInteger;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlNCName;
import org.apache.xmlbeans.XmlNonNegativeInteger;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface Group extends Annotated {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.Group$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$Group;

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
        public static Group newInstance() {
            return (Group) XmlBeans.getContextTypeLoader().newInstance(Group.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Group.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Group parse(String str) throws XmlException {
            return (Group) XmlBeans.getContextTypeLoader().parse(str, Group.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Group newInstance(XmlOptions xmlOptions) {
            return (Group) XmlBeans.getContextTypeLoader().newInstance(Group.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Group.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Group parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (Group) XmlBeans.getContextTypeLoader().parse(str, Group.type, xmlOptions);
        }

        public static Group parse(File file) throws XmlException, IOException {
            return (Group) XmlBeans.getContextTypeLoader().parse(file, Group.type, (XmlOptions) null);
        }

        public static Group parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Group) XmlBeans.getContextTypeLoader().parse(file, Group.type, xmlOptions);
        }

        public static Group parse(URL url) throws XmlException, IOException {
            return (Group) XmlBeans.getContextTypeLoader().parse(url, Group.type, (XmlOptions) null);
        }

        public static Group parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Group) XmlBeans.getContextTypeLoader().parse(url, Group.type, xmlOptions);
        }

        public static Group parse(InputStream inputStream) throws XmlException, IOException {
            return (Group) XmlBeans.getContextTypeLoader().parse(inputStream, Group.type, (XmlOptions) null);
        }

        public static Group parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Group) XmlBeans.getContextTypeLoader().parse(inputStream, Group.type, xmlOptions);
        }

        public static Group parse(Reader reader) throws XmlException, IOException {
            return (Group) XmlBeans.getContextTypeLoader().parse(reader, Group.type, (XmlOptions) null);
        }

        public static Group parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Group) XmlBeans.getContextTypeLoader().parse(reader, Group.type, xmlOptions);
        }

        public static Group parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (Group) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Group.type, (XmlOptions) null);
        }

        public static Group parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (Group) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Group.type, xmlOptions);
        }

        public static Group parse(Node node) throws XmlException {
            return (Group) XmlBeans.getContextTypeLoader().parse(node, Group.type, (XmlOptions) null);
        }

        public static Group parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (Group) XmlBeans.getContextTypeLoader().parse(node, Group.type, xmlOptions);
        }

        public static Group parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (Group) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Group.type, (XmlOptions) null);
        }

        public static Group parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (Group) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Group.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Group;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.Group");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Group = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "group7ca6type");
    }

    All addNewAll();

    AnyDocument.Any addNewAny();

    ExplicitGroup addNewChoice();

    LocalElement addNewElement();

    GroupRef addNewGroup();

    ExplicitGroup addNewSequence();

    All getAllArray(int i10);

    All[] getAllArray();

    AnyDocument.Any getAnyArray(int i10);

    AnyDocument.Any[] getAnyArray();

    ExplicitGroup getChoiceArray(int i10);

    ExplicitGroup[] getChoiceArray();

    LocalElement getElementArray(int i10);

    LocalElement[] getElementArray();

    GroupRef getGroupArray(int i10);

    GroupRef[] getGroupArray();

    Object getMaxOccurs();

    BigInteger getMinOccurs();

    String getName();

    QName getRef();

    ExplicitGroup getSequenceArray(int i10);

    ExplicitGroup[] getSequenceArray();

    All insertNewAll(int i10);

    AnyDocument.Any insertNewAny(int i10);

    ExplicitGroup insertNewChoice(int i10);

    LocalElement insertNewElement(int i10);

    GroupRef insertNewGroup(int i10);

    ExplicitGroup insertNewSequence(int i10);

    boolean isSetMaxOccurs();

    boolean isSetMinOccurs();

    boolean isSetName();

    boolean isSetRef();

    void removeAll(int i10);

    void removeAny(int i10);

    void removeChoice(int i10);

    void removeElement(int i10);

    void removeGroup(int i10);

    void removeSequence(int i10);

    void setAllArray(int i10, All all);

    void setAllArray(All[] allArr);

    void setAnyArray(int i10, AnyDocument.Any any);

    void setAnyArray(AnyDocument.Any[] anyArr);

    void setChoiceArray(int i10, ExplicitGroup explicitGroup);

    void setChoiceArray(ExplicitGroup[] explicitGroupArr);

    void setElementArray(int i10, LocalElement localElement);

    void setElementArray(LocalElement[] localElementArr);

    void setGroupArray(int i10, GroupRef groupRef);

    void setGroupArray(GroupRef[] groupRefArr);

    void setMaxOccurs(Object obj);

    void setMinOccurs(BigInteger bigInteger);

    void setName(String str);

    void setRef(QName qName);

    void setSequenceArray(int i10, ExplicitGroup explicitGroup);

    void setSequenceArray(ExplicitGroup[] explicitGroupArr);

    int sizeOfAllArray();

    int sizeOfAnyArray();

    int sizeOfChoiceArray();

    int sizeOfElementArray();

    int sizeOfGroupArray();

    int sizeOfSequenceArray();

    void unsetMaxOccurs();

    void unsetMinOccurs();

    void unsetName();

    void unsetRef();

    AllNNI xgetMaxOccurs();

    XmlNonNegativeInteger xgetMinOccurs();

    XmlNCName xgetName();

    XmlQName xgetRef();

    void xsetMaxOccurs(AllNNI allNNI);

    void xsetMinOccurs(XmlNonNegativeInteger xmlNonNegativeInteger);

    void xsetName(XmlNCName xmlNCName);

    void xsetRef(XmlQName xmlQName);
}
