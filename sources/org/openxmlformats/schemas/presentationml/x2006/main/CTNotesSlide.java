package org.openxmlformats.schemas.presentationml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMappingOverride;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface CTNotesSlide extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTNotesSlide.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctnotesslideab75type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTNotesSlide newInstance() {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().newInstance(CTNotesSlide.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTNotesSlide.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTNotesSlide parse(File file) throws XmlException, IOException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(file, CTNotesSlide.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTNotesSlide newInstance(XmlOptions xmlOptions) {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().newInstance(CTNotesSlide.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTNotesSlide.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTNotesSlide parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(file, CTNotesSlide.type, xmlOptions);
        }

        public static CTNotesSlide parse(InputStream inputStream) throws XmlException, IOException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(inputStream, CTNotesSlide.type, (XmlOptions) null);
        }

        public static CTNotesSlide parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(inputStream, CTNotesSlide.type, xmlOptions);
        }

        public static CTNotesSlide parse(Reader reader) throws XmlException, IOException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(reader, CTNotesSlide.type, (XmlOptions) null);
        }

        public static CTNotesSlide parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(reader, CTNotesSlide.type, xmlOptions);
        }

        public static CTNotesSlide parse(String str) throws XmlException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(str, CTNotesSlide.type, (XmlOptions) null);
        }

        public static CTNotesSlide parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(str, CTNotesSlide.type, xmlOptions);
        }

        public static CTNotesSlide parse(URL url) throws XmlException, IOException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(url, CTNotesSlide.type, (XmlOptions) null);
        }

        public static CTNotesSlide parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(url, CTNotesSlide.type, xmlOptions);
        }

        public static CTNotesSlide parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTNotesSlide.type, (XmlOptions) null);
        }

        public static CTNotesSlide parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTNotesSlide.type, xmlOptions);
        }

        public static CTNotesSlide parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTNotesSlide.type, (XmlOptions) null);
        }

        public static CTNotesSlide parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTNotesSlide.type, xmlOptions);
        }

        public static CTNotesSlide parse(Node node) throws XmlException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(node, CTNotesSlide.type, (XmlOptions) null);
        }

        public static CTNotesSlide parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTNotesSlide) XmlBeans.getContextTypeLoader().parse(node, CTNotesSlide.type, xmlOptions);
        }
    }

    CTCommonSlideData addNewCSld();

    CTColorMappingOverride addNewClrMapOvr();

    CTExtensionListModify addNewExtLst();

    CTCommonSlideData getCSld();

    CTColorMappingOverride getClrMapOvr();

    CTExtensionListModify getExtLst();

    boolean getShowMasterPhAnim();

    boolean getShowMasterSp();

    boolean isSetClrMapOvr();

    boolean isSetExtLst();

    boolean isSetShowMasterPhAnim();

    boolean isSetShowMasterSp();

    void setCSld(CTCommonSlideData cTCommonSlideData);

    void setClrMapOvr(CTColorMappingOverride cTColorMappingOverride);

    void setExtLst(CTExtensionListModify cTExtensionListModify);

    void setShowMasterPhAnim(boolean z4);

    void setShowMasterSp(boolean z4);

    void unsetClrMapOvr();

    void unsetExtLst();

    void unsetShowMasterPhAnim();

    void unsetShowMasterSp();

    XmlBoolean xgetShowMasterPhAnim();

    XmlBoolean xgetShowMasterSp();

    void xsetShowMasterPhAnim(XmlBoolean xmlBoolean);

    void xsetShowMasterSp(XmlBoolean xmlBoolean);
}
