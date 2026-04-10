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
import org.apache.xmlbeans.XmlNonNegativeInteger;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface NarrowMaxMin extends LocalElement {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.NarrowMaxMin$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NarrowMaxMin;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NarrowMaxMin$MaxOccurs;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$NarrowMaxMin$MinOccurs;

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
        public static NarrowMaxMin newInstance() {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().newInstance(NarrowMaxMin.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, NarrowMaxMin.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static NarrowMaxMin parse(String str) throws XmlException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(str, NarrowMaxMin.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static NarrowMaxMin newInstance(XmlOptions xmlOptions) {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().newInstance(NarrowMaxMin.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, NarrowMaxMin.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static NarrowMaxMin parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(str, NarrowMaxMin.type, xmlOptions);
        }

        public static NarrowMaxMin parse(File file) throws XmlException, IOException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(file, NarrowMaxMin.type, (XmlOptions) null);
        }

        public static NarrowMaxMin parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(file, NarrowMaxMin.type, xmlOptions);
        }

        public static NarrowMaxMin parse(URL url) throws XmlException, IOException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(url, NarrowMaxMin.type, (XmlOptions) null);
        }

        public static NarrowMaxMin parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(url, NarrowMaxMin.type, xmlOptions);
        }

        public static NarrowMaxMin parse(InputStream inputStream) throws XmlException, IOException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(inputStream, NarrowMaxMin.type, (XmlOptions) null);
        }

        public static NarrowMaxMin parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(inputStream, NarrowMaxMin.type, xmlOptions);
        }

        public static NarrowMaxMin parse(Reader reader) throws XmlException, IOException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(reader, NarrowMaxMin.type, (XmlOptions) null);
        }

        public static NarrowMaxMin parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(reader, NarrowMaxMin.type, xmlOptions);
        }

        public static NarrowMaxMin parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, NarrowMaxMin.type, (XmlOptions) null);
        }

        public static NarrowMaxMin parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, NarrowMaxMin.type, xmlOptions);
        }

        public static NarrowMaxMin parse(Node node) throws XmlException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(node, NarrowMaxMin.type, (XmlOptions) null);
        }

        public static NarrowMaxMin parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(node, NarrowMaxMin.type, xmlOptions);
        }

        public static NarrowMaxMin parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(xMLInputStream, NarrowMaxMin.type, (XmlOptions) null);
        }

        public static NarrowMaxMin parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (NarrowMaxMin) XmlBeans.getContextTypeLoader().parse(xMLInputStream, NarrowMaxMin.type, xmlOptions);
        }
    }

    public interface MaxOccurs extends AllNNI {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static MaxOccurs newInstance() {
                return (MaxOccurs) XmlBeans.getContextTypeLoader().newInstance(MaxOccurs.type, null);
            }

            public static MaxOccurs newValue(Object obj) {
                return (MaxOccurs) MaxOccurs.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static MaxOccurs newInstance(XmlOptions xmlOptions) {
                return (MaxOccurs) XmlBeans.getContextTypeLoader().newInstance(MaxOccurs.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NarrowMaxMin$MaxOccurs;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NarrowMaxMin$MaxOccurs");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NarrowMaxMin$MaxOccurs = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "maxoccursd85dattrtype");
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AllNNI
        Object getObjectValue();

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AllNNI
        SchemaType instanceType();

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AllNNI
        void objectSet(Object obj);

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AllNNI
        Object objectValue();

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AllNNI
        void setObjectValue(Object obj);
    }

    public interface MinOccurs extends XmlNonNegativeInteger {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static MinOccurs newInstance() {
                return (MinOccurs) XmlBeans.getContextTypeLoader().newInstance(MinOccurs.type, null);
            }

            public static MinOccurs newValue(Object obj) {
                return (MinOccurs) MinOccurs.type.newValue(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static MinOccurs newInstance(XmlOptions xmlOptions) {
                return (MinOccurs) XmlBeans.getContextTypeLoader().newInstance(MinOccurs.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NarrowMaxMin$MinOccurs;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NarrowMaxMin$MinOccurs");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NarrowMaxMin$MinOccurs = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "minoccurs1acbattrtype");
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NarrowMaxMin;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.NarrowMaxMin");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$NarrowMaxMin = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "narrowmaxmin926atype");
    }
}
