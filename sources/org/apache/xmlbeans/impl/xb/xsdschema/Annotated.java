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
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.xb.xsdschema.AnnotationDocument;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface Annotated extends OpenAttrs {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.Annotated$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$Annotated;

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
        public static Annotated newInstance() {
            return (Annotated) XmlBeans.getContextTypeLoader().newInstance(Annotated.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Annotated.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Annotated parse(String str) throws XmlException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(str, Annotated.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Annotated newInstance(XmlOptions xmlOptions) {
            return (Annotated) XmlBeans.getContextTypeLoader().newInstance(Annotated.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, Annotated.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Annotated parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(str, Annotated.type, xmlOptions);
        }

        public static Annotated parse(File file) throws XmlException, IOException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(file, Annotated.type, (XmlOptions) null);
        }

        public static Annotated parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(file, Annotated.type, xmlOptions);
        }

        public static Annotated parse(URL url) throws XmlException, IOException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(url, Annotated.type, (XmlOptions) null);
        }

        public static Annotated parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(url, Annotated.type, xmlOptions);
        }

        public static Annotated parse(InputStream inputStream) throws XmlException, IOException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(inputStream, Annotated.type, (XmlOptions) null);
        }

        public static Annotated parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(inputStream, Annotated.type, xmlOptions);
        }

        public static Annotated parse(Reader reader) throws XmlException, IOException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(reader, Annotated.type, (XmlOptions) null);
        }

        public static Annotated parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(reader, Annotated.type, xmlOptions);
        }

        public static Annotated parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Annotated.type, (XmlOptions) null);
        }

        public static Annotated parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, Annotated.type, xmlOptions);
        }

        public static Annotated parse(Node node) throws XmlException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(node, Annotated.type, (XmlOptions) null);
        }

        public static Annotated parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(node, Annotated.type, xmlOptions);
        }

        public static Annotated parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Annotated.type, (XmlOptions) null);
        }

        public static Annotated parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (Annotated) XmlBeans.getContextTypeLoader().parse(xMLInputStream, Annotated.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Annotated;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.Annotated");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$Annotated = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "annotateda52dtype");
    }

    AnnotationDocument.Annotation addNewAnnotation();

    AnnotationDocument.Annotation getAnnotation();

    String getId();

    boolean isSetAnnotation();

    boolean isSetId();

    void setAnnotation(AnnotationDocument.Annotation annotation);

    void setId(String str);

    void unsetAnnotation();

    void unsetId();

    XmlID xgetId();

    void xsetId(XmlID xmlID);
}
