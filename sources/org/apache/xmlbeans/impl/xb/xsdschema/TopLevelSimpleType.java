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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface TopLevelSimpleType extends SimpleType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.TopLevelSimpleType$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$TopLevelSimpleType;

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
        public static TopLevelSimpleType newInstance() {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().newInstance(TopLevelSimpleType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, TopLevelSimpleType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static TopLevelSimpleType parse(String str) throws XmlException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(str, TopLevelSimpleType.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static TopLevelSimpleType newInstance(XmlOptions xmlOptions) {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().newInstance(TopLevelSimpleType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, TopLevelSimpleType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static TopLevelSimpleType parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(str, TopLevelSimpleType.type, xmlOptions);
        }

        public static TopLevelSimpleType parse(File file) throws XmlException, IOException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(file, TopLevelSimpleType.type, (XmlOptions) null);
        }

        public static TopLevelSimpleType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(file, TopLevelSimpleType.type, xmlOptions);
        }

        public static TopLevelSimpleType parse(URL url) throws XmlException, IOException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(url, TopLevelSimpleType.type, (XmlOptions) null);
        }

        public static TopLevelSimpleType parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(url, TopLevelSimpleType.type, xmlOptions);
        }

        public static TopLevelSimpleType parse(InputStream inputStream) throws XmlException, IOException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(inputStream, TopLevelSimpleType.type, (XmlOptions) null);
        }

        public static TopLevelSimpleType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(inputStream, TopLevelSimpleType.type, xmlOptions);
        }

        public static TopLevelSimpleType parse(Reader reader) throws XmlException, IOException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(reader, TopLevelSimpleType.type, (XmlOptions) null);
        }

        public static TopLevelSimpleType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(reader, TopLevelSimpleType.type, xmlOptions);
        }

        public static TopLevelSimpleType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, TopLevelSimpleType.type, (XmlOptions) null);
        }

        public static TopLevelSimpleType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, TopLevelSimpleType.type, xmlOptions);
        }

        public static TopLevelSimpleType parse(Node node) throws XmlException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(node, TopLevelSimpleType.type, (XmlOptions) null);
        }

        public static TopLevelSimpleType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(node, TopLevelSimpleType.type, xmlOptions);
        }

        public static TopLevelSimpleType parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, TopLevelSimpleType.type, (XmlOptions) null);
        }

        public static TopLevelSimpleType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (TopLevelSimpleType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, TopLevelSimpleType.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$TopLevelSimpleType;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.TopLevelSimpleType");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$TopLevelSimpleType = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "toplevelsimpletypec958type");
    }

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.SimpleType
    String getName();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.SimpleType
    boolean isSetName();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.SimpleType
    void setName(String str);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.SimpleType
    void unsetName();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.SimpleType
    XmlNCName xgetName();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.SimpleType
    void xsetName(XmlNCName xmlNCName);
}
