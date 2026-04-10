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
public interface SequenceDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.SequenceDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SequenceDocument;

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
        public static SequenceDocument newInstance() {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().newInstance(SequenceDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SequenceDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static SequenceDocument parse(String str) throws XmlException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(str, SequenceDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SequenceDocument newInstance(XmlOptions xmlOptions) {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().newInstance(SequenceDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, SequenceDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static SequenceDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(str, SequenceDocument.type, xmlOptions);
        }

        public static SequenceDocument parse(File file) throws XmlException, IOException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(file, SequenceDocument.type, (XmlOptions) null);
        }

        public static SequenceDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(file, SequenceDocument.type, xmlOptions);
        }

        public static SequenceDocument parse(URL url) throws XmlException, IOException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(url, SequenceDocument.type, (XmlOptions) null);
        }

        public static SequenceDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(url, SequenceDocument.type, xmlOptions);
        }

        public static SequenceDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(inputStream, SequenceDocument.type, (XmlOptions) null);
        }

        public static SequenceDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(inputStream, SequenceDocument.type, xmlOptions);
        }

        public static SequenceDocument parse(Reader reader) throws XmlException, IOException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(reader, SequenceDocument.type, (XmlOptions) null);
        }

        public static SequenceDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(reader, SequenceDocument.type, xmlOptions);
        }

        public static SequenceDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SequenceDocument.type, (XmlOptions) null);
        }

        public static SequenceDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, SequenceDocument.type, xmlOptions);
        }

        public static SequenceDocument parse(Node node) throws XmlException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(node, SequenceDocument.type, (XmlOptions) null);
        }

        public static SequenceDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(node, SequenceDocument.type, xmlOptions);
        }

        public static SequenceDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SequenceDocument.type, (XmlOptions) null);
        }

        public static SequenceDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (SequenceDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, SequenceDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SequenceDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.SequenceDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$SequenceDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "sequencecba2doctype");
    }

    ExplicitGroup addNewSequence();

    ExplicitGroup getSequence();

    void setSequence(ExplicitGroup explicitGroup);
}
