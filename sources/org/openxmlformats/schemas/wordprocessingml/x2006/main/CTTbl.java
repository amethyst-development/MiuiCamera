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
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMath;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMathPara;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface CTTbl extends XmlObject {
    public static final SchemaType type = (SchemaType) M.i(CTTbl.class, "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707", "cttblc014type");

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTbl newInstance() {
            return (CTTbl) XmlBeans.getContextTypeLoader().newInstance(CTTbl.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTbl.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static CTTbl parse(File file) throws XmlException, IOException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(file, CTTbl.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTbl newInstance(XmlOptions xmlOptions) {
            return (CTTbl) XmlBeans.getContextTypeLoader().newInstance(CTTbl.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, CTTbl.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static CTTbl parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(file, CTTbl.type, xmlOptions);
        }

        public static CTTbl parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(inputStream, CTTbl.type, (XmlOptions) null);
        }

        public static CTTbl parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(inputStream, CTTbl.type, xmlOptions);
        }

        public static CTTbl parse(Reader reader) throws XmlException, IOException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(reader, CTTbl.type, (XmlOptions) null);
        }

        public static CTTbl parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(reader, CTTbl.type, xmlOptions);
        }

        public static CTTbl parse(String str) throws XmlException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(str, CTTbl.type, (XmlOptions) null);
        }

        public static CTTbl parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(str, CTTbl.type, xmlOptions);
        }

        public static CTTbl parse(URL url) throws XmlException, IOException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(url, CTTbl.type, (XmlOptions) null);
        }

        public static CTTbl parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(url, CTTbl.type, xmlOptions);
        }

        public static CTTbl parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTbl.type, (XmlOptions) null);
        }

        public static CTTbl parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, CTTbl.type, xmlOptions);
        }

        public static CTTbl parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTbl.type, (XmlOptions) null);
        }

        public static CTTbl parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(xMLInputStream, CTTbl.type, xmlOptions);
        }

        public static CTTbl parse(Node node) throws XmlException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(node, CTTbl.type, (XmlOptions) null);
        }

        public static CTTbl parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTbl) XmlBeans.getContextTypeLoader().parse(node, CTTbl.type, xmlOptions);
        }
    }

    CTMarkupRange addNewBookmarkEnd();

    CTBookmark addNewBookmarkStart();

    CTMarkupRange addNewCommentRangeEnd();

    CTMarkupRange addNewCommentRangeStart();

    CTCustomXmlRow addNewCustomXml();

    CTMarkup addNewCustomXmlDelRangeEnd();

    CTTrackChange addNewCustomXmlDelRangeStart();

    CTMarkup addNewCustomXmlInsRangeEnd();

    CTTrackChange addNewCustomXmlInsRangeStart();

    CTMarkup addNewCustomXmlMoveFromRangeEnd();

    CTTrackChange addNewCustomXmlMoveFromRangeStart();

    CTMarkup addNewCustomXmlMoveToRangeEnd();

    CTTrackChange addNewCustomXmlMoveToRangeStart();

    CTRunTrackChange addNewDel();

    CTRunTrackChange addNewIns();

    CTRunTrackChange addNewMoveFrom();

    CTMarkupRange addNewMoveFromRangeEnd();

    CTMoveBookmark addNewMoveFromRangeStart();

    CTRunTrackChange addNewMoveTo();

    CTMarkupRange addNewMoveToRangeEnd();

    CTMoveBookmark addNewMoveToRangeStart();

    CTOMath addNewOMath();

    CTOMathPara addNewOMathPara();

    CTPerm addNewPermEnd();

    CTPermStart addNewPermStart();

    CTProofErr addNewProofErr();

    CTSdtRow addNewSdt();

    CTTblGrid addNewTblGrid();

    CTTblPr addNewTblPr();

    CTRow addNewTr();

    CTMarkupRange getBookmarkEndArray(int i10);

    CTMarkupRange[] getBookmarkEndArray();

    List<CTMarkupRange> getBookmarkEndList();

    CTBookmark getBookmarkStartArray(int i10);

    CTBookmark[] getBookmarkStartArray();

    List<CTBookmark> getBookmarkStartList();

    CTMarkupRange getCommentRangeEndArray(int i10);

    CTMarkupRange[] getCommentRangeEndArray();

    List<CTMarkupRange> getCommentRangeEndList();

    CTMarkupRange getCommentRangeStartArray(int i10);

    CTMarkupRange[] getCommentRangeStartArray();

    List<CTMarkupRange> getCommentRangeStartList();

    CTCustomXmlRow getCustomXmlArray(int i10);

    CTCustomXmlRow[] getCustomXmlArray();

    CTMarkup getCustomXmlDelRangeEndArray(int i10);

    CTMarkup[] getCustomXmlDelRangeEndArray();

    List<CTMarkup> getCustomXmlDelRangeEndList();

    CTTrackChange getCustomXmlDelRangeStartArray(int i10);

    CTTrackChange[] getCustomXmlDelRangeStartArray();

    List<CTTrackChange> getCustomXmlDelRangeStartList();

    CTMarkup getCustomXmlInsRangeEndArray(int i10);

    CTMarkup[] getCustomXmlInsRangeEndArray();

    List<CTMarkup> getCustomXmlInsRangeEndList();

    CTTrackChange getCustomXmlInsRangeStartArray(int i10);

    CTTrackChange[] getCustomXmlInsRangeStartArray();

    List<CTTrackChange> getCustomXmlInsRangeStartList();

    List<CTCustomXmlRow> getCustomXmlList();

    CTMarkup getCustomXmlMoveFromRangeEndArray(int i10);

    CTMarkup[] getCustomXmlMoveFromRangeEndArray();

    List<CTMarkup> getCustomXmlMoveFromRangeEndList();

    CTTrackChange getCustomXmlMoveFromRangeStartArray(int i10);

    CTTrackChange[] getCustomXmlMoveFromRangeStartArray();

    List<CTTrackChange> getCustomXmlMoveFromRangeStartList();

    CTMarkup getCustomXmlMoveToRangeEndArray(int i10);

    CTMarkup[] getCustomXmlMoveToRangeEndArray();

    List<CTMarkup> getCustomXmlMoveToRangeEndList();

    CTTrackChange getCustomXmlMoveToRangeStartArray(int i10);

    CTTrackChange[] getCustomXmlMoveToRangeStartArray();

    List<CTTrackChange> getCustomXmlMoveToRangeStartList();

    CTRunTrackChange getDelArray(int i10);

    CTRunTrackChange[] getDelArray();

    List<CTRunTrackChange> getDelList();

    CTRunTrackChange getInsArray(int i10);

    CTRunTrackChange[] getInsArray();

    List<CTRunTrackChange> getInsList();

    CTRunTrackChange getMoveFromArray(int i10);

    CTRunTrackChange[] getMoveFromArray();

    List<CTRunTrackChange> getMoveFromList();

    CTMarkupRange getMoveFromRangeEndArray(int i10);

    CTMarkupRange[] getMoveFromRangeEndArray();

    List<CTMarkupRange> getMoveFromRangeEndList();

    CTMoveBookmark getMoveFromRangeStartArray(int i10);

    CTMoveBookmark[] getMoveFromRangeStartArray();

    List<CTMoveBookmark> getMoveFromRangeStartList();

    CTRunTrackChange getMoveToArray(int i10);

    CTRunTrackChange[] getMoveToArray();

    List<CTRunTrackChange> getMoveToList();

    CTMarkupRange getMoveToRangeEndArray(int i10);

    CTMarkupRange[] getMoveToRangeEndArray();

    List<CTMarkupRange> getMoveToRangeEndList();

    CTMoveBookmark getMoveToRangeStartArray(int i10);

    CTMoveBookmark[] getMoveToRangeStartArray();

    List<CTMoveBookmark> getMoveToRangeStartList();

    CTOMath getOMathArray(int i10);

    CTOMath[] getOMathArray();

    List<CTOMath> getOMathList();

    CTOMathPara getOMathParaArray(int i10);

    CTOMathPara[] getOMathParaArray();

    List<CTOMathPara> getOMathParaList();

    CTPerm getPermEndArray(int i10);

    CTPerm[] getPermEndArray();

    List<CTPerm> getPermEndList();

    CTPermStart getPermStartArray(int i10);

    CTPermStart[] getPermStartArray();

    List<CTPermStart> getPermStartList();

    CTProofErr getProofErrArray(int i10);

    CTProofErr[] getProofErrArray();

    List<CTProofErr> getProofErrList();

    CTSdtRow getSdtArray(int i10);

    CTSdtRow[] getSdtArray();

    List<CTSdtRow> getSdtList();

    CTTblGrid getTblGrid();

    CTTblPr getTblPr();

    CTRow getTrArray(int i10);

    CTRow[] getTrArray();

    List<CTRow> getTrList();

    CTMarkupRange insertNewBookmarkEnd(int i10);

    CTBookmark insertNewBookmarkStart(int i10);

    CTMarkupRange insertNewCommentRangeEnd(int i10);

    CTMarkupRange insertNewCommentRangeStart(int i10);

    CTCustomXmlRow insertNewCustomXml(int i10);

    CTMarkup insertNewCustomXmlDelRangeEnd(int i10);

    CTTrackChange insertNewCustomXmlDelRangeStart(int i10);

    CTMarkup insertNewCustomXmlInsRangeEnd(int i10);

    CTTrackChange insertNewCustomXmlInsRangeStart(int i10);

    CTMarkup insertNewCustomXmlMoveFromRangeEnd(int i10);

    CTTrackChange insertNewCustomXmlMoveFromRangeStart(int i10);

    CTMarkup insertNewCustomXmlMoveToRangeEnd(int i10);

    CTTrackChange insertNewCustomXmlMoveToRangeStart(int i10);

    CTRunTrackChange insertNewDel(int i10);

    CTRunTrackChange insertNewIns(int i10);

    CTRunTrackChange insertNewMoveFrom(int i10);

    CTMarkupRange insertNewMoveFromRangeEnd(int i10);

    CTMoveBookmark insertNewMoveFromRangeStart(int i10);

    CTRunTrackChange insertNewMoveTo(int i10);

    CTMarkupRange insertNewMoveToRangeEnd(int i10);

    CTMoveBookmark insertNewMoveToRangeStart(int i10);

    CTOMath insertNewOMath(int i10);

    CTOMathPara insertNewOMathPara(int i10);

    CTPerm insertNewPermEnd(int i10);

    CTPermStart insertNewPermStart(int i10);

    CTProofErr insertNewProofErr(int i10);

    CTSdtRow insertNewSdt(int i10);

    CTRow insertNewTr(int i10);

    void removeBookmarkEnd(int i10);

    void removeBookmarkStart(int i10);

    void removeCommentRangeEnd(int i10);

    void removeCommentRangeStart(int i10);

    void removeCustomXml(int i10);

    void removeCustomXmlDelRangeEnd(int i10);

    void removeCustomXmlDelRangeStart(int i10);

    void removeCustomXmlInsRangeEnd(int i10);

    void removeCustomXmlInsRangeStart(int i10);

    void removeCustomXmlMoveFromRangeEnd(int i10);

    void removeCustomXmlMoveFromRangeStart(int i10);

    void removeCustomXmlMoveToRangeEnd(int i10);

    void removeCustomXmlMoveToRangeStart(int i10);

    void removeDel(int i10);

    void removeIns(int i10);

    void removeMoveFrom(int i10);

    void removeMoveFromRangeEnd(int i10);

    void removeMoveFromRangeStart(int i10);

    void removeMoveTo(int i10);

    void removeMoveToRangeEnd(int i10);

    void removeMoveToRangeStart(int i10);

    void removeOMath(int i10);

    void removeOMathPara(int i10);

    void removePermEnd(int i10);

    void removePermStart(int i10);

    void removeProofErr(int i10);

    void removeSdt(int i10);

    void removeTr(int i10);

    void setBookmarkEndArray(int i10, CTMarkupRange cTMarkupRange);

    void setBookmarkEndArray(CTMarkupRange[] cTMarkupRangeArr);

    void setBookmarkStartArray(int i10, CTBookmark cTBookmark);

    void setBookmarkStartArray(CTBookmark[] cTBookmarkArr);

    void setCommentRangeEndArray(int i10, CTMarkupRange cTMarkupRange);

    void setCommentRangeEndArray(CTMarkupRange[] cTMarkupRangeArr);

    void setCommentRangeStartArray(int i10, CTMarkupRange cTMarkupRange);

    void setCommentRangeStartArray(CTMarkupRange[] cTMarkupRangeArr);

    void setCustomXmlArray(int i10, CTCustomXmlRow cTCustomXmlRow);

    void setCustomXmlArray(CTCustomXmlRow[] cTCustomXmlRowArr);

    void setCustomXmlDelRangeEndArray(int i10, CTMarkup cTMarkup);

    void setCustomXmlDelRangeEndArray(CTMarkup[] cTMarkupArr);

    void setCustomXmlDelRangeStartArray(int i10, CTTrackChange cTTrackChange);

    void setCustomXmlDelRangeStartArray(CTTrackChange[] cTTrackChangeArr);

    void setCustomXmlInsRangeEndArray(int i10, CTMarkup cTMarkup);

    void setCustomXmlInsRangeEndArray(CTMarkup[] cTMarkupArr);

    void setCustomXmlInsRangeStartArray(int i10, CTTrackChange cTTrackChange);

    void setCustomXmlInsRangeStartArray(CTTrackChange[] cTTrackChangeArr);

    void setCustomXmlMoveFromRangeEndArray(int i10, CTMarkup cTMarkup);

    void setCustomXmlMoveFromRangeEndArray(CTMarkup[] cTMarkupArr);

    void setCustomXmlMoveFromRangeStartArray(int i10, CTTrackChange cTTrackChange);

    void setCustomXmlMoveFromRangeStartArray(CTTrackChange[] cTTrackChangeArr);

    void setCustomXmlMoveToRangeEndArray(int i10, CTMarkup cTMarkup);

    void setCustomXmlMoveToRangeEndArray(CTMarkup[] cTMarkupArr);

    void setCustomXmlMoveToRangeStartArray(int i10, CTTrackChange cTTrackChange);

    void setCustomXmlMoveToRangeStartArray(CTTrackChange[] cTTrackChangeArr);

    void setDelArray(int i10, CTRunTrackChange cTRunTrackChange);

    void setDelArray(CTRunTrackChange[] cTRunTrackChangeArr);

    void setInsArray(int i10, CTRunTrackChange cTRunTrackChange);

    void setInsArray(CTRunTrackChange[] cTRunTrackChangeArr);

    void setMoveFromArray(int i10, CTRunTrackChange cTRunTrackChange);

    void setMoveFromArray(CTRunTrackChange[] cTRunTrackChangeArr);

    void setMoveFromRangeEndArray(int i10, CTMarkupRange cTMarkupRange);

    void setMoveFromRangeEndArray(CTMarkupRange[] cTMarkupRangeArr);

    void setMoveFromRangeStartArray(int i10, CTMoveBookmark cTMoveBookmark);

    void setMoveFromRangeStartArray(CTMoveBookmark[] cTMoveBookmarkArr);

    void setMoveToArray(int i10, CTRunTrackChange cTRunTrackChange);

    void setMoveToArray(CTRunTrackChange[] cTRunTrackChangeArr);

    void setMoveToRangeEndArray(int i10, CTMarkupRange cTMarkupRange);

    void setMoveToRangeEndArray(CTMarkupRange[] cTMarkupRangeArr);

    void setMoveToRangeStartArray(int i10, CTMoveBookmark cTMoveBookmark);

    void setMoveToRangeStartArray(CTMoveBookmark[] cTMoveBookmarkArr);

    void setOMathArray(int i10, CTOMath cTOMath);

    void setOMathArray(CTOMath[] cTOMathArr);

    void setOMathParaArray(int i10, CTOMathPara cTOMathPara);

    void setOMathParaArray(CTOMathPara[] cTOMathParaArr);

    void setPermEndArray(int i10, CTPerm cTPerm);

    void setPermEndArray(CTPerm[] cTPermArr);

    void setPermStartArray(int i10, CTPermStart cTPermStart);

    void setPermStartArray(CTPermStart[] cTPermStartArr);

    void setProofErrArray(int i10, CTProofErr cTProofErr);

    void setProofErrArray(CTProofErr[] cTProofErrArr);

    void setSdtArray(int i10, CTSdtRow cTSdtRow);

    void setSdtArray(CTSdtRow[] cTSdtRowArr);

    void setTblGrid(CTTblGrid cTTblGrid);

    void setTblPr(CTTblPr cTTblPr);

    void setTrArray(int i10, CTRow cTRow);

    void setTrArray(CTRow[] cTRowArr);

    int sizeOfBookmarkEndArray();

    int sizeOfBookmarkStartArray();

    int sizeOfCommentRangeEndArray();

    int sizeOfCommentRangeStartArray();

    int sizeOfCustomXmlArray();

    int sizeOfCustomXmlDelRangeEndArray();

    int sizeOfCustomXmlDelRangeStartArray();

    int sizeOfCustomXmlInsRangeEndArray();

    int sizeOfCustomXmlInsRangeStartArray();

    int sizeOfCustomXmlMoveFromRangeEndArray();

    int sizeOfCustomXmlMoveFromRangeStartArray();

    int sizeOfCustomXmlMoveToRangeEndArray();

    int sizeOfCustomXmlMoveToRangeStartArray();

    int sizeOfDelArray();

    int sizeOfInsArray();

    int sizeOfMoveFromArray();

    int sizeOfMoveFromRangeEndArray();

    int sizeOfMoveFromRangeStartArray();

    int sizeOfMoveToArray();

    int sizeOfMoveToRangeEndArray();

    int sizeOfMoveToRangeStartArray();

    int sizeOfOMathArray();

    int sizeOfOMathParaArray();

    int sizeOfPermEndArray();

    int sizeOfPermStartArray();

    int sizeOfProofErrArray();

    int sizeOfSdtArray();

    int sizeOfTrArray();
}
