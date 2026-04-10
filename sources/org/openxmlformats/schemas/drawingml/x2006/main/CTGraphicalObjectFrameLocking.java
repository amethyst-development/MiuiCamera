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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes6.dex */
public interface CTGraphicalObjectFrameLocking extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTGraphicalObjectFrameLocking.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctgraphicalobjectframelocking42adtype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTGraphicalObjectFrameLocking newInstance() {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().newInstance(CTGraphicalObjectFrameLocking.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTGraphicalObjectFrameLocking.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTGraphicalObjectFrameLocking parse(File file) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(file, CTGraphicalObjectFrameLocking.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTGraphicalObjectFrameLocking newInstance(XmlOptions xmlOptions) {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().newInstance(CTGraphicalObjectFrameLocking.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTGraphicalObjectFrameLocking.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTGraphicalObjectFrameLocking parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(file, CTGraphicalObjectFrameLocking.type, xmlOptions);
        }

        public static CTGraphicalObjectFrameLocking parse(InputStream inputStream) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(inputStream, CTGraphicalObjectFrameLocking.type, (XmlOptions) null);
        }

        public static CTGraphicalObjectFrameLocking parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(inputStream, CTGraphicalObjectFrameLocking.type, xmlOptions);
        }

        public static CTGraphicalObjectFrameLocking parse(Reader reader) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(reader, CTGraphicalObjectFrameLocking.type, (XmlOptions) null);
        }

        public static CTGraphicalObjectFrameLocking parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(reader, CTGraphicalObjectFrameLocking.type, xmlOptions);
        }

        public static CTGraphicalObjectFrameLocking parse(String str) throws XmlException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(str, CTGraphicalObjectFrameLocking.type, (XmlOptions) null);
        }

        public static CTGraphicalObjectFrameLocking parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(str, CTGraphicalObjectFrameLocking.type, xmlOptions);
        }

        public static CTGraphicalObjectFrameLocking parse(URL url) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(url, CTGraphicalObjectFrameLocking.type, (XmlOptions) null);
        }

        public static CTGraphicalObjectFrameLocking parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(url, CTGraphicalObjectFrameLocking.type, xmlOptions);
        }

        public static CTGraphicalObjectFrameLocking parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTGraphicalObjectFrameLocking.type, (XmlOptions) null);
        }

        public static CTGraphicalObjectFrameLocking parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTGraphicalObjectFrameLocking.type, xmlOptions);
        }

        public static CTGraphicalObjectFrameLocking parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTGraphicalObjectFrameLocking.type, (XmlOptions) null);
        }

        public static CTGraphicalObjectFrameLocking parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTGraphicalObjectFrameLocking.type, xmlOptions);
        }

        public static CTGraphicalObjectFrameLocking parse(Node node) throws XmlException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(node, CTGraphicalObjectFrameLocking.type, (XmlOptions) null);
        }

        public static CTGraphicalObjectFrameLocking parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTGraphicalObjectFrameLocking) XmlBeans.getContextTypeLoader().parse(node, CTGraphicalObjectFrameLocking.type, xmlOptions);
        }
    }

    CTOfficeArtExtensionList addNewExtLst();

    CTOfficeArtExtensionList getExtLst();

    boolean getNoChangeAspect();

    boolean getNoDrilldown();

    boolean getNoGrp();

    boolean getNoMove();

    boolean getNoResize();

    boolean getNoSelect();

    boolean isSetExtLst();

    boolean isSetNoChangeAspect();

    boolean isSetNoDrilldown();

    boolean isSetNoGrp();

    boolean isSetNoMove();

    boolean isSetNoResize();

    boolean isSetNoSelect();

    void setExtLst(CTOfficeArtExtensionList cTOfficeArtExtensionList);

    void setNoChangeAspect(boolean z4);

    void setNoDrilldown(boolean z4);

    void setNoGrp(boolean z4);

    void setNoMove(boolean z4);

    void setNoResize(boolean z4);

    void setNoSelect(boolean z4);

    void unsetExtLst();

    void unsetNoChangeAspect();

    void unsetNoDrilldown();

    void unsetNoGrp();

    void unsetNoMove();

    void unsetNoResize();

    void unsetNoSelect();

    XmlBoolean xgetNoChangeAspect();

    XmlBoolean xgetNoDrilldown();

    XmlBoolean xgetNoGrp();

    XmlBoolean xgetNoMove();

    XmlBoolean xgetNoResize();

    XmlBoolean xgetNoSelect();

    void xsetNoChangeAspect(XmlBoolean xmlBoolean);

    void xsetNoDrilldown(XmlBoolean xmlBoolean);

    void xsetNoGrp(XmlBoolean xmlBoolean);

    void xsetNoMove(XmlBoolean xmlBoolean);

    void xsetNoResize(XmlBoolean xmlBoolean);

    void xsetNoSelect(XmlBoolean xmlBoolean);
}
