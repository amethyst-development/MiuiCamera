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
public interface ComplexRestrictionType extends RestrictionType {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.ComplexRestrictionType$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexRestrictionType;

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
        public static ComplexRestrictionType newInstance() {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().newInstance(ComplexRestrictionType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ComplexRestrictionType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ComplexRestrictionType parse(String str) throws XmlException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(str, ComplexRestrictionType.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ComplexRestrictionType newInstance(XmlOptions xmlOptions) {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().newInstance(ComplexRestrictionType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ComplexRestrictionType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ComplexRestrictionType parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(str, ComplexRestrictionType.type, xmlOptions);
        }

        public static ComplexRestrictionType parse(File file) throws XmlException, IOException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(file, ComplexRestrictionType.type, (XmlOptions) null);
        }

        public static ComplexRestrictionType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(file, ComplexRestrictionType.type, xmlOptions);
        }

        public static ComplexRestrictionType parse(URL url) throws XmlException, IOException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(url, ComplexRestrictionType.type, (XmlOptions) null);
        }

        public static ComplexRestrictionType parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(url, ComplexRestrictionType.type, xmlOptions);
        }

        public static ComplexRestrictionType parse(InputStream inputStream) throws XmlException, IOException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(inputStream, ComplexRestrictionType.type, (XmlOptions) null);
        }

        public static ComplexRestrictionType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(inputStream, ComplexRestrictionType.type, xmlOptions);
        }

        public static ComplexRestrictionType parse(Reader reader) throws XmlException, IOException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(reader, ComplexRestrictionType.type, (XmlOptions) null);
        }

        public static ComplexRestrictionType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(reader, ComplexRestrictionType.type, xmlOptions);
        }

        public static ComplexRestrictionType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ComplexRestrictionType.type, (XmlOptions) null);
        }

        public static ComplexRestrictionType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ComplexRestrictionType.type, xmlOptions);
        }

        public static ComplexRestrictionType parse(Node node) throws XmlException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(node, ComplexRestrictionType.type, (XmlOptions) null);
        }

        public static ComplexRestrictionType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(node, ComplexRestrictionType.type, xmlOptions);
        }

        public static ComplexRestrictionType parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ComplexRestrictionType.type, (XmlOptions) null);
        }

        public static ComplexRestrictionType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ComplexRestrictionType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ComplexRestrictionType.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexRestrictionType;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ComplexRestrictionType");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexRestrictionType = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "complexrestrictiontype1b7dtype");
    }
}
