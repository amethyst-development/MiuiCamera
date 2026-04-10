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
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface ChoiceDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.ChoiceDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ChoiceDocument;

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
        public static ChoiceDocument newInstance() {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().newInstance(ChoiceDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ChoiceDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ChoiceDocument parse(String str) throws XmlException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(str, ChoiceDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ChoiceDocument newInstance(XmlOptions xmlOptions) {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().newInstance(ChoiceDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ChoiceDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ChoiceDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(str, ChoiceDocument.type, xmlOptions);
        }

        public static ChoiceDocument parse(File file) throws XmlException, IOException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(file, ChoiceDocument.type, (XmlOptions) null);
        }

        public static ChoiceDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(file, ChoiceDocument.type, xmlOptions);
        }

        public static ChoiceDocument parse(URL url) throws XmlException, IOException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(url, ChoiceDocument.type, (XmlOptions) null);
        }

        public static ChoiceDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(url, ChoiceDocument.type, xmlOptions);
        }

        public static ChoiceDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ChoiceDocument.type, (XmlOptions) null);
        }

        public static ChoiceDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(inputStream, ChoiceDocument.type, xmlOptions);
        }

        public static ChoiceDocument parse(Reader reader) throws XmlException, IOException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(reader, ChoiceDocument.type, (XmlOptions) null);
        }

        public static ChoiceDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(reader, ChoiceDocument.type, xmlOptions);
        }

        public static ChoiceDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ChoiceDocument.type, (XmlOptions) null);
        }

        public static ChoiceDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ChoiceDocument.type, xmlOptions);
        }

        public static ChoiceDocument parse(Node node) throws XmlException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(node, ChoiceDocument.type, (XmlOptions) null);
        }

        public static ChoiceDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(node, ChoiceDocument.type, xmlOptions);
        }

        public static ChoiceDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ChoiceDocument.type, (XmlOptions) null);
        }

        public static ChoiceDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ChoiceDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ChoiceDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ChoiceDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ChoiceDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ChoiceDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "choicedf82doctype");
    }

    ExplicitGroup addNewChoice();

    ExplicitGroup getChoice();

    void setChoice(ExplicitGroup explicitGroup);
}
