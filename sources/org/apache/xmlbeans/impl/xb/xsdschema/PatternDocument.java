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
public interface PatternDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.PatternDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$PatternDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$PatternDocument$Pattern;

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
        public static PatternDocument newInstance() {
            return (PatternDocument) XmlBeans.getContextTypeLoader().newInstance(PatternDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, PatternDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static PatternDocument parse(String str) throws XmlException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(str, PatternDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static PatternDocument newInstance(XmlOptions xmlOptions) {
            return (PatternDocument) XmlBeans.getContextTypeLoader().newInstance(PatternDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, PatternDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static PatternDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(str, PatternDocument.type, xmlOptions);
        }

        public static PatternDocument parse(File file) throws XmlException, IOException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(file, PatternDocument.type, (XmlOptions) null);
        }

        public static PatternDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(file, PatternDocument.type, xmlOptions);
        }

        public static PatternDocument parse(URL url) throws XmlException, IOException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(url, PatternDocument.type, (XmlOptions) null);
        }

        public static PatternDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(url, PatternDocument.type, xmlOptions);
        }

        public static PatternDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(inputStream, PatternDocument.type, (XmlOptions) null);
        }

        public static PatternDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(inputStream, PatternDocument.type, xmlOptions);
        }

        public static PatternDocument parse(Reader reader) throws XmlException, IOException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(reader, PatternDocument.type, (XmlOptions) null);
        }

        public static PatternDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(reader, PatternDocument.type, xmlOptions);
        }

        public static PatternDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, PatternDocument.type, (XmlOptions) null);
        }

        public static PatternDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, PatternDocument.type, xmlOptions);
        }

        public static PatternDocument parse(Node node) throws XmlException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(node, PatternDocument.type, (XmlOptions) null);
        }

        public static PatternDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(node, PatternDocument.type, xmlOptions);
        }

        public static PatternDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, PatternDocument.type, (XmlOptions) null);
        }

        public static PatternDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (PatternDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, PatternDocument.type, xmlOptions);
        }
    }

    public interface Pattern extends NoFixedFacet {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Pattern newInstance() {
                return (Pattern) XmlBeans.getContextTypeLoader().newInstance(Pattern.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Pattern newInstance(XmlOptions xmlOptions) {
                return (Pattern) XmlBeans.getContextTypeLoader().newInstance(Pattern.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$PatternDocument$Pattern;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.PatternDocument$Pattern");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$PatternDocument$Pattern = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "pattern6809elemtype");
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$PatternDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.PatternDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$PatternDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "pattern9585doctype");
    }

    Pattern addNewPattern();

    Pattern getPattern();

    void setPattern(Pattern pattern);
}
