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
public interface TopLevelComplexType extends ComplexType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.TopLevelComplexType$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$TopLevelComplexType;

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
        public static TopLevelComplexType newInstance() {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().newInstance(TopLevelComplexType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, TopLevelComplexType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static TopLevelComplexType parse(String str) throws XmlException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(str, TopLevelComplexType.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static TopLevelComplexType newInstance(XmlOptions xmlOptions) {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().newInstance(TopLevelComplexType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, TopLevelComplexType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static TopLevelComplexType parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(str, TopLevelComplexType.type, xmlOptions);
        }

        public static TopLevelComplexType parse(File file) throws XmlException, IOException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(file, TopLevelComplexType.type, (XmlOptions) null);
        }

        public static TopLevelComplexType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(file, TopLevelComplexType.type, xmlOptions);
        }

        public static TopLevelComplexType parse(URL url) throws XmlException, IOException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(url, TopLevelComplexType.type, (XmlOptions) null);
        }

        public static TopLevelComplexType parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(url, TopLevelComplexType.type, xmlOptions);
        }

        public static TopLevelComplexType parse(InputStream inputStream) throws XmlException, IOException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(inputStream, TopLevelComplexType.type, (XmlOptions) null);
        }

        public static TopLevelComplexType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(inputStream, TopLevelComplexType.type, xmlOptions);
        }

        public static TopLevelComplexType parse(Reader reader) throws XmlException, IOException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(reader, TopLevelComplexType.type, (XmlOptions) null);
        }

        public static TopLevelComplexType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(reader, TopLevelComplexType.type, xmlOptions);
        }

        public static TopLevelComplexType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, TopLevelComplexType.type, (XmlOptions) null);
        }

        public static TopLevelComplexType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, TopLevelComplexType.type, xmlOptions);
        }

        public static TopLevelComplexType parse(Node node) throws XmlException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(node, TopLevelComplexType.type, (XmlOptions) null);
        }

        public static TopLevelComplexType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(node, TopLevelComplexType.type, xmlOptions);
        }

        public static TopLevelComplexType parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, TopLevelComplexType.type, (XmlOptions) null);
        }

        public static TopLevelComplexType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (TopLevelComplexType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, TopLevelComplexType.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$TopLevelComplexType;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.TopLevelComplexType");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$TopLevelComplexType = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "toplevelcomplextypee58atype");
    }

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.ComplexType
    String getName();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.ComplexType
    boolean isSetName();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.ComplexType
    void setName(String str);

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.ComplexType
    void unsetName();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.ComplexType
    XmlNCName xgetName();

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.ComplexType
    void xsetName(XmlNCName xmlNCName);
}
