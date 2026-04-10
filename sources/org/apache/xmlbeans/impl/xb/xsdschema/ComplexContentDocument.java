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
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface ComplexContentDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.ComplexContentDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexContentDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexContentDocument$ComplexContent;

        public static /* synthetic */ Class class$(String str) throws Throwable {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException e) {
                throw C0542c0.l(e);
            }
        }
    }

    public interface ComplexContent extends Annotated {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static ComplexContent newInstance() {
                return (ComplexContent) XmlBeans.getContextTypeLoader().newInstance(ComplexContent.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static ComplexContent newInstance(XmlOptions xmlOptions) {
                return (ComplexContent) XmlBeans.getContextTypeLoader().newInstance(ComplexContent.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexContentDocument$ComplexContent;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ComplexContentDocument$ComplexContent");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexContentDocument$ComplexContent = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "complexcontentaa7felemtype");
        }

        ExtensionType addNewExtension();

        ComplexRestrictionType addNewRestriction();

        ExtensionType getExtension();

        boolean getMixed();

        ComplexRestrictionType getRestriction();

        boolean isSetExtension();

        boolean isSetMixed();

        boolean isSetRestriction();

        void setExtension(ExtensionType extensionType);

        void setMixed(boolean z4);

        void setRestriction(ComplexRestrictionType complexRestrictionType);

        void unsetExtension();

        void unsetMixed();

        void unsetRestriction();

        XmlBoolean xgetMixed();

        void xsetMixed(XmlBoolean xmlBoolean);
    }

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ComplexContentDocument newInstance() {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().newInstance(ComplexContentDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ComplexContentDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ComplexContentDocument parse(String str) throws XmlException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(str, ComplexContentDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ComplexContentDocument newInstance(XmlOptions xmlOptions) {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().newInstance(ComplexContentDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ComplexContentDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ComplexContentDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(str, ComplexContentDocument.type, xmlOptions);
        }

        public static ComplexContentDocument parse(File file) throws XmlException, IOException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(file, ComplexContentDocument.type, (XmlOptions) null);
        }

        public static ComplexContentDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(file, ComplexContentDocument.type, xmlOptions);
        }

        public static ComplexContentDocument parse(URL url) throws XmlException, IOException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(url, ComplexContentDocument.type, (XmlOptions) null);
        }

        public static ComplexContentDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(url, ComplexContentDocument.type, xmlOptions);
        }

        public static ComplexContentDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ComplexContentDocument.type, (XmlOptions) null);
        }

        public static ComplexContentDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ComplexContentDocument.type, xmlOptions);
        }

        public static ComplexContentDocument parse(Reader reader) throws XmlException, IOException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(reader, ComplexContentDocument.type, (XmlOptions) null);
        }

        public static ComplexContentDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(reader, ComplexContentDocument.type, xmlOptions);
        }

        public static ComplexContentDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ComplexContentDocument.type, (XmlOptions) null);
        }

        public static ComplexContentDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ComplexContentDocument.type, xmlOptions);
        }

        public static ComplexContentDocument parse(Node node) throws XmlException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(node, ComplexContentDocument.type, (XmlOptions) null);
        }

        public static ComplexContentDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(node, ComplexContentDocument.type, xmlOptions);
        }

        public static ComplexContentDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ComplexContentDocument.type, (XmlOptions) null);
        }

        public static ComplexContentDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ComplexContentDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ComplexContentDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexContentDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ComplexContentDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ComplexContentDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "complexcontentc57adoctype");
    }

    ComplexContent addNewComplexContent();

    ComplexContent getComplexContent();

    void setComplexContent(ComplexContent complexContent);
}
