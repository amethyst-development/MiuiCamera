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
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextListStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface CTPresentation extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTPresentation.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctpresentation56cbtype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTPresentation newInstance() {
            return (CTPresentation) XmlBeans.getContextTypeLoader().newInstance(CTPresentation.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTPresentation.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTPresentation parse(File file) throws XmlException, IOException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(file, CTPresentation.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTPresentation newInstance(XmlOptions xmlOptions) {
            return (CTPresentation) XmlBeans.getContextTypeLoader().newInstance(CTPresentation.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTPresentation.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTPresentation parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(file, CTPresentation.type, xmlOptions);
        }

        public static CTPresentation parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(inputStream, CTPresentation.type, (XmlOptions) null);
        }

        public static CTPresentation parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(inputStream, CTPresentation.type, xmlOptions);
        }

        public static CTPresentation parse(Reader reader) throws XmlException, IOException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(reader, CTPresentation.type, (XmlOptions) null);
        }

        public static CTPresentation parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(reader, CTPresentation.type, xmlOptions);
        }

        public static CTPresentation parse(String str) throws XmlException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(str, CTPresentation.type, (XmlOptions) null);
        }

        public static CTPresentation parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(str, CTPresentation.type, xmlOptions);
        }

        public static CTPresentation parse(URL url) throws XmlException, IOException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(url, CTPresentation.type, (XmlOptions) null);
        }

        public static CTPresentation parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(url, CTPresentation.type, xmlOptions);
        }

        public static CTPresentation parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTPresentation.type, (XmlOptions) null);
        }

        public static CTPresentation parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTPresentation.type, xmlOptions);
        }

        public static CTPresentation parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTPresentation.type, (XmlOptions) null);
        }

        public static CTPresentation parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTPresentation.type, xmlOptions);
        }

        public static CTPresentation parse(Node node) throws XmlException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(node, CTPresentation.type, (XmlOptions) null);
        }

        public static CTPresentation parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPresentation) XmlBeans.getContextTypeLoader().parse(node, CTPresentation.type, xmlOptions);
        }
    }

    CTCustomerDataList addNewCustDataLst();

    CTCustomShowList addNewCustShowLst();

    CTTextListStyle addNewDefaultTextStyle();

    CTEmbeddedFontList addNewEmbeddedFontLst();

    CTExtensionList addNewExtLst();

    CTHandoutMasterIdList addNewHandoutMasterIdLst();

    CTKinsoku addNewKinsoku();

    CTModifyVerifier addNewModifyVerifier();

    CTNotesMasterIdList addNewNotesMasterIdLst();

    CTPositiveSize2D addNewNotesSz();

    CTPhotoAlbum addNewPhotoAlbum();

    CTSlideIdList addNewSldIdLst();

    CTSlideMasterIdList addNewSldMasterIdLst();

    CTSlideSize addNewSldSz();

    CTSmartTags addNewSmartTags();

    boolean getAutoCompressPictures();

    long getBookmarkIdSeed();

    boolean getCompatMode();

    CTCustomerDataList getCustDataLst();

    CTCustomShowList getCustShowLst();

    CTTextListStyle getDefaultTextStyle();

    boolean getEmbedTrueTypeFonts();

    CTEmbeddedFontList getEmbeddedFontLst();

    CTExtensionList getExtLst();

    int getFirstSlideNum();

    CTHandoutMasterIdList getHandoutMasterIdLst();

    CTKinsoku getKinsoku();

    CTModifyVerifier getModifyVerifier();

    CTNotesMasterIdList getNotesMasterIdLst();

    CTPositiveSize2D getNotesSz();

    CTPhotoAlbum getPhotoAlbum();

    boolean getRemovePersonalInfoOnSave();

    boolean getRtl();

    boolean getSaveSubsetFonts();

    int getServerZoom();

    boolean getShowSpecialPlsOnTitleSld();

    CTSlideIdList getSldIdLst();

    CTSlideMasterIdList getSldMasterIdLst();

    CTSlideSize getSldSz();

    CTSmartTags getSmartTags();

    boolean getStrictFirstAndLastChars();

    boolean isSetAutoCompressPictures();

    boolean isSetBookmarkIdSeed();

    boolean isSetCompatMode();

    boolean isSetCustDataLst();

    boolean isSetCustShowLst();

    boolean isSetDefaultTextStyle();

    boolean isSetEmbedTrueTypeFonts();

    boolean isSetEmbeddedFontLst();

    boolean isSetExtLst();

    boolean isSetFirstSlideNum();

    boolean isSetHandoutMasterIdLst();

    boolean isSetKinsoku();

    boolean isSetModifyVerifier();

    boolean isSetNotesMasterIdLst();

    boolean isSetPhotoAlbum();

    boolean isSetRemovePersonalInfoOnSave();

    boolean isSetRtl();

    boolean isSetSaveSubsetFonts();

    boolean isSetServerZoom();

    boolean isSetShowSpecialPlsOnTitleSld();

    boolean isSetSldIdLst();

    boolean isSetSldMasterIdLst();

    boolean isSetSldSz();

    boolean isSetSmartTags();

    boolean isSetStrictFirstAndLastChars();

    void setAutoCompressPictures(boolean z4);

    void setBookmarkIdSeed(long j10);

    void setCompatMode(boolean z4);

    void setCustDataLst(CTCustomerDataList cTCustomerDataList);

    void setCustShowLst(CTCustomShowList cTCustomShowList);

    void setDefaultTextStyle(CTTextListStyle cTTextListStyle);

    void setEmbedTrueTypeFonts(boolean z4);

    void setEmbeddedFontLst(CTEmbeddedFontList cTEmbeddedFontList);

    void setExtLst(CTExtensionList cTExtensionList);

    void setFirstSlideNum(int i10);

    void setHandoutMasterIdLst(CTHandoutMasterIdList cTHandoutMasterIdList);

    void setKinsoku(CTKinsoku cTKinsoku);

    void setModifyVerifier(CTModifyVerifier cTModifyVerifier);

    void setNotesMasterIdLst(CTNotesMasterIdList cTNotesMasterIdList);

    void setNotesSz(CTPositiveSize2D cTPositiveSize2D);

    void setPhotoAlbum(CTPhotoAlbum cTPhotoAlbum);

    void setRemovePersonalInfoOnSave(boolean z4);

    void setRtl(boolean z4);

    void setSaveSubsetFonts(boolean z4);

    void setServerZoom(int i10);

    void setShowSpecialPlsOnTitleSld(boolean z4);

    void setSldIdLst(CTSlideIdList cTSlideIdList);

    void setSldMasterIdLst(CTSlideMasterIdList cTSlideMasterIdList);

    void setSldSz(CTSlideSize cTSlideSize);

    void setSmartTags(CTSmartTags cTSmartTags);

    void setStrictFirstAndLastChars(boolean z4);

    void unsetAutoCompressPictures();

    void unsetBookmarkIdSeed();

    void unsetCompatMode();

    void unsetCustDataLst();

    void unsetCustShowLst();

    void unsetDefaultTextStyle();

    void unsetEmbedTrueTypeFonts();

    void unsetEmbeddedFontLst();

    void unsetExtLst();

    void unsetFirstSlideNum();

    void unsetHandoutMasterIdLst();

    void unsetKinsoku();

    void unsetModifyVerifier();

    void unsetNotesMasterIdLst();

    void unsetPhotoAlbum();

    void unsetRemovePersonalInfoOnSave();

    void unsetRtl();

    void unsetSaveSubsetFonts();

    void unsetServerZoom();

    void unsetShowSpecialPlsOnTitleSld();

    void unsetSldIdLst();

    void unsetSldMasterIdLst();

    void unsetSldSz();

    void unsetSmartTags();

    void unsetStrictFirstAndLastChars();

    XmlBoolean xgetAutoCompressPictures();

    STBookmarkIdSeed xgetBookmarkIdSeed();

    XmlBoolean xgetCompatMode();

    XmlBoolean xgetEmbedTrueTypeFonts();

    XmlInt xgetFirstSlideNum();

    XmlBoolean xgetRemovePersonalInfoOnSave();

    XmlBoolean xgetRtl();

    XmlBoolean xgetSaveSubsetFonts();

    STPercentage xgetServerZoom();

    XmlBoolean xgetShowSpecialPlsOnTitleSld();

    XmlBoolean xgetStrictFirstAndLastChars();

    void xsetAutoCompressPictures(XmlBoolean xmlBoolean);

    void xsetBookmarkIdSeed(STBookmarkIdSeed sTBookmarkIdSeed);

    void xsetCompatMode(XmlBoolean xmlBoolean);

    void xsetEmbedTrueTypeFonts(XmlBoolean xmlBoolean);

    void xsetFirstSlideNum(XmlInt xmlInt);

    void xsetRemovePersonalInfoOnSave(XmlBoolean xmlBoolean);

    void xsetRtl(XmlBoolean xmlBoolean);

    void xsetSaveSubsetFonts(XmlBoolean xmlBoolean);

    void xsetServerZoom(STPercentage sTPercentage);

    void xsetShowSpecialPlsOnTitleSld(XmlBoolean xmlBoolean);

    void xsetStrictFirstAndLastChars(XmlBoolean xmlBoolean);
}
