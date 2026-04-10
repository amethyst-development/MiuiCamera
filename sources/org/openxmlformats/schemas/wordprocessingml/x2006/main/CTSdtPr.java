package org.openxmlformats.schemas.wordprocessingml.x2006.main;

import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTSdtPr extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTSdtPr.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "ctsdtpre24dtype");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSdtPr newInstance() {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().newInstance(CTSdtPr.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSdtPr.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTSdtPr parse(File file) throws XmlException, IOException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(file, CTSdtPr.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSdtPr newInstance(XmlOptions xmlOptions) {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().newInstance(CTSdtPr.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTSdtPr.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTSdtPr parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(file, CTSdtPr.type, xmlOptions);
        }

        public static CTSdtPr parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(inputStream, CTSdtPr.type, (XmlOptions) null);
        }

        public static CTSdtPr parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(inputStream, CTSdtPr.type, xmlOptions);
        }

        public static CTSdtPr parse(Reader reader) throws XmlException, IOException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(reader, CTSdtPr.type, (XmlOptions) null);
        }

        public static CTSdtPr parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(reader, CTSdtPr.type, xmlOptions);
        }

        public static CTSdtPr parse(String str) throws XmlException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(str, CTSdtPr.type, (XmlOptions) null);
        }

        public static CTSdtPr parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(str, CTSdtPr.type, xmlOptions);
        }

        public static CTSdtPr parse(URL url) throws XmlException, IOException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(url, CTSdtPr.type, (XmlOptions) null);
        }

        public static CTSdtPr parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(url, CTSdtPr.type, xmlOptions);
        }

        public static CTSdtPr parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSdtPr.type, (XmlOptions) null);
        }

        public static CTSdtPr parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTSdtPr.type, xmlOptions);
        }

        public static CTSdtPr parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSdtPr.type, (XmlOptions) null);
        }

        public static CTSdtPr parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTSdtPr.type, xmlOptions);
        }

        public static CTSdtPr parse(Node node) throws XmlException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(node, CTSdtPr.type, (XmlOptions) null);
        }

        public static CTSdtPr parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSdtPr) XmlBeans.getContextTypeLoader().parse(node, CTSdtPr.type, xmlOptions);
        }
    }

    CTString addNewAlias();

    CTEmpty addNewBibliography();

    CTEmpty addNewCitation();

    CTSdtComboBox addNewComboBox();

    CTDataBinding addNewDataBinding();

    CTSdtDate addNewDate();

    CTSdtDocPart addNewDocPartList();

    CTSdtDocPart addNewDocPartObj();

    CTSdtDropDownList addNewDropDownList();

    CTEmpty addNewEquation();

    CTEmpty addNewGroup();

    CTDecimalNumber addNewId();

    CTLock addNewLock();

    CTEmpty addNewPicture();

    CTPlaceholder addNewPlaceholder();

    CTRPr addNewRPr();

    CTEmpty addNewRichText();

    CTOnOff addNewShowingPlcHdr();

    CTString addNewTag();

    CTOnOff addNewTemporary();

    CTSdtText addNewText();

    CTString getAliasArray(int i10);

    CTString[] getAliasArray();

    List<CTString> getAliasList();

    CTEmpty getBibliographyArray(int i10);

    CTEmpty[] getBibliographyArray();

    List<CTEmpty> getBibliographyList();

    CTEmpty getCitationArray(int i10);

    CTEmpty[] getCitationArray();

    List<CTEmpty> getCitationList();

    CTSdtComboBox getComboBoxArray(int i10);

    CTSdtComboBox[] getComboBoxArray();

    List<CTSdtComboBox> getComboBoxList();

    CTDataBinding getDataBindingArray(int i10);

    CTDataBinding[] getDataBindingArray();

    List<CTDataBinding> getDataBindingList();

    CTSdtDate getDateArray(int i10);

    CTSdtDate[] getDateArray();

    List<CTSdtDate> getDateList();

    CTSdtDocPart getDocPartListArray(int i10);

    CTSdtDocPart[] getDocPartListArray();

    List<CTSdtDocPart> getDocPartListList();

    CTSdtDocPart getDocPartObjArray(int i10);

    CTSdtDocPart[] getDocPartObjArray();

    List<CTSdtDocPart> getDocPartObjList();

    CTSdtDropDownList getDropDownListArray(int i10);

    CTSdtDropDownList[] getDropDownListArray();

    List<CTSdtDropDownList> getDropDownListList();

    CTEmpty getEquationArray(int i10);

    CTEmpty[] getEquationArray();

    List<CTEmpty> getEquationList();

    CTEmpty getGroupArray(int i10);

    CTEmpty[] getGroupArray();

    List<CTEmpty> getGroupList();

    CTDecimalNumber getIdArray(int i10);

    CTDecimalNumber[] getIdArray();

    List<CTDecimalNumber> getIdList();

    CTLock getLockArray(int i10);

    CTLock[] getLockArray();

    List<CTLock> getLockList();

    CTEmpty getPictureArray(int i10);

    CTEmpty[] getPictureArray();

    List<CTEmpty> getPictureList();

    CTPlaceholder getPlaceholderArray(int i10);

    CTPlaceholder[] getPlaceholderArray();

    List<CTPlaceholder> getPlaceholderList();

    CTRPr getRPrArray(int i10);

    CTRPr[] getRPrArray();

    List<CTRPr> getRPrList();

    CTEmpty getRichTextArray(int i10);

    CTEmpty[] getRichTextArray();

    List<CTEmpty> getRichTextList();

    CTOnOff getShowingPlcHdrArray(int i10);

    CTOnOff[] getShowingPlcHdrArray();

    List<CTOnOff> getShowingPlcHdrList();

    CTString getTagArray(int i10);

    CTString[] getTagArray();

    List<CTString> getTagList();

    CTOnOff getTemporaryArray(int i10);

    CTOnOff[] getTemporaryArray();

    List<CTOnOff> getTemporaryList();

    CTSdtText getTextArray(int i10);

    CTSdtText[] getTextArray();

    List<CTSdtText> getTextList();

    CTString insertNewAlias(int i10);

    CTEmpty insertNewBibliography(int i10);

    CTEmpty insertNewCitation(int i10);

    CTSdtComboBox insertNewComboBox(int i10);

    CTDataBinding insertNewDataBinding(int i10);

    CTSdtDate insertNewDate(int i10);

    CTSdtDocPart insertNewDocPartList(int i10);

    CTSdtDocPart insertNewDocPartObj(int i10);

    CTSdtDropDownList insertNewDropDownList(int i10);

    CTEmpty insertNewEquation(int i10);

    CTEmpty insertNewGroup(int i10);

    CTDecimalNumber insertNewId(int i10);

    CTLock insertNewLock(int i10);

    CTEmpty insertNewPicture(int i10);

    CTPlaceholder insertNewPlaceholder(int i10);

    CTRPr insertNewRPr(int i10);

    CTEmpty insertNewRichText(int i10);

    CTOnOff insertNewShowingPlcHdr(int i10);

    CTString insertNewTag(int i10);

    CTOnOff insertNewTemporary(int i10);

    CTSdtText insertNewText(int i10);

    void removeAlias(int i10);

    void removeBibliography(int i10);

    void removeCitation(int i10);

    void removeComboBox(int i10);

    void removeDataBinding(int i10);

    void removeDate(int i10);

    void removeDocPartList(int i10);

    void removeDocPartObj(int i10);

    void removeDropDownList(int i10);

    void removeEquation(int i10);

    void removeGroup(int i10);

    void removeId(int i10);

    void removeLock(int i10);

    void removePicture(int i10);

    void removePlaceholder(int i10);

    void removeRPr(int i10);

    void removeRichText(int i10);

    void removeShowingPlcHdr(int i10);

    void removeTag(int i10);

    void removeTemporary(int i10);

    void removeText(int i10);

    void setAliasArray(int i10, CTString cTString);

    void setAliasArray(CTString[] cTStringArr);

    void setBibliographyArray(int i10, CTEmpty cTEmpty);

    void setBibliographyArray(CTEmpty[] cTEmptyArr);

    void setCitationArray(int i10, CTEmpty cTEmpty);

    void setCitationArray(CTEmpty[] cTEmptyArr);

    void setComboBoxArray(int i10, CTSdtComboBox cTSdtComboBox);

    void setComboBoxArray(CTSdtComboBox[] cTSdtComboBoxArr);

    void setDataBindingArray(int i10, CTDataBinding cTDataBinding);

    void setDataBindingArray(CTDataBinding[] cTDataBindingArr);

    void setDateArray(int i10, CTSdtDate cTSdtDate);

    void setDateArray(CTSdtDate[] cTSdtDateArr);

    void setDocPartListArray(int i10, CTSdtDocPart cTSdtDocPart);

    void setDocPartListArray(CTSdtDocPart[] cTSdtDocPartArr);

    void setDocPartObjArray(int i10, CTSdtDocPart cTSdtDocPart);

    void setDocPartObjArray(CTSdtDocPart[] cTSdtDocPartArr);

    void setDropDownListArray(int i10, CTSdtDropDownList cTSdtDropDownList);

    void setDropDownListArray(CTSdtDropDownList[] cTSdtDropDownListArr);

    void setEquationArray(int i10, CTEmpty cTEmpty);

    void setEquationArray(CTEmpty[] cTEmptyArr);

    void setGroupArray(int i10, CTEmpty cTEmpty);

    void setGroupArray(CTEmpty[] cTEmptyArr);

    void setIdArray(int i10, CTDecimalNumber cTDecimalNumber);

    void setIdArray(CTDecimalNumber[] cTDecimalNumberArr);

    void setLockArray(int i10, CTLock cTLock);

    void setLockArray(CTLock[] cTLockArr);

    void setPictureArray(int i10, CTEmpty cTEmpty);

    void setPictureArray(CTEmpty[] cTEmptyArr);

    void setPlaceholderArray(int i10, CTPlaceholder cTPlaceholder);

    void setPlaceholderArray(CTPlaceholder[] cTPlaceholderArr);

    void setRPrArray(int i10, CTRPr cTRPr);

    void setRPrArray(CTRPr[] cTRPrArr);

    void setRichTextArray(int i10, CTEmpty cTEmpty);

    void setRichTextArray(CTEmpty[] cTEmptyArr);

    void setShowingPlcHdrArray(int i10, CTOnOff cTOnOff);

    void setShowingPlcHdrArray(CTOnOff[] cTOnOffArr);

    void setTagArray(int i10, CTString cTString);

    void setTagArray(CTString[] cTStringArr);

    void setTemporaryArray(int i10, CTOnOff cTOnOff);

    void setTemporaryArray(CTOnOff[] cTOnOffArr);

    void setTextArray(int i10, CTSdtText cTSdtText);

    void setTextArray(CTSdtText[] cTSdtTextArr);

    int sizeOfAliasArray();

    int sizeOfBibliographyArray();

    int sizeOfCitationArray();

    int sizeOfComboBoxArray();

    int sizeOfDataBindingArray();

    int sizeOfDateArray();

    int sizeOfDocPartListArray();

    int sizeOfDocPartObjArray();

    int sizeOfDropDownListArray();

    int sizeOfEquationArray();

    int sizeOfGroupArray();

    int sizeOfIdArray();

    int sizeOfLockArray();

    int sizeOfPictureArray();

    int sizeOfPlaceholderArray();

    int sizeOfRPrArray();

    int sizeOfRichTextArray();

    int sizeOfShowingPlcHdrArray();

    int sizeOfTagArray();

    int sizeOfTemporaryArray();

    int sizeOfTextArray();
}
