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
public interface AnyAttributeDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.AnyAttributeDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$AnyAttributeDocument;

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
        public static AnyAttributeDocument newInstance() {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().newInstance(AnyAttributeDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AnyAttributeDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static AnyAttributeDocument parse(String str) throws XmlException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(str, AnyAttributeDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AnyAttributeDocument newInstance(XmlOptions xmlOptions) {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().newInstance(AnyAttributeDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, AnyAttributeDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static AnyAttributeDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(str, AnyAttributeDocument.type, xmlOptions);
        }

        public static AnyAttributeDocument parse(File file) throws XmlException, IOException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(file, AnyAttributeDocument.type, (XmlOptions) null);
        }

        public static AnyAttributeDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(file, AnyAttributeDocument.type, xmlOptions);
        }

        public static AnyAttributeDocument parse(URL url) throws XmlException, IOException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(url, AnyAttributeDocument.type, (XmlOptions) null);
        }

        public static AnyAttributeDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(url, AnyAttributeDocument.type, xmlOptions);
        }

        public static AnyAttributeDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(inputStream, AnyAttributeDocument.type, (XmlOptions) null);
        }

        public static AnyAttributeDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(inputStream, AnyAttributeDocument.type, xmlOptions);
        }

        public static AnyAttributeDocument parse(Reader reader) throws XmlException, IOException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(reader, AnyAttributeDocument.type, (XmlOptions) null);
        }

        public static AnyAttributeDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(reader, AnyAttributeDocument.type, xmlOptions);
        }

        public static AnyAttributeDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AnyAttributeDocument.type, (XmlOptions) null);
        }

        public static AnyAttributeDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, AnyAttributeDocument.type, xmlOptions);
        }

        public static AnyAttributeDocument parse(Node node) throws XmlException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(node, AnyAttributeDocument.type, (XmlOptions) null);
        }

        public static AnyAttributeDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(node, AnyAttributeDocument.type, xmlOptions);
        }

        public static AnyAttributeDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AnyAttributeDocument.type, (XmlOptions) null);
        }

        public static AnyAttributeDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (AnyAttributeDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, AnyAttributeDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AnyAttributeDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.AnyAttributeDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$AnyAttributeDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "anyattribute23b3doctype");
    }

    Wildcard addNewAnyAttribute();

    Wildcard getAnyAttribute();

    void setAnyAttribute(Wildcard wildcard);
}
