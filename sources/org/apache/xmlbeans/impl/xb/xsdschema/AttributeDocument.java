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
public interface AttributeDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.AttributeDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeDocument;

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
        public static AttributeDocument newInstance() {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().newInstance(AttributeDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AttributeDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static AttributeDocument parse(String str) throws XmlException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(str, AttributeDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AttributeDocument newInstance(XmlOptions xmlOptions) {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().newInstance(AttributeDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AttributeDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AttributeDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(str, AttributeDocument.type, xmlOptions);
        }

        public static AttributeDocument parse(File file) throws XmlException, IOException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(file, AttributeDocument.type, (XmlOptions) null);
        }

        public static AttributeDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(file, AttributeDocument.type, xmlOptions);
        }

        public static AttributeDocument parse(URL url) throws XmlException, IOException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(url, AttributeDocument.type, (XmlOptions) null);
        }

        public static AttributeDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(url, AttributeDocument.type, xmlOptions);
        }

        public static AttributeDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(inputStream, AttributeDocument.type, (XmlOptions) null);
        }

        public static AttributeDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(inputStream, AttributeDocument.type, xmlOptions);
        }

        public static AttributeDocument parse(Reader reader) throws XmlException, IOException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(reader, AttributeDocument.type, (XmlOptions) null);
        }

        public static AttributeDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(reader, AttributeDocument.type, xmlOptions);
        }

        public static AttributeDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AttributeDocument.type, (XmlOptions) null);
        }

        public static AttributeDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AttributeDocument.type, xmlOptions);
        }

        public static AttributeDocument parse(Node node) throws XmlException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(node, AttributeDocument.type, (XmlOptions) null);
        }

        public static AttributeDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(node, AttributeDocument.type, xmlOptions);
        }

        public static AttributeDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AttributeDocument.type, (XmlOptions) null);
        }

        public static AttributeDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (AttributeDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AttributeDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.AttributeDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AttributeDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "attributeedb9doctype");
    }

    TopLevelAttribute addNewAttribute();

    TopLevelAttribute getAttribute();

    void setAttribute(TopLevelAttribute topLevelAttribute);
}
