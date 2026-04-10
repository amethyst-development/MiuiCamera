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
public interface CTSolidColorFillProperties extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTSolidColorFillProperties.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctsolidcolorfillproperties9cc9type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSolidColorFillProperties newInstance() {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().newInstance(CTSolidColorFillProperties.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSolidColorFillProperties.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSolidColorFillProperties parse(File file) throws XmlException, IOException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(file, CTSolidColorFillProperties.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSolidColorFillProperties newInstance(XmlOptions xmlOptions) {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().newInstance(CTSolidColorFillProperties.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSolidColorFillProperties.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSolidColorFillProperties parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(file, CTSolidColorFillProperties.type, xmlOptions);
        }

        public static CTSolidColorFillProperties parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(inputStream, CTSolidColorFillProperties.type, (XmlOptions) null);
        }

        public static CTSolidColorFillProperties parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(inputStream, CTSolidColorFillProperties.type, xmlOptions);
        }

        public static CTSolidColorFillProperties parse(Reader reader) throws XmlException, IOException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(reader, CTSolidColorFillProperties.type, (XmlOptions) null);
        }

        public static CTSolidColorFillProperties parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(reader, CTSolidColorFillProperties.type, xmlOptions);
        }

        public static CTSolidColorFillProperties parse(String str) throws XmlException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(str, CTSolidColorFillProperties.type, (XmlOptions) null);
        }

        public static CTSolidColorFillProperties parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(str, CTSolidColorFillProperties.type, xmlOptions);
        }

        public static CTSolidColorFillProperties parse(URL url) throws XmlException, IOException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(url, CTSolidColorFillProperties.type, (XmlOptions) null);
        }

        public static CTSolidColorFillProperties parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(url, CTSolidColorFillProperties.type, xmlOptions);
        }

        public static CTSolidColorFillProperties parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSolidColorFillProperties.type, (XmlOptions) null);
        }

        public static CTSolidColorFillProperties parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSolidColorFillProperties.type, xmlOptions);
        }

        public static CTSolidColorFillProperties parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSolidColorFillProperties.type, (XmlOptions) null);
        }

        public static CTSolidColorFillProperties parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSolidColorFillProperties.type, xmlOptions);
        }

        public static CTSolidColorFillProperties parse(Node node) throws XmlException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(node, CTSolidColorFillProperties.type, (XmlOptions) null);
        }

        public static CTSolidColorFillProperties parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSolidColorFillProperties) XmlBeans.getContextTypeLoader().parse(node, CTSolidColorFillProperties.type, xmlOptions);
        }
    }

    CTHslColor addNewHslClr();

    CTPresetColor addNewPrstClr();

    CTSchemeColor addNewSchemeClr();

    CTScRgbColor addNewScrgbClr();

    CTSRgbColor addNewSrgbClr();

    CTSystemColor addNewSysClr();

    CTHslColor getHslClr();

    CTPresetColor getPrstClr();

    CTSchemeColor getSchemeClr();

    CTScRgbColor getScrgbClr();

    CTSRgbColor getSrgbClr();

    CTSystemColor getSysClr();

    boolean isSetHslClr();

    boolean isSetPrstClr();

    boolean isSetSchemeClr();

    boolean isSetScrgbClr();

    boolean isSetSrgbClr();

    boolean isSetSysClr();

    void setHslClr(CTHslColor cTHslColor);

    void setPrstClr(CTPresetColor cTPresetColor);

    void setSchemeClr(CTSchemeColor cTSchemeColor);

    void setScrgbClr(CTScRgbColor cTScRgbColor);

    void setSrgbClr(CTSRgbColor cTSRgbColor);

    void setSysClr(CTSystemColor cTSystemColor);

    void unsetHslClr();

    void unsetPrstClr();

    void unsetSchemeClr();

    void unsetScrgbClr();

    void unsetSrgbClr();

    void unsetSysClr();
}
