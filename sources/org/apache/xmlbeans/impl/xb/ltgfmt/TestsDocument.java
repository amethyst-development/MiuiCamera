package org.apache.xmlbeans.impl.xb.ltgfmt;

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
public interface TestsDocument extends XmlObject {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.ltgfmt.TestsDocument$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$ltgfmt$TestsDocument;
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$ltgfmt$TestsDocument$Tests;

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
        public static TestsDocument newInstance() {
            return (TestsDocument) XmlBeans.getContextTypeLoader().newInstance(TestsDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, TestsDocument.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static TestsDocument parse(String str) throws XmlException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(str, TestsDocument.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static TestsDocument newInstance(XmlOptions xmlOptions) {
            return (TestsDocument) XmlBeans.getContextTypeLoader().newInstance(TestsDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, TestsDocument.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static TestsDocument parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(str, TestsDocument.type, xmlOptions);
        }

        public static TestsDocument parse(File file) throws XmlException, IOException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(file, TestsDocument.type, (XmlOptions) null);
        }

        public static TestsDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(file, TestsDocument.type, xmlOptions);
        }

        public static TestsDocument parse(URL url) throws XmlException, IOException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(url, TestsDocument.type, (XmlOptions) null);
        }

        public static TestsDocument parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(url, TestsDocument.type, xmlOptions);
        }

        public static TestsDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(inputStream, TestsDocument.type, (XmlOptions) null);
        }

        public static TestsDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(inputStream, TestsDocument.type, xmlOptions);
        }

        public static TestsDocument parse(Reader reader) throws XmlException, IOException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(reader, TestsDocument.type, (XmlOptions) null);
        }

        public static TestsDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(reader, TestsDocument.type, xmlOptions);
        }

        public static TestsDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, TestsDocument.type, (XmlOptions) null);
        }

        public static TestsDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, TestsDocument.type, xmlOptions);
        }

        public static TestsDocument parse(Node node) throws XmlException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(node, TestsDocument.type, (XmlOptions) null);
        }

        public static TestsDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(node, TestsDocument.type, xmlOptions);
        }

        public static TestsDocument parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, TestsDocument.type, (XmlOptions) null);
        }

        public static TestsDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (TestsDocument) XmlBeans.getContextTypeLoader().parse(xMLInputStream, TestsDocument.type, xmlOptions);
        }
    }

    public interface Tests extends XmlObject {
        public static final SchemaType type;

        public static final class Factory {
            private Factory() {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public static Tests newInstance() {
                return (Tests) XmlBeans.getContextTypeLoader().newInstance(Tests.type, null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public static Tests newInstance(XmlOptions xmlOptions) {
                return (Tests) XmlBeans.getContextTypeLoader().newInstance(Tests.type, xmlOptions);
            }
        }

        static {
            Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$ltgfmt$TestsDocument$Tests;
            if (clsClass$ == null) {
                clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.ltgfmt.TestsDocument$Tests");
                AnonymousClass1.class$org$apache$xmlbeans$impl$xb$ltgfmt$TestsDocument$Tests = clsClass$;
            }
            type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLTOOLS", "tests9d6eelemtype");
        }

        TestCase addNewTest();

        TestCase getTestArray(int i10);

        TestCase[] getTestArray();

        TestCase insertNewTest(int i10);

        void removeTest(int i10);

        void setTestArray(int i10, TestCase testCase);

        void setTestArray(TestCase[] testCaseArr);

        int sizeOfTestArray();
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$ltgfmt$TestsDocument;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.ltgfmt.TestsDocument");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$ltgfmt$TestsDocument = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLTOOLS", "tests5621doctype");
    }

    Tests addNewTests();

    Tests getTests();

    void setTests(Tests tests);
}
