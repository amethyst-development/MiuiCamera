package org.openxmlformats.schemas.drawingml.x2006.main;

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

/* JADX INFO: loaded from: classes6.dex */
public interface CTAlphaModulateFixedEffect extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTAlphaModulateFixedEffect.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctalphamodulatefixedeffect9769type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAlphaModulateFixedEffect newInstance() {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().newInstance(CTAlphaModulateFixedEffect.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAlphaModulateFixedEffect.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTAlphaModulateFixedEffect parse(File file) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(file, CTAlphaModulateFixedEffect.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAlphaModulateFixedEffect newInstance(XmlOptions xmlOptions) {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().newInstance(CTAlphaModulateFixedEffect.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTAlphaModulateFixedEffect.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTAlphaModulateFixedEffect parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(file, CTAlphaModulateFixedEffect.type, xmlOptions);
        }

        public static CTAlphaModulateFixedEffect parse(InputStream inputStream) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(inputStream, CTAlphaModulateFixedEffect.type, (XmlOptions) null);
        }

        public static CTAlphaModulateFixedEffect parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(inputStream, CTAlphaModulateFixedEffect.type, xmlOptions);
        }

        public static CTAlphaModulateFixedEffect parse(Reader reader) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(reader, CTAlphaModulateFixedEffect.type, (XmlOptions) null);
        }

        public static CTAlphaModulateFixedEffect parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(reader, CTAlphaModulateFixedEffect.type, xmlOptions);
        }

        public static CTAlphaModulateFixedEffect parse(String str) throws XmlException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(str, CTAlphaModulateFixedEffect.type, (XmlOptions) null);
        }

        public static CTAlphaModulateFixedEffect parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(str, CTAlphaModulateFixedEffect.type, xmlOptions);
        }

        public static CTAlphaModulateFixedEffect parse(URL url) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(url, CTAlphaModulateFixedEffect.type, (XmlOptions) null);
        }

        public static CTAlphaModulateFixedEffect parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(url, CTAlphaModulateFixedEffect.type, xmlOptions);
        }

        public static CTAlphaModulateFixedEffect parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAlphaModulateFixedEffect.type, (XmlOptions) null);
        }

        public static CTAlphaModulateFixedEffect parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTAlphaModulateFixedEffect.type, xmlOptions);
        }

        public static CTAlphaModulateFixedEffect parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAlphaModulateFixedEffect.type, (XmlOptions) null);
        }

        public static CTAlphaModulateFixedEffect parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTAlphaModulateFixedEffect.type, xmlOptions);
        }

        public static CTAlphaModulateFixedEffect parse(Node node) throws XmlException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(node, CTAlphaModulateFixedEffect.type, (XmlOptions) null);
        }

        public static CTAlphaModulateFixedEffect parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTAlphaModulateFixedEffect) XmlBeans.getContextTypeLoader().parse(node, CTAlphaModulateFixedEffect.type, xmlOptions);
        }
    }

    int getAmt();

    boolean isSetAmt();

    void setAmt(int i10);

    void unsetAmt();

    STPositivePercentage xgetAmt();

    void xsetAmt(STPositivePercentage sTPositivePercentage);
}
