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
import org.apache.xmlbeans.impl.xb.xsdschema.DerivationControl;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface ReducedDerivationControl extends DerivationControl {
    public static final DerivationControl.Enum EXTENSION;
    public static final int INT_EXTENSION = 2;
    public static final int INT_RESTRICTION = 3;
    public static final DerivationControl.Enum RESTRICTION;
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.ReducedDerivationControl$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$ReducedDerivationControl;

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
        public static ReducedDerivationControl newInstance() {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().newInstance(ReducedDerivationControl.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ReducedDerivationControl.type, null);
        }

        public static ReducedDerivationControl newValue(Object obj) {
            return (ReducedDerivationControl) ReducedDerivationControl.type.newValue(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ReducedDerivationControl parse(String str) throws XmlException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(str, ReducedDerivationControl.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ReducedDerivationControl newInstance(XmlOptions xmlOptions) {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().newInstance(ReducedDerivationControl.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, ReducedDerivationControl.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static ReducedDerivationControl parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(str, ReducedDerivationControl.type, xmlOptions);
        }

        public static ReducedDerivationControl parse(File file) throws XmlException, IOException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(file, ReducedDerivationControl.type, (XmlOptions) null);
        }

        public static ReducedDerivationControl parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(file, ReducedDerivationControl.type, xmlOptions);
        }

        public static ReducedDerivationControl parse(URL url) throws XmlException, IOException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(url, ReducedDerivationControl.type, (XmlOptions) null);
        }

        public static ReducedDerivationControl parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(url, ReducedDerivationControl.type, xmlOptions);
        }

        public static ReducedDerivationControl parse(InputStream inputStream) throws XmlException, IOException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(inputStream, ReducedDerivationControl.type, (XmlOptions) null);
        }

        public static ReducedDerivationControl parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(inputStream, ReducedDerivationControl.type, xmlOptions);
        }

        public static ReducedDerivationControl parse(Reader reader) throws XmlException, IOException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(reader, ReducedDerivationControl.type, (XmlOptions) null);
        }

        public static ReducedDerivationControl parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(reader, ReducedDerivationControl.type, xmlOptions);
        }

        public static ReducedDerivationControl parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ReducedDerivationControl.type, (XmlOptions) null);
        }

        public static ReducedDerivationControl parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, ReducedDerivationControl.type, xmlOptions);
        }

        public static ReducedDerivationControl parse(Node node) throws XmlException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(node, ReducedDerivationControl.type, (XmlOptions) null);
        }

        public static ReducedDerivationControl parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(node, ReducedDerivationControl.type, xmlOptions);
        }

        public static ReducedDerivationControl parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ReducedDerivationControl.type, (XmlOptions) null);
        }

        public static ReducedDerivationControl parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (ReducedDerivationControl) XmlBeans.getContextTypeLoader().parse(xMLInputStream, ReducedDerivationControl.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ReducedDerivationControl;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.ReducedDerivationControl");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$ReducedDerivationControl = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "reducedderivationcontrole1cbtype");
        EXTENSION = DerivationControl.EXTENSION;
        RESTRICTION = DerivationControl.RESTRICTION;
    }
}
