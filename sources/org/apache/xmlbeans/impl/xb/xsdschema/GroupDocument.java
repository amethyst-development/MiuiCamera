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
public interface GroupDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.GroupDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$GroupDocument;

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
        public static GroupDocument newInstance() {
            return (GroupDocument) XmlBeans.getContextTypeLoader().newInstance(GroupDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, GroupDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static GroupDocument parse(String str) throws XmlException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(str, GroupDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static GroupDocument newInstance(XmlOptions xmlOptions) {
            return (GroupDocument) XmlBeans.getContextTypeLoader().newInstance(GroupDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, GroupDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static GroupDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(str, GroupDocument.type, xmlOptions);
        }

        public static GroupDocument parse(File file) throws XmlException, IOException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(file, GroupDocument.type, (XmlOptions) null);
        }

        public static GroupDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(file, GroupDocument.type, xmlOptions);
        }

        public static GroupDocument parse(URL url) throws XmlException, IOException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(url, GroupDocument.type, (XmlOptions) null);
        }

        public static GroupDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(url, GroupDocument.type, xmlOptions);
        }

        public static GroupDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(inputStream, GroupDocument.type, (XmlOptions) null);
        }

        public static GroupDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(inputStream, GroupDocument.type, xmlOptions);
        }

        public static GroupDocument parse(Reader reader) throws XmlException, IOException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(reader, GroupDocument.type, (XmlOptions) null);
        }

        public static GroupDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(reader, GroupDocument.type, xmlOptions);
        }

        public static GroupDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, GroupDocument.type, (XmlOptions) null);
        }

        public static GroupDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, GroupDocument.type, xmlOptions);
        }

        public static GroupDocument parse(Node node) throws XmlException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(node, GroupDocument.type, (XmlOptions) null);
        }

        public static GroupDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(node, GroupDocument.type, xmlOptions);
        }

        public static GroupDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, GroupDocument.type, (XmlOptions) null);
        }

        public static GroupDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (GroupDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, GroupDocument.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$GroupDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.GroupDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$GroupDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "group6eb6doctype");
    }

    NamedGroup addNewGroup();

    NamedGroup getGroup();

    void setGroup(NamedGroup namedGroup);
}
