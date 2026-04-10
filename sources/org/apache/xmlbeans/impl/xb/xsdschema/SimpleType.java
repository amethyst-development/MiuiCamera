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
import org.apache.xmlbeans.XmlNCName;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.RestrictionDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.UnionDocument;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface SimpleType extends Annotated {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.SimpleType$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleType;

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
        public static SimpleType newInstance() {
            return (SimpleType) XmlBeans.getContextTypeLoader().newInstance(SimpleType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SimpleType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static SimpleType parse(String str) throws XmlException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(str, SimpleType.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SimpleType newInstance(XmlOptions xmlOptions) {
            return (SimpleType) XmlBeans.getContextTypeLoader().newInstance(SimpleType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SimpleType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SimpleType parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(str, SimpleType.type, xmlOptions);
        }

        public static SimpleType parse(File file) throws XmlException, IOException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(file, SimpleType.type, (XmlOptions) null);
        }

        public static SimpleType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(file, SimpleType.type, xmlOptions);
        }

        public static SimpleType parse(URL url) throws XmlException, IOException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(url, SimpleType.type, (XmlOptions) null);
        }

        public static SimpleType parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(url, SimpleType.type, xmlOptions);
        }

        public static SimpleType parse(InputStream inputStream) throws XmlException, IOException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(inputStream, SimpleType.type, (XmlOptions) null);
        }

        public static SimpleType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(inputStream, SimpleType.type, xmlOptions);
        }

        public static SimpleType parse(Reader reader) throws XmlException, IOException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(reader, SimpleType.type, (XmlOptions) null);
        }

        public static SimpleType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(reader, SimpleType.type, xmlOptions);
        }

        public static SimpleType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SimpleType.type, (XmlOptions) null);
        }

        public static SimpleType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SimpleType.type, xmlOptions);
        }

        public static SimpleType parse(Node node) throws XmlException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(node, SimpleType.type, (XmlOptions) null);
        }

        public static SimpleType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(node, SimpleType.type, xmlOptions);
        }

        public static SimpleType parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SimpleType.type, (XmlOptions) null);
        }

        public static SimpleType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (SimpleType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SimpleType.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleType;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SimpleType");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SimpleType = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "simpletype0707type");
    }

    ListDocument.List addNewList();

    RestrictionDocument.Restriction addNewRestriction();

    UnionDocument.Union addNewUnion();

    Object getFinal();

    ListDocument.List getList();

    String getName();

    RestrictionDocument.Restriction getRestriction();

    UnionDocument.Union getUnion();

    boolean isSetFinal();

    boolean isSetList();

    boolean isSetName();

    boolean isSetRestriction();

    boolean isSetUnion();

    void setFinal(Object obj);

    void setList(ListDocument.List list);

    void setName(String str);

    void setRestriction(RestrictionDocument.Restriction restriction);

    void setUnion(UnionDocument.Union union);

    void unsetFinal();

    void unsetList();

    void unsetName();

    void unsetRestriction();

    void unsetUnion();

    SimpleDerivationSet xgetFinal();

    XmlNCName xgetName();

    void xsetFinal(SimpleDerivationSet simpleDerivationSet);

    void xsetName(XmlNCName xmlNCName);
}
