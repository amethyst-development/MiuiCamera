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
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface RealGroup extends Group {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.RealGroup$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$RealGroup;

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
        public static RealGroup newInstance() {
            return (RealGroup) XmlBeans.getContextTypeLoader().newInstance(RealGroup.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, RealGroup.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static RealGroup parse(String str) throws XmlException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(str, RealGroup.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static RealGroup newInstance(XmlOptions xmlOptions) {
            return (RealGroup) XmlBeans.getContextTypeLoader().newInstance(RealGroup.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, RealGroup.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static RealGroup parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(str, RealGroup.type, xmlOptions);
        }

        public static RealGroup parse(File file) throws XmlException, IOException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(file, RealGroup.type, (XmlOptions) null);
        }

        public static RealGroup parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(file, RealGroup.type, xmlOptions);
        }

        public static RealGroup parse(URL url) throws XmlException, IOException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(url, RealGroup.type, (XmlOptions) null);
        }

        public static RealGroup parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(url, RealGroup.type, xmlOptions);
        }

        public static RealGroup parse(InputStream inputStream) throws XmlException, IOException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(inputStream, RealGroup.type, (XmlOptions) null);
        }

        public static RealGroup parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(inputStream, RealGroup.type, xmlOptions);
        }

        public static RealGroup parse(Reader reader) throws XmlException, IOException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(reader, RealGroup.type, (XmlOptions) null);
        }

        public static RealGroup parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(reader, RealGroup.type, xmlOptions);
        }

        public static RealGroup parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, RealGroup.type, (XmlOptions) null);
        }

        public static RealGroup parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, RealGroup.type, xmlOptions);
        }

        public static RealGroup parse(Node node) throws XmlException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(node, RealGroup.type, (XmlOptions) null);
        }

        public static RealGroup parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(node, RealGroup.type, xmlOptions);
        }

        public static RealGroup parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(xMLInputStream, RealGroup.type, (XmlOptions) null);
        }

        public static RealGroup parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (RealGroup) XmlBeans.getContextTypeLoader().parse(xMLInputStream, RealGroup.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$RealGroup;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.RealGroup");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$RealGroup = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "realgroup1f64type");
    }

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    All addNewAll();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    ExplicitGroup addNewChoice();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    ExplicitGroup addNewSequence();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    All getAllArray(int i10);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    All[] getAllArray();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    ExplicitGroup getChoiceArray(int i10);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    ExplicitGroup[] getChoiceArray();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    ExplicitGroup getSequenceArray(int i10);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    ExplicitGroup[] getSequenceArray();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    All insertNewAll(int i10);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    ExplicitGroup insertNewChoice(int i10);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    ExplicitGroup insertNewSequence(int i10);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void removeAll(int i10);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void removeChoice(int i10);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void removeSequence(int i10);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void setAllArray(int i10, All all);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void setAllArray(All[] allArr);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void setChoiceArray(int i10, ExplicitGroup explicitGroup);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void setChoiceArray(ExplicitGroup[] explicitGroupArr);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void setSequenceArray(int i10, ExplicitGroup explicitGroup);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    void setSequenceArray(ExplicitGroup[] explicitGroupArr);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    int sizeOfAllArray();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    int sizeOfChoiceArray();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.Group
    int sizeOfSequenceArray();
}
