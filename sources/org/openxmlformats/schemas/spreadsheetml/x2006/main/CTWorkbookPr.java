package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTWorkbookPr extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTWorkbookPr.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctworkbookpr03a5type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTWorkbookPr newInstance() {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().newInstance(CTWorkbookPr.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTWorkbookPr.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTWorkbookPr parse(File file) throws XmlException, IOException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(file, CTWorkbookPr.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTWorkbookPr newInstance(XmlOptions xmlOptions) {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().newInstance(CTWorkbookPr.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTWorkbookPr.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTWorkbookPr parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(file, CTWorkbookPr.type, xmlOptions);
        }

        public static CTWorkbookPr parse(InputStream inputStream) throws XmlException, IOException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(inputStream, CTWorkbookPr.type, (XmlOptions) null);
        }

        public static CTWorkbookPr parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(inputStream, CTWorkbookPr.type, xmlOptions);
        }

        public static CTWorkbookPr parse(Reader reader) throws XmlException, IOException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(reader, CTWorkbookPr.type, (XmlOptions) null);
        }

        public static CTWorkbookPr parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(reader, CTWorkbookPr.type, xmlOptions);
        }

        public static CTWorkbookPr parse(String str) throws XmlException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(str, CTWorkbookPr.type, (XmlOptions) null);
        }

        public static CTWorkbookPr parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(str, CTWorkbookPr.type, xmlOptions);
        }

        public static CTWorkbookPr parse(URL url) throws XmlException, IOException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(url, CTWorkbookPr.type, (XmlOptions) null);
        }

        public static CTWorkbookPr parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(url, CTWorkbookPr.type, xmlOptions);
        }

        public static CTWorkbookPr parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTWorkbookPr.type, (XmlOptions) null);
        }

        public static CTWorkbookPr parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTWorkbookPr.type, xmlOptions);
        }

        public static CTWorkbookPr parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTWorkbookPr.type, (XmlOptions) null);
        }

        public static CTWorkbookPr parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTWorkbookPr.type, xmlOptions);
        }

        public static CTWorkbookPr parse(Node node) throws XmlException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(node, CTWorkbookPr.type, (XmlOptions) null);
        }

        public static CTWorkbookPr parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTWorkbookPr) XmlBeans.getContextTypeLoader().parse(node, CTWorkbookPr.type, xmlOptions);
        }
    }

    boolean getAllowRefreshQuery();

    boolean getAutoCompressPictures();

    boolean getBackupFile();

    boolean getCheckCompatibility();

    String getCodeName();

    boolean getDate1904();

    long getDefaultThemeVersion();

    boolean getFilterPrivacy();

    boolean getHidePivotFieldList();

    boolean getPromptedSolutions();

    boolean getPublishItems();

    boolean getRefreshAllConnections();

    boolean getSaveExternalLinkValues();

    boolean getShowBorderUnselectedTables();

    boolean getShowInkAnnotation();

    STObjects$Enum getShowObjects();

    boolean getShowPivotChartFilter();

    STUpdateLinks$Enum getUpdateLinks();

    boolean isSetAllowRefreshQuery();

    boolean isSetAutoCompressPictures();

    boolean isSetBackupFile();

    boolean isSetCheckCompatibility();

    boolean isSetCodeName();

    boolean isSetDate1904();

    boolean isSetDefaultThemeVersion();

    boolean isSetFilterPrivacy();

    boolean isSetHidePivotFieldList();

    boolean isSetPromptedSolutions();

    boolean isSetPublishItems();

    boolean isSetRefreshAllConnections();

    boolean isSetSaveExternalLinkValues();

    boolean isSetShowBorderUnselectedTables();

    boolean isSetShowInkAnnotation();

    boolean isSetShowObjects();

    boolean isSetShowPivotChartFilter();

    boolean isSetUpdateLinks();

    void setAllowRefreshQuery(boolean z4);

    void setAutoCompressPictures(boolean z4);

    void setBackupFile(boolean z4);

    void setCheckCompatibility(boolean z4);

    void setCodeName(String str);

    void setDate1904(boolean z4);

    void setDefaultThemeVersion(long j10);

    void setFilterPrivacy(boolean z4);

    void setHidePivotFieldList(boolean z4);

    void setPromptedSolutions(boolean z4);

    void setPublishItems(boolean z4);

    void setRefreshAllConnections(boolean z4);

    void setSaveExternalLinkValues(boolean z4);

    void setShowBorderUnselectedTables(boolean z4);

    void setShowInkAnnotation(boolean z4);

    void setShowObjects(STObjects$Enum sTObjects$Enum);

    void setShowPivotChartFilter(boolean z4);

    void setUpdateLinks(STUpdateLinks$Enum sTUpdateLinks$Enum);

    void unsetAllowRefreshQuery();

    void unsetAutoCompressPictures();

    void unsetBackupFile();

    void unsetCheckCompatibility();

    void unsetCodeName();

    void unsetDate1904();

    void unsetDefaultThemeVersion();

    void unsetFilterPrivacy();

    void unsetHidePivotFieldList();

    void unsetPromptedSolutions();

    void unsetPublishItems();

    void unsetRefreshAllConnections();

    void unsetSaveExternalLinkValues();

    void unsetShowBorderUnselectedTables();

    void unsetShowInkAnnotation();

    void unsetShowObjects();

    void unsetShowPivotChartFilter();

    void unsetUpdateLinks();

    XmlBoolean xgetAllowRefreshQuery();

    XmlBoolean xgetAutoCompressPictures();

    XmlBoolean xgetBackupFile();

    XmlBoolean xgetCheckCompatibility();

    XmlString xgetCodeName();

    XmlBoolean xgetDate1904();

    XmlUnsignedInt xgetDefaultThemeVersion();

    XmlBoolean xgetFilterPrivacy();

    XmlBoolean xgetHidePivotFieldList();

    XmlBoolean xgetPromptedSolutions();

    XmlBoolean xgetPublishItems();

    XmlBoolean xgetRefreshAllConnections();

    XmlBoolean xgetSaveExternalLinkValues();

    XmlBoolean xgetShowBorderUnselectedTables();

    XmlBoolean xgetShowInkAnnotation();

    STObjects xgetShowObjects();

    XmlBoolean xgetShowPivotChartFilter();

    STUpdateLinks xgetUpdateLinks();

    void xsetAllowRefreshQuery(XmlBoolean xmlBoolean);

    void xsetAutoCompressPictures(XmlBoolean xmlBoolean);

    void xsetBackupFile(XmlBoolean xmlBoolean);

    void xsetCheckCompatibility(XmlBoolean xmlBoolean);

    void xsetCodeName(XmlString xmlString);

    void xsetDate1904(XmlBoolean xmlBoolean);

    void xsetDefaultThemeVersion(XmlUnsignedInt xmlUnsignedInt);

    void xsetFilterPrivacy(XmlBoolean xmlBoolean);

    void xsetHidePivotFieldList(XmlBoolean xmlBoolean);

    void xsetPromptedSolutions(XmlBoolean xmlBoolean);

    void xsetPublishItems(XmlBoolean xmlBoolean);

    void xsetRefreshAllConnections(XmlBoolean xmlBoolean);

    void xsetSaveExternalLinkValues(XmlBoolean xmlBoolean);

    void xsetShowBorderUnselectedTables(XmlBoolean xmlBoolean);

    void xsetShowInkAnnotation(XmlBoolean xmlBoolean);

    void xsetShowObjects(STObjects sTObjects);

    void xsetShowPivotChartFilter(XmlBoolean xmlBoolean);

    void xsetUpdateLinks(STUpdateLinks sTUpdateLinks);
}
