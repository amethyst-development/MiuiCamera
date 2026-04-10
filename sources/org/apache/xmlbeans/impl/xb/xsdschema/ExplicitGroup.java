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
public interface ExplicitGroup extends Group {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.ExplicitGroup$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ExplicitGroup;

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
        public static ExplicitGroup newInstance() {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().newInstance(ExplicitGroup.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ExplicitGroup.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ExplicitGroup parse(String str) throws XmlException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(str, ExplicitGroup.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ExplicitGroup newInstance(XmlOptions xmlOptions) {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().newInstance(ExplicitGroup.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ExplicitGroup.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ExplicitGroup parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(str, ExplicitGroup.type, xmlOptions);
        }

        public static ExplicitGroup parse(File file) throws XmlException, IOException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(file, ExplicitGroup.type, (XmlOptions) null);
        }

        public static ExplicitGroup parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(file, ExplicitGroup.type, xmlOptions);
        }

        public static ExplicitGroup parse(URL url) throws XmlException, IOException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(url, ExplicitGroup.type, (XmlOptions) null);
        }

        public static ExplicitGroup parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(url, ExplicitGroup.type, xmlOptions);
        }

        public static ExplicitGroup parse(InputStream inputStream) throws XmlException, IOException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(inputStream, ExplicitGroup.type, (XmlOptions) null);
        }

        public static ExplicitGroup parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(inputStream, ExplicitGroup.type, xmlOptions);
        }

        public static ExplicitGroup parse(Reader reader) throws XmlException, IOException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(reader, ExplicitGroup.type, (XmlOptions) null);
        }

        public static ExplicitGroup parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(reader, ExplicitGroup.type, xmlOptions);
        }

        public static ExplicitGroup parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ExplicitGroup.type, (XmlOptions) null);
        }

        public static ExplicitGroup parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ExplicitGroup.type, xmlOptions);
        }

        public static ExplicitGroup parse(Node node) throws XmlException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(node, ExplicitGroup.type, (XmlOptions) null);
        }

        public static ExplicitGroup parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(node, ExplicitGroup.type, xmlOptions);
        }

        public static ExplicitGroup parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ExplicitGroup.type, (XmlOptions) null);
        }

        public static ExplicitGroup parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ExplicitGroup) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ExplicitGroup.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ExplicitGroup;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ExplicitGroup");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ExplicitGroup = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "explicitgroup4efatype");
    }
}
