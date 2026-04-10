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
public interface LocalComplexType extends ComplexType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.LocalComplexType$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$LocalComplexType;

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
        public static LocalComplexType newInstance() {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().newInstance(LocalComplexType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, LocalComplexType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static LocalComplexType parse(String str) throws XmlException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(str, LocalComplexType.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static LocalComplexType newInstance(XmlOptions xmlOptions) {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().newInstance(LocalComplexType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, LocalComplexType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static LocalComplexType parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(str, LocalComplexType.type, xmlOptions);
        }

        public static LocalComplexType parse(File file) throws XmlException, IOException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(file, LocalComplexType.type, (XmlOptions) null);
        }

        public static LocalComplexType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(file, LocalComplexType.type, xmlOptions);
        }

        public static LocalComplexType parse(URL url) throws XmlException, IOException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(url, LocalComplexType.type, (XmlOptions) null);
        }

        public static LocalComplexType parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(url, LocalComplexType.type, xmlOptions);
        }

        public static LocalComplexType parse(InputStream inputStream) throws XmlException, IOException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(inputStream, LocalComplexType.type, (XmlOptions) null);
        }

        public static LocalComplexType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(inputStream, LocalComplexType.type, xmlOptions);
        }

        public static LocalComplexType parse(Reader reader) throws XmlException, IOException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(reader, LocalComplexType.type, (XmlOptions) null);
        }

        public static LocalComplexType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(reader, LocalComplexType.type, xmlOptions);
        }

        public static LocalComplexType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, LocalComplexType.type, (XmlOptions) null);
        }

        public static LocalComplexType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, LocalComplexType.type, xmlOptions);
        }

        public static LocalComplexType parse(Node node) throws XmlException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(node, LocalComplexType.type, (XmlOptions) null);
        }

        public static LocalComplexType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(node, LocalComplexType.type, xmlOptions);
        }

        public static LocalComplexType parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, LocalComplexType.type, (XmlOptions) null);
        }

        public static LocalComplexType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (LocalComplexType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, LocalComplexType.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$LocalComplexType;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.LocalComplexType");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$LocalComplexType = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "localcomplextype6494type");
    }
}
