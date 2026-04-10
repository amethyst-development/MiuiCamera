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
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.xb.xsdschema.AnnotationDocument;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface RedefineDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.RedefineDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$RedefineDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$RedefineDocument$Redefine;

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
        public static RedefineDocument newInstance() {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().newInstance(RedefineDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, RedefineDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static RedefineDocument parse(String str) throws XmlException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(str, RedefineDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static RedefineDocument newInstance(XmlOptions xmlOptions) {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().newInstance(RedefineDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, RedefineDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static RedefineDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(str, RedefineDocument.type, xmlOptions);
        }

        public static RedefineDocument parse(File file) throws XmlException, IOException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(file, RedefineDocument.type, (XmlOptions) null);
        }

        public static RedefineDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(file, RedefineDocument.type, xmlOptions);
        }

        public static RedefineDocument parse(URL url) throws XmlException, IOException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(url, RedefineDocument.type, (XmlOptions) null);
        }

        public static RedefineDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(url, RedefineDocument.type, xmlOptions);
        }

        public static RedefineDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(inputStream, RedefineDocument.type, (XmlOptions) null);
        }

        public static RedefineDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(inputStream, RedefineDocument.type, xmlOptions);
        }

        public static RedefineDocument parse(Reader reader) throws XmlException, IOException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(reader, RedefineDocument.type, (XmlOptions) null);
        }

        public static RedefineDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(reader, RedefineDocument.type, xmlOptions);
        }

        public static RedefineDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, RedefineDocument.type, (XmlOptions) null);
        }

        public static RedefineDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, RedefineDocument.type, xmlOptions);
        }

        public static RedefineDocument parse(Node node) throws XmlException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(node, RedefineDocument.type, (XmlOptions) null);
        }

        public static RedefineDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(node, RedefineDocument.type, xmlOptions);
        }

        public static RedefineDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, RedefineDocument.type, (XmlOptions) null);
        }

        public static RedefineDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (RedefineDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, RedefineDocument.type, xmlOptions);
        }
    }

    public interface Redefine extends OpenAttrs {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Redefine newInstance() {
                return (Redefine) XmlBeans.getContextTypeLoader().newInstance(Redefine.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Redefine newInstance(XmlOptions xmlOptions) {
                return (Redefine) XmlBeans.getContextTypeLoader().newInstance(Redefine.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$RedefineDocument$Redefine;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.RedefineDocument$Redefine");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$RedefineDocument$Redefine = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "redefine9e9felemtype");
        }

        AnnotationDocument.Annotation addNewAnnotation();

        NamedAttributeGroup addNewAttributeGroup();

        TopLevelComplexType addNewComplexType();

        NamedGroup addNewGroup();

        TopLevelSimpleType addNewSimpleType();

        AnnotationDocument.Annotation getAnnotationArray(int i10);

        AnnotationDocument.Annotation[] getAnnotationArray();

        NamedAttributeGroup getAttributeGroupArray(int i10);

        NamedAttributeGroup[] getAttributeGroupArray();

        TopLevelComplexType getComplexTypeArray(int i10);

        TopLevelComplexType[] getComplexTypeArray();

        NamedGroup getGroupArray(int i10);

        NamedGroup[] getGroupArray();

        String getId();

        String getSchemaLocation();

        TopLevelSimpleType getSimpleTypeArray(int i10);

        TopLevelSimpleType[] getSimpleTypeArray();

        AnnotationDocument.Annotation insertNewAnnotation(int i10);

        NamedAttributeGroup insertNewAttributeGroup(int i10);

        TopLevelComplexType insertNewComplexType(int i10);

        NamedGroup insertNewGroup(int i10);

        TopLevelSimpleType insertNewSimpleType(int i10);

        boolean isSetId();

        void removeAnnotation(int i10);

        void removeAttributeGroup(int i10);

        void removeComplexType(int i10);

        void removeGroup(int i10);

        void removeSimpleType(int i10);

        void setAnnotationArray(int i10, AnnotationDocument.Annotation annotation);

        void setAnnotationArray(AnnotationDocument.Annotation[] annotationArr);

        void setAttributeGroupArray(int i10, NamedAttributeGroup namedAttributeGroup);

        void setAttributeGroupArray(NamedAttributeGroup[] namedAttributeGroupArr);

        void setComplexTypeArray(int i10, TopLevelComplexType topLevelComplexType);

        void setComplexTypeArray(TopLevelComplexType[] topLevelComplexTypeArr);

        void setGroupArray(int i10, NamedGroup namedGroup);

        void setGroupArray(NamedGroup[] namedGroupArr);

        void setId(String str);

        void setSchemaLocation(String str);

        void setSimpleTypeArray(int i10, TopLevelSimpleType topLevelSimpleType);

        void setSimpleTypeArray(TopLevelSimpleType[] topLevelSimpleTypeArr);

        int sizeOfAnnotationArray();

        int sizeOfAttributeGroupArray();

        int sizeOfComplexTypeArray();

        int sizeOfGroupArray();

        int sizeOfSimpleTypeArray();

        void unsetId();

        XmlID xgetId();

        XmlAnyURI xgetSchemaLocation();

        void xsetId(XmlID xmlID);

        void xsetSchemaLocation(XmlAnyURI xmlAnyURI);
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$RedefineDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.RedefineDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$RedefineDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "redefine3f55doctype");
    }

    Redefine addNewRedefine();

    Redefine getRedefine();

    void setRedefine(Redefine redefine);
}
