package org.apache.poi.hdf.extractor;

import A.C0644w3;
import A.N2;
import A.P;
import A.Q;
import K2.j;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import org.apache.poi.hdf.extractor.data.DOP;
import org.apache.poi.hdf.extractor.data.LVL;
import org.apache.poi.hdf.extractor.data.ListTables;
import org.apache.poi.hdf.extractor.util.BTreeSet;
import org.apache.poi.hdf.extractor.util.ChpxNode;
import org.apache.poi.hdf.extractor.util.NumberFormatter;
import org.apache.poi.hdf.extractor.util.PapxNode;
import org.apache.poi.hdf.extractor.util.PropertyNode;
import org.apache.poi.hdf.extractor.util.SepxNode;
import org.apache.poi.poifs.filesystem.DocumentEntry;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;
import org.apache.xmlbeans.XmlErrorCodes;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class WordDocument {
    private static int FOOTER_EVEN_INDEX = 2;
    private static int FOOTER_FIRST_INDEX = 5;
    private static int FOOTER_ODD_INDEX = 3;
    private static int HEADER_EVEN_INDEX = 0;
    private static int HEADER_FIRST_INDEX = 4;
    private static int HEADER_ODD_INDEX = 1;
    private static final float K_1440_0F = 1440.0f;
    private static String _outName;
    StringBuffer _bodyBuffer;
    int _ccpFtn;
    int _ccpText;
    StringBuffer _cellBuffer;
    ArrayList _cells;
    BTreeSet _characterTable;
    int _currentList;
    DOP _docProps;
    int _fcMin;
    FontTable _fonts;
    byte[] _header;
    StringBuffer _headerBuffer;
    ListTables _listTables;
    BTreeSet _paragraphTable;
    byte[] _plcfHdd;
    int _sectionCounter;
    BTreeSet _sectionTable;
    StyleSheet _styleSheet;
    ArrayList _table;
    int _tableSize;
    BTreeSet _text;
    private POIFSFileSystem filesystem;
    private InputStream istream;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WordDocument(String str) throws IOException {
        this(new FileInputStream(str));
    }

    private void addBlockContent(int i10, int i11, BTreeSet bTreeSet, BTreeSet bTreeSet2, BTreeSet bTreeSet3) {
        ArrayList arrayListFindProperties = findProperties(i10, i11, bTreeSet2.root);
        int size = arrayListFindProperties.size();
        for (int i12 = 0; i12 < size; i12++) {
            createParagraph(i10, i11, (PapxNode) arrayListFindProperties.get(i12), bTreeSet3, bTreeSet);
        }
    }

    private void addBorder(StringBuffer stringBuffer, short[] sArr, String str) {
        short s9 = sArr[0];
        if ((65280 & s9) == 0 || s9 == -1) {
            return;
        }
        float f10 = (s9 & 255) / 8.0f;
        String borderStyle = getBorderStyle(s9);
        String color = getColor(sArr[1] & 255);
        getBorderThickness(sArr[0]);
        stringBuffer.append(N2.h("border-", str, "-style=\"", borderStyle, "\"\r\n"));
        stringBuffer.append("border-" + str + "-color=\"" + color + "\"\r\n");
        stringBuffer.append("border-" + str + "-width=\"" + f10 + "pt\"\r\n");
    }

    private void addCharacterProperties(CHP chp, StringBuffer stringBuffer) {
        stringBuffer.append("<fo:inline ");
        stringBuffer.append("font-family=\"" + this._fonts.getFont(chp._ftcAscii) + "\" ");
        stringBuffer.append("font-size=\"" + (chp._hps / 2) + "pt\" ");
        stringBuffer.append("color=\"" + getColor(chp._ico) + "\" ");
        addBorder(stringBuffer, chp._brc, "top");
        addBorder(stringBuffer, chp._brc, "bottom");
        addBorder(stringBuffer, chp._brc, TtmlNode.LEFT);
        addBorder(stringBuffer, chp._brc, TtmlNode.RIGHT);
        if (chp._italic) {
            stringBuffer.append("font-style=\"italic\" ");
        }
        if (chp._bold) {
            stringBuffer.append("font-weight=\"bold\" ");
        }
        if (chp._fSmallCaps) {
            stringBuffer.append("font-variant=\"small-caps\" ");
        }
        if (chp._fCaps) {
            stringBuffer.append("text-transform=\"uppercase\" ");
        }
        if (chp._fStrike || chp._fDStrike) {
            stringBuffer.append("text-decoration=\"line-through\" ");
        }
        if (chp._fShadow) {
            stringBuffer.append("text-shadow=\"" + (chp._hps / 24) + "pt\"");
        }
        if (chp._fLowerCase) {
            stringBuffer.append("text-transform=\"lowercase\" ");
        }
        if (chp._kul > 0) {
            stringBuffer.append("text-decoration=\"underline\" ");
        }
        if (chp._highlighted) {
            stringBuffer.append("background-color=\"" + getColor(chp._icoHighlight) + "\" ");
        }
        if (chp._paddingStart != 0) {
            stringBuffer.append("padding-start=\"" + (chp._paddingStart / 1440.0f) + "in\" ");
        }
        if (chp._paddingEnd != 0) {
            stringBuffer.append("padding-end=\"" + (chp._paddingEnd / 1440.0f) + "in\" ");
        }
        stringBuffer.append(">");
    }

    private void addListParagraphContent(LVL lvl, StringBuffer stringBuffer, PAP pap, PapxNode papxNode, int i10, int i11, StyleDescription styleDescription) {
        PAP pap2 = (PAP) StyleSheet.uncompressProperty(lvl._papx, pap, this._styleSheet, false);
        addParagraphProperties(pap2, stringBuffer);
        ArrayList arrayListFindProperties = findProperties(Math.max(papxNode.getStart(), i10), Math.min(papxNode.getEnd(), i11), this._characterTable.root);
        int size = arrayListFindProperties.size();
        CHP chp = (CHP) StyleSheet.uncompressProperty(lvl._chpx, (CHP) StyleSheet.uncompressProperty(((ChpxNode) arrayListFindProperties.get(size - 1)).getChpx(), styleDescription.getCHP(), this._styleSheet), this._styleSheet);
        int i12 = pap2._dxaLeft1 * (-1);
        String bulletText = getBulletText(lvl, pap2);
        int length = i12 - (bulletText.length() * 200);
        if (length > 0) {
            chp._paddingEnd = (short) length;
        }
        addCharacterProperties(chp, stringBuffer);
        stringBuffer.append(bulletText);
        byte b = lvl._ixchFollow;
        if (b == 0) {
            addText('\t', stringBuffer);
        } else if (b == 1) {
            addText(' ', stringBuffer);
        }
        closeLine(stringBuffer);
        for (int i13 = 0; i13 < size; i13++) {
            ChpxNode chpxNode = (ChpxNode) arrayListFindProperties.get(i13);
            addCharacterProperties((CHP) StyleSheet.uncompressProperty(chpxNode.getChpx(), styleDescription.getCHP(), this._styleSheet), stringBuffer);
            int iMax = Math.max(chpxNode.getStart(), papxNode.getStart());
            int iMin = Math.min(chpxNode.getEnd(), papxNode.getEnd());
            ArrayList arrayListFindProperties2 = findProperties(iMax, iMin, this._text.root);
            int size2 = arrayListFindProperties2.size();
            for (int i14 = 0; i14 < size2; i14++) {
                TextPiece textPiece = (TextPiece) arrayListFindProperties2.get(i14);
                iMax = Math.max(iMax, textPiece.getStart());
                iMin = Math.min(iMin, textPiece.getEnd());
                if (textPiece.usesUnicode()) {
                    addUnicodeText(iMax, iMin, stringBuffer);
                } else {
                    addText(iMax, iMin, stringBuffer);
                }
                closeLine(stringBuffer);
            }
        }
        closeBlock(stringBuffer);
    }

    private void addParagraphContent(StringBuffer stringBuffer, PAP pap, PapxNode papxNode, int i10, int i11, StyleDescription styleDescription) {
        addParagraphProperties(pap, stringBuffer);
        ArrayList arrayListFindProperties = findProperties(Math.max(papxNode.getStart(), i10), Math.min(papxNode.getEnd(), i11), this._characterTable.root);
        int size = arrayListFindProperties.size();
        for (int i12 = 0; i12 < size; i12++) {
            ChpxNode chpxNode = (ChpxNode) arrayListFindProperties.get(i12);
            addCharacterProperties((CHP) StyleSheet.uncompressProperty(chpxNode.getChpx(), styleDescription.getCHP(), this._styleSheet), stringBuffer);
            int iMax = Math.max(chpxNode.getStart(), papxNode.getStart());
            int iMin = Math.min(chpxNode.getEnd(), papxNode.getEnd());
            ArrayList arrayListFindProperties2 = findProperties(iMax, iMin, this._text.root);
            int size2 = arrayListFindProperties2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                TextPiece textPiece = (TextPiece) arrayListFindProperties2.get(i13);
                iMax = Math.max(iMax, textPiece.getStart());
                iMin = Math.min(iMin, textPiece.getEnd());
                if (textPiece.usesUnicode()) {
                    addUnicodeText(iMax, iMin, stringBuffer);
                } else {
                    addText(iMax, iMin, stringBuffer);
                }
                closeLine(stringBuffer);
            }
        }
        closeBlock(stringBuffer);
    }

    private void addParagraphProperties(PAP pap, StringBuffer stringBuffer) {
        stringBuffer.append("<fo:block ");
        stringBuffer.append("text-align=\"" + getTextAlignment(pap._jc) + "\"\r\n");
        stringBuffer.append("linefeed-treatment=\"preserve\" ");
        stringBuffer.append("white-space-collapse=\"false\" ");
        if (pap._fKeep > 0) {
            stringBuffer.append("keep-together.within-page=\"always\"\r\n");
        }
        if (pap._fKeepFollow > 0) {
            stringBuffer.append("keep-with-next.within-page=\"always\"\r\n");
        }
        if (pap._fPageBreakBefore > 0) {
            stringBuffer.append("break-before=\"page\"\r\n");
        }
        if (pap._fNoAutoHyph == 0) {
            stringBuffer.append("hyphenate=\"true\"\r\n");
        } else {
            stringBuffer.append("hyphenate=\"false\"\r\n");
        }
        if (pap._dxaLeft > 0) {
            stringBuffer.append("start-indent=\"" + (pap._dxaLeft / 1440.0f) + "in\"\r\n");
        }
        if (pap._dxaRight > 0) {
            stringBuffer.append("end-indent=\"" + (pap._dxaRight / 1440.0f) + "in\"\r\n");
        }
        if (pap._dxaLeft1 != 0) {
            stringBuffer.append("text-indent=\"" + (pap._dxaLeft1 / 1440.0f) + "in\"\r\n");
        }
        int i10 = pap._lspd[1];
        addBorder(stringBuffer, pap._brcTop, "top");
        addBorder(stringBuffer, pap._brcBottom, "bottom");
        addBorder(stringBuffer, pap._brcLeft, TtmlNode.LEFT);
        addBorder(stringBuffer, pap._brcRight, TtmlNode.RIGHT);
        stringBuffer.append(">");
    }

    private void addStaticContent(String str, HeaderFooter headerFooter) {
        this._bodyBuffer.append("<fo:static-content flow-name=\"" + str + "\">");
        addBlockContent(headerFooter.getStart(), headerFooter.getEnd(), this._text, this._paragraphTable, this._characterTable);
        this._bodyBuffer.append("</fo:static-content>");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void addText(int i10, int i11, StringBuffer stringBuffer) {
        while (i10 < i11) {
            addText((char) this._header[i10], stringBuffer);
            i10++;
        }
    }

    private void addUnicodeText(int i10, int i11, StringBuffer stringBuffer) {
        while (i10 < i11) {
            addText(Utils.getUnicodeCharacter(this._header, i10), stringBuffer);
            i10 += 2;
        }
    }

    private int calculateHeaderHeight(int i10, int i11, int i12) {
        int i13 = i10;
        int i14 = i11;
        ArrayList arrayListFindProperties = findProperties(i13, i14, this._paragraphTable.root);
        int size = arrayListFindProperties.size();
        ArrayList arrayList = new ArrayList();
        int i15 = 0;
        int i16 = 0;
        while (i16 < size) {
            PapxNode papxNode = (PapxNode) arrayListFindProperties.get(i16);
            int iMax = Math.max(papxNode.getStart(), i13);
            int iMin = Math.min(papxNode.getEnd(), i14);
            ArrayList arrayListFindProperties2 = findProperties(iMax, iMin, this._characterTable.root);
            int size2 = arrayListFindProperties2.size();
            int i17 = i15;
            int i18 = i17;
            int i19 = i18;
            while (i17 < size2) {
                ChpxNode chpxNode = (ChpxNode) arrayListFindProperties2.get(i17);
                int iMax2 = Math.max(i18, 10);
                int iMax3 = Math.max(iMax, chpxNode.getStart());
                int iMin2 = Math.min(iMin, chpxNode.getEnd());
                ArrayList arrayListFindProperties3 = findProperties(iMax3, iMin2, this._text.root);
                ArrayList arrayList2 = arrayListFindProperties;
                int size3 = arrayListFindProperties3.size();
                int i20 = size;
                StringBuffer stringBuffer = new StringBuffer();
                PapxNode papxNode2 = papxNode;
                int i21 = 0;
                while (i21 < size3) {
                    TextPiece textPiece = (TextPiece) arrayListFindProperties3.get(i21);
                    ArrayList arrayList3 = arrayListFindProperties3;
                    int iMax4 = Math.max(textPiece.getStart(), iMax3);
                    int i22 = size3;
                    int iMin3 = Math.min(textPiece.getEnd(), iMin2);
                    if (textPiece.usesUnicode()) {
                        addUnicodeText(iMax4, iMin3, stringBuffer);
                    } else {
                        addText(iMax4, iMin3, stringBuffer);
                    }
                    i21++;
                    arrayListFindProperties3 = arrayList3;
                    size3 = i22;
                }
                int length = (stringBuffer.toString().length() * 10) + i19;
                if (length > i12) {
                    arrayList.add(Integer.valueOf(iMax2));
                    i18 = 0;
                    i19 = 0;
                } else {
                    i19 = length;
                    i18 = iMax2;
                }
                i17++;
                arrayListFindProperties = arrayList2;
                size = i20;
                papxNode = papxNode2;
                i15 = 0;
            }
            arrayList.add(Integer.valueOf(i18));
            i16++;
            i13 = i10;
            i14 = i11;
            arrayListFindProperties = arrayListFindProperties;
            i15 = 0;
        }
        int size4 = arrayList.size();
        int iIntValue = 0;
        for (int i23 = 0; i23 < size4; i23++) {
            iIntValue = ((Integer) arrayList.get(i23)).intValue() + iIntValue;
        }
        return iIntValue;
    }

    private void closeBlock(StringBuffer stringBuffer) {
        stringBuffer.append("</fo:block>\r\n");
    }

    private void closeFlow() {
        this._bodyBuffer.append("</fo:flow>\r\n");
    }

    private void closeLine(StringBuffer stringBuffer) {
        stringBuffer.append("</fo:inline>");
    }

    private void closePage() {
        this._bodyBuffer.append("</fo:page-sequence>\r\n");
    }

    private String createEvenOddPageSequence(String str, String str2, String str3, int i10) {
        String strI = C0644w3.i("my-sequence", i10);
        this._headerBuffer.append("<fo:page-sequence-master master-name=\"" + strI + "\"> ");
        this._headerBuffer.append("<fo:repeatable-page-master-alternatives>");
        if (str != null) {
            this._headerBuffer.append("<fo:conditional-page-master-reference page-position=\"first\" master-reference=\"" + str + "\"/>");
        }
        this._headerBuffer.append("<fo:conditional-page-master-reference odd-or-even=\"odd\" ");
        this._headerBuffer.append("master-reference=\"" + str3 + "\"/> ");
        this._headerBuffer.append("<fo:conditional-page-master-reference odd-or-even=\"even\" ");
        this._headerBuffer.append("master-reference=\"" + str2 + "\"/> ");
        this._headerBuffer.append("</fo:repeatable-page-master-alternatives>");
        this._headerBuffer.append("</fo:page-sequence-master>");
        return strI;
    }

    private void createFontTable(byte[] bArr) {
        int i10 = LittleEndian.getInt(this._header, 274);
        int i11 = LittleEndian.getInt(this._header, 278);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this._fonts = new FontTable(bArr2);
    }

    private void createListTables(byte[] bArr) {
        int i10 = LittleEndian.getInt(this._header, 746);
        int i11 = LittleEndian.getInt(this._header, 750);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        int i12 = LittleEndian.getInt(this._header, 738);
        int i13 = LittleEndian.getInt(this._header, 738);
        if (i12 <= 0 || i13 <= 0) {
            return;
        }
        int i14 = i10 - i12;
        byte[] bArr3 = new byte[i14];
        System.arraycopy(bArr, i12, bArr3, 0, i14);
        this._listTables = new ListTables(bArr3, bArr2);
    }

    private String createPageMaster(SEP sep, String str, int i10, String str2, String str3) {
        float f10 = sep._dyaTop / 1440.0f;
        String strC = P.c(i10, str, "-page");
        this._headerBuffer.append("<fo:simple-page-master master-name=\"" + strC + "\"\r\n");
        StringBuffer stringBuffer = this._headerBuffer;
        stringBuffer.append("page-height=\"" + (sep._yaPage / 1440.0f) + "in\"\r\n");
        StringBuffer stringBuffer2 = this._headerBuffer;
        stringBuffer2.append("page-width=\"" + (sep._xaPage / 1440.0f) + "in\"\r\n");
        this._headerBuffer.append(">\r\n");
        this._headerBuffer.append("<fo:region-body ");
        StringBuffer stringBuffer3 = this._headerBuffer;
        StringBuilder sbJ = j.j("margin=\"", f10, "in ", sep._dxaRight / 1440.0f, "in ");
        sbJ.append(sep._dyaBottom / 1440.0f);
        sbJ.append("in ");
        sbJ.append(sep._dxaLeft / 1440.0f);
        sbJ.append("in\"\r\n");
        stringBuffer3.append(sbJ.toString());
        addBorder(this._headerBuffer, sep._brcTop, "top");
        addBorder(this._headerBuffer, sep._brcBottom, "bottom");
        addBorder(this._headerBuffer, sep._brcLeft, TtmlNode.LEFT);
        addBorder(this._headerBuffer, sep._brcRight, TtmlNode.RIGHT);
        if (sep._ccolM1 > 0) {
            this._headerBuffer.append("column-count=\"" + (sep._ccolM1 + 1) + "\" ");
            if (sep._fEvenlySpaced) {
                this._headerBuffer.append("column-gap=\"" + (sep._dxaColumns / 1440.0f) + "in\"");
            } else {
                this._headerBuffer.append("column-gap=\"0.25in\"");
            }
        }
        this._headerBuffer.append("/>\r\n");
        if (str2 != null) {
            this._headerBuffer.append(str2);
        }
        if (str3 != null) {
            this._headerBuffer.append(str3);
        }
        this._headerBuffer.append("</fo:simple-page-master>\r\n");
        return strC;
    }

    private String createPageSequence(String str, String str2, int i10) {
        if (str == null) {
            return null;
        }
        String strI = C0644w3.i("my-sequence", i10);
        this._headerBuffer.append("<fo:page-sequence-master master-name=\"" + strI + "\"> ");
        this._headerBuffer.append("<fo:single-page-master-reference master-reference=\"" + str + "\"/>");
        this._headerBuffer.append("<fo:repeatable-page-master-reference master-reference=\"" + str2 + "\"/>");
        this._headerBuffer.append("</fo:page-sequence-master>");
        return strI;
    }

    private void createParagraph(int i10, int i11, PapxNode papxNode, BTreeSet bTreeSet, BTreeSet bTreeSet2) {
        StringBuffer stringBuffer = this._bodyBuffer;
        byte[] papx = papxNode.getPapx();
        StyleDescription styleDescription = this._styleSheet.getStyleDescription(Utils.convertBytesToShort(papx, 0));
        PAP pap = (PAP) StyleSheet.uncompressProperty(papx, styleDescription.getPAP(), this._styleSheet);
        if (pap._fInTable <= 0) {
            printTable();
        } else {
            if (pap._fTtp != 0) {
                if (this._table == null) {
                    this._table = new ArrayList();
                }
                this._table.add(new TableRow(this._cells, (TAP) StyleSheet.uncompressProperty(papx, new TAP(), this._styleSheet)));
                this._cells = null;
                return;
            }
            if (this._cellBuffer == null) {
                this._cellBuffer = new StringBuffer();
            }
            stringBuffer = this._cellBuffer;
        }
        int i12 = pap._ilfo;
        if (i12 > 0) {
            addListParagraphContent(this._listTables.getLevel(i12, pap._ilvl), stringBuffer, pap, papxNode, i10, i11, styleDescription);
        } else {
            addParagraphContent(stringBuffer, pap, papxNode, i10, i11, styleDescription);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private String createRegion(boolean z4, HeaderFooter headerFooter, SEP sep, String str) {
        int i10;
        String str2;
        if (headerFooter.isEmpty()) {
            return "";
        }
        String strE = str != null ? Q.e("region-name=\"", str, "\"") : "";
        int iCalculateHeaderHeight = calculateHeaderHeight(headerFooter.getStart(), headerFooter.getEnd(), sep._xaPage / 20);
        if (z4) {
            i10 = (sep._dyaHdrTop / 20) + iCalculateHeaderHeight;
            sep._dyaTop = Math.max(i10 * 20, sep._dyaTop);
            str2 = TtmlNode.ANNOTATION_POSITION_BEFORE;
        } else {
            i10 = (sep._dyaHdrBottom / 20) + iCalculateHeaderHeight;
            sep._dyaBottom = Math.max(i10 * 20, sep._dyaBottom);
            str2 = TtmlNode.ANNOTATION_POSITION_AFTER;
        }
        int i11 = i10;
        StringBuilder sbG = P.g("<fo:region-", str2, " display-align=\"", str2, "\" extent=\"");
        sbG.append(i11);
        sbG.append("pt\" ");
        sbG.append(strE);
        sbG.append("/>");
        return sbG.toString();
    }

    private void createStyleSheet(byte[] bArr) {
        int i10 = LittleEndian.getInt(this._header, 162);
        int i11 = LittleEndian.getInt(this._header, 166);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this._styleSheet = new StyleSheet(bArr2);
    }

    private void findFormatting(byte[] bArr, int i10, int i11, int i12, int i13) {
        int iConvertUnsignedByteToInt;
        openDoc();
        createStyleSheet(bArr);
        createListTables(bArr);
        createFontTable(bArr);
        int i14 = (i11 - 4) / 8;
        for (int i15 = 0; i15 < i14; i15++) {
            byte[] bArr2 = new byte[512];
            System.arraycopy(this._header, LittleEndian.getInt(bArr, (i15 * 4) + ((i14 + 1) * 4) + i10) * 512, bArr2, 0, 512);
            int iConvertUnsignedByteToInt2 = Utils.convertUnsignedByteToInt(bArr2[511]);
            int i16 = 0;
            while (i16 < iConvertUnsignedByteToInt2) {
                int i17 = LittleEndian.getInt(bArr2, i16 * 4);
                int i18 = i16 + 1;
                int i19 = LittleEndian.getInt(bArr2, i18 * 4);
                int iConvertUnsignedByteToInt3 = Utils.convertUnsignedByteToInt(bArr2[((iConvertUnsignedByteToInt2 + 1) * 4) + i16]) * 2;
                if (iConvertUnsignedByteToInt3 == 0) {
                    this._characterTable.add(new ChpxNode(i17, i19, new byte[0]));
                } else {
                    int iConvertUnsignedByteToInt4 = Utils.convertUnsignedByteToInt(bArr2[iConvertUnsignedByteToInt3]);
                    byte[] bArr3 = new byte[iConvertUnsignedByteToInt4];
                    System.arraycopy(bArr2, iConvertUnsignedByteToInt3 + 1, bArr3, 0, iConvertUnsignedByteToInt4);
                    this._characterTable.add(new ChpxNode(i17, i19, bArr3));
                }
                i16 = i18;
            }
        }
        int i20 = (i13 - 4) / 8;
        for (int i21 = 0; i21 < i20; i21++) {
            byte[] bArr4 = new byte[512];
            System.arraycopy(this._header, LittleEndian.getInt(bArr, (i21 * 4) + ((i20 + 1) * 4) + i12) * 512, bArr4, 0, 512);
            int iConvertUnsignedByteToInt5 = Utils.convertUnsignedByteToInt(bArr4[511]);
            int i22 = 0;
            while (i22 < iConvertUnsignedByteToInt5) {
                int i23 = LittleEndian.getInt(bArr4, i22 * 4);
                int i24 = i22 + 1;
                int i25 = LittleEndian.getInt(bArr4, i24 * 4);
                int iConvertUnsignedByteToInt6 = Utils.convertUnsignedByteToInt(bArr4[(i22 * 13) + ((iConvertUnsignedByteToInt5 + 1) * 4)]) * 2;
                int iConvertUnsignedByteToInt7 = Utils.convertUnsignedByteToInt(bArr4[iConvertUnsignedByteToInt6]) * 2;
                if (iConvertUnsignedByteToInt7 == 0) {
                    iConvertUnsignedByteToInt6++;
                    iConvertUnsignedByteToInt = Utils.convertUnsignedByteToInt(bArr4[iConvertUnsignedByteToInt6]) * 2;
                } else {
                    iConvertUnsignedByteToInt = iConvertUnsignedByteToInt7 - 1;
                }
                byte[] bArr5 = new byte[iConvertUnsignedByteToInt];
                System.arraycopy(bArr4, iConvertUnsignedByteToInt6 + 1, bArr5, 0, iConvertUnsignedByteToInt);
                this._paragraphTable.add(new PapxNode(i23, i25, bArr5));
                i22 = i24;
            }
        }
        int iConvertBytesToInt = Utils.convertBytesToInt(this._header, 24);
        int iConvertBytesToInt2 = Utils.convertBytesToInt(this._header, 202);
        int iConvertBytesToInt3 = Utils.convertBytesToInt(this._header, 206);
        byte[] bArr6 = new byte[iConvertBytesToInt3];
        System.arraycopy(bArr, iConvertBytesToInt2, bArr6, 0, iConvertBytesToInt3);
        int i26 = (iConvertBytesToInt3 - 4) / 16;
        int i27 = 0;
        while (i27 < i26) {
            int iConvertBytesToInt4 = Utils.convertBytesToInt(bArr6, i27 * 4) + iConvertBytesToInt;
            int i28 = i27 + 1;
            int iConvertBytesToInt5 = Utils.convertBytesToInt(bArr6, i28 * 4) + iConvertBytesToInt;
            int iConvertBytesToInt6 = Utils.convertBytesToInt(bArr6, (i27 * 12) + ((i26 + 1) * 4) + 2);
            int iConvertBytesToShort = Utils.convertBytesToShort(this._header, iConvertBytesToInt6);
            byte[] bArr7 = new byte[iConvertBytesToShort];
            System.arraycopy(this._header, iConvertBytesToInt6 + 2, bArr7, 0, iConvertBytesToShort);
            this._sectionTable.add(new SepxNode(i28, iConvertBytesToInt4, iConvertBytesToInt5, bArr7));
            i27 = i28;
        }
    }

    private ArrayList findPAPProperties(int i10, int i11, BTreeSet.BTreeNode bTreeNode) {
        BTreeSet.Entry entry;
        ArrayList arrayList = new ArrayList();
        BTreeSet.Entry[] entryArr = bTreeNode._entries;
        int i12 = 0;
        while (true) {
            if (i12 >= entryArr.length || (entry = entryArr[i12]) == null) {
                break;
            }
            BTreeSet.BTreeNode bTreeNode2 = entry.child;
            PapxNode papxNode = (PapxNode) entry.element;
            if (papxNode != null) {
                int start = papxNode.getStart();
                if (start < i11) {
                    if (start >= i10) {
                        if (bTreeNode2 != null) {
                            arrayList.addAll(findPAPProperties(i10, i11, bTreeNode2));
                        }
                        arrayList.add(papxNode);
                    }
                } else if (bTreeNode2 != null) {
                    arrayList.addAll(findPAPProperties(i10, i11, bTreeNode2));
                }
            } else if (bTreeNode2 != null) {
                arrayList.addAll(findPAPProperties(i10, i11, bTreeNode2));
            }
            i12++;
        }
        return arrayList;
    }

    private ArrayList findProperties(int i10, int i11, BTreeSet.BTreeNode bTreeNode) {
        BTreeSet.Entry entry;
        ArrayList arrayList = new ArrayList();
        BTreeSet.Entry[] entryArr = bTreeNode._entries;
        int i12 = 0;
        while (true) {
            if (i12 >= entryArr.length || (entry = entryArr[i12]) == null) {
                break;
            }
            BTreeSet.BTreeNode bTreeNode2 = entry.child;
            PropertyNode propertyNode = (PropertyNode) entry.element;
            if (propertyNode != null) {
                int start = propertyNode.getStart();
                int end = propertyNode.getEnd();
                if (start < i11) {
                    if (start >= i10) {
                        if (bTreeNode2 != null) {
                            arrayList.addAll(findProperties(i10, i11, bTreeNode2));
                        }
                        arrayList.add(propertyNode);
                    } else if (i10 < end) {
                        arrayList.add(propertyNode);
                    }
                } else if (bTreeNode2 != null) {
                    arrayList.addAll(findProperties(i10, i11, bTreeNode2));
                }
            } else if (bTreeNode2 != null) {
                arrayList.addAll(findProperties(i10, i11, bTreeNode2));
            }
            i12++;
        }
        return arrayList;
    }

    private HeaderFooter findSectionHdrFtr(int i10, int i11) {
        HeaderFooter headerFooter;
        int i12;
        byte[] bArr = this._plcfHdd;
        int i13 = 0;
        if (bArr.length < 50) {
            return new HeaderFooter(0, 0, 0);
        }
        int i14 = this._fcMin + this._ccpText + this._ccpFtn;
        switch (i10) {
            case 1:
                i12 = HEADER_EVEN_INDEX;
                break;
            case 2:
                i12 = HEADER_ODD_INDEX;
                break;
            case 3:
                i12 = FOOTER_EVEN_INDEX;
                break;
            case 4:
                i12 = FOOTER_ODD_INDEX;
                break;
            case 5:
                i12 = HEADER_FIRST_INDEX;
                break;
            case 6:
                i12 = FOOTER_FIRST_INDEX;
                break;
            default:
                int iConvertBytesToInt = Utils.convertBytesToInt(bArr, i13 * 4) + i14;
                int iConvertBytesToInt2 = Utils.convertBytesToInt(this._plcfHdd, (i13 + 1) * 4) + i14;
                headerFooter = new HeaderFooter(i10, iConvertBytesToInt, iConvertBytesToInt2);
                return (iConvertBytesToInt2 - iConvertBytesToInt != 0 || i11 <= 1) ? headerFooter : findSectionHdrFtr(i10, i11 - 1);
        }
        i13 = (i11 * 6) + i12;
        int iConvertBytesToInt3 = Utils.convertBytesToInt(bArr, i13 * 4) + i14;
        int iConvertBytesToInt22 = Utils.convertBytesToInt(this._plcfHdd, (i13 + 1) * 4) + i14;
        headerFooter = new HeaderFooter(i10, iConvertBytesToInt3, iConvertBytesToInt22);
        if (iConvertBytesToInt22 - iConvertBytesToInt3 != 0) {
            return headerFooter;
        }
    }

    private void findText(byte[] bArr, int i10) throws IOException {
        byte b;
        boolean z4;
        while (true) {
            b = bArr[i10];
            if (b != 1) {
                break;
            }
            int i11 = i10 + 1;
            i10 = i11 + LittleEndian.getShort(bArr, i11) + 2;
        }
        if (b != 2) {
            throw new IOException("corrupted Word file");
        }
        int i12 = LittleEndian.getInt(bArr, i10 + 1);
        int i13 = i10 + 5;
        int i14 = (i12 - 4) / 12;
        int i15 = 0;
        while (i15 < i14) {
            int i16 = LittleEndian.getInt(bArr, (i15 * 8) + ((i14 + 1) * 4) + i13 + 2);
            if ((1073741824 & i16) == 0) {
                z4 = true;
            } else {
                i16 = (i16 & (-1073741825)) / 2;
                z4 = false;
            }
            int i17 = i15 + 1;
            this._text.add(new TextPiece(i16, LittleEndian.getInt(bArr, (i17 * 4) + i13) - LittleEndian.getInt(bArr, (i15 * 4) + i13), z4));
            i15 = i17;
        }
    }

    private String getBorderStyle(int i10) {
        switch (i10) {
            case 3:
                return XmlErrorCodes.DOUBLE;
            case 4:
            case 5:
            case 20:
            default:
                return "solid";
            case 6:
                return "dotted";
            case 7:
            case 8:
                return "dashed";
            case 9:
                return "dotted";
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
                return XmlErrorCodes.DOUBLE;
            case 22:
            case 23:
                return "dashed";
            case 24:
                return "ridge";
            case 25:
                return "grooved";
        }
    }

    private String getBorderThickness(int i10) {
        return i10 != 2 ? i10 != 5 ? "medium" : "thin" : "thick";
    }

    private String getBulletText(LVL lvl, PAP pap) {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 0;
        while (true) {
            char[] cArr = lvl._xst;
            if (i10 >= cArr.length) {
                return stringBuffer.toString();
            }
            char c6 = cArr[i10];
            if (c6 < '\t') {
                LVL level = this._listTables.getLevel(pap._ilfo, c6);
                int i11 = level._iStartAt;
                if (lvl == level) {
                    level._iStartAt = i11 + 1;
                } else if (i11 > 1) {
                    i11--;
                }
                stringBuffer.append(NumberFormatter.getNumber(i11, lvl._nfc));
            } else {
                stringBuffer.append(c6);
            }
            i10++;
        }
    }

    private String getColor(int i10) {
        switch (i10) {
            case 2:
                return "blue";
            case 3:
                return "cyan";
            case 4:
                return "green";
            case 5:
                return "magenta";
            case 6:
                return "red";
            case 7:
                return "yellow";
            case 8:
                return "white";
            case 9:
                return "darkblue";
            case 10:
                return "darkcyan";
            case 11:
                return "darkgreen";
            case 12:
                return "darkmagenta";
            case 13:
                return "darkred";
            case 14:
                return "darkyellow";
            case 15:
                return "darkgray";
            case 16:
                return "lightgray";
            default:
                return "black";
        }
    }

    private String getTextAlignment(byte b) {
        return b != 0 ? b != 1 ? b != 2 ? b != 3 ? TtmlNode.LEFT : "justify" : TtmlNode.END : TtmlNode.CENTER : TtmlNode.START;
    }

    private void initDocProperties(byte[] bArr) {
        int i10 = LittleEndian.getInt(this._header, 402);
        int i11 = LittleEndian.getInt(this._header, 406);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        DOP dop = this._docProps;
        byte b = bArr2[0];
        dop._fFacingPages = (b & 1) > 0;
        dop._fpc = (b & 96) >> 5;
        short s9 = LittleEndian.getShort(bArr2, 2);
        DOP dop2 = this._docProps;
        dop2._rncFtn = s9 & 3;
        dop2._nFtn = ((short) (s9 & 65532)) >> 2;
        short s10 = LittleEndian.getShort(bArr2, 52);
        DOP dop3 = this._docProps;
        dop3._rncEdn = s10 & 3;
        dop3._nEdn = ((short) (s10 & 65532)) >> 2;
        this._docProps._epc = LittleEndian.getShort(bArr2, 54) & 3;
    }

    private void initPclfHdd(byte[] bArr) {
        int iConvertBytesToInt = Utils.convertBytesToInt(this._header, 246);
        int iConvertBytesToInt2 = Utils.convertBytesToInt(this._header, 242);
        byte[] bArr2 = new byte[iConvertBytesToInt];
        this._plcfHdd = bArr2;
        System.arraycopy(bArr, iConvertBytesToInt2, bArr2, 0, iConvertBytesToInt);
    }

    public static void main(String[] strArr) {
        try {
            _outName = strArr[1];
            new WordDocument(strArr[0]).closeDoc();
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.exit(0);
    }

    private void openFlow() {
        this._bodyBuffer.append("<fo:flow flow-name=\"xsl-region-body\">\r\n");
    }

    private void openPage(String str, String str2) {
        this._bodyBuffer.append("<fo:page-sequence master-reference=\"" + str + "\">\r\n");
    }

    private void overrideCellBorder(int i10, int i11, int i12, int i13, TC tc2, TAP tap) {
        if (i10 == 0) {
            short s9 = tc2._brcTop[0];
            if (s9 == 0 || s9 == -1) {
                tc2._brcTop = tap._brcTop;
            }
            short s10 = tc2._brcBottom[0];
            if (s10 == 0 || s10 == -1) {
                tc2._brcBottom = tap._brcHorizontal;
            }
        } else if (i10 == i12 - 1) {
            short s11 = tc2._brcTop[0];
            if (s11 == 0 || s11 == -1) {
                tc2._brcTop = tap._brcHorizontal;
            }
            short s12 = tc2._brcBottom[0];
            if (s12 == 0 || s12 == -1) {
                tc2._brcBottom = tap._brcBottom;
            }
        } else {
            short s13 = tc2._brcTop[0];
            if (s13 == 0 || s13 == -1) {
                tc2._brcTop = tap._brcHorizontal;
            }
            short s14 = tc2._brcBottom[0];
            if (s14 == 0 || s14 == -1) {
                tc2._brcBottom = tap._brcHorizontal;
            }
        }
        if (i11 == 0) {
            short s15 = tc2._brcLeft[0];
            if (s15 == 0 || s15 == -1) {
                tc2._brcLeft = tap._brcLeft;
            }
            short s16 = tc2._brcRight[0];
            if (s16 == 0 || s16 == -1) {
                tc2._brcRight = tap._brcVertical;
                return;
            }
            return;
        }
        if (i11 == i13 - 1) {
            short s17 = tc2._brcLeft[0];
            if (s17 == 0 || s17 == -1) {
                tc2._brcLeft = tap._brcVertical;
            }
            short s18 = tc2._brcRight[0];
            if (s18 == 0 || s18 == -1) {
                tc2._brcRight = tap._brcRight;
                return;
            }
            return;
        }
        short s19 = tc2._brcLeft[0];
        if (s19 == 0 || s19 == -1) {
            tc2._brcLeft = tap._brcVertical;
        }
        short s20 = tc2._brcRight[0];
        if (s20 == 0 || s20 == -1) {
            tc2._brcRight = tap._brcVertical;
        }
    }

    private void printTable() {
        ArrayList arrayList = this._table;
        if (arrayList != null) {
            int size = arrayList.size();
            StringBuffer stringBuffer = new StringBuffer();
            StringBuffer stringBuffer2 = new StringBuffer();
            for (int i10 = 0; i10 < size; i10++) {
                TableRow tableRow = (TableRow) this._table.get(i10);
                TAP tap = tableRow.getTAP();
                ArrayList cells = tableRow.getCells();
                StringBuffer stringBuffer3 = tap._fTableHeader ? stringBuffer : stringBuffer2;
                stringBuffer3.append("<fo:table-row ");
                String str = "in\" ";
                if (tap._dyaRowHeight > 0) {
                    stringBuffer3.append("height=\"" + (tap._dyaRowHeight / 1440.0f) + "in\" ");
                }
                if (tap._fCantSplit) {
                    stringBuffer3.append("keep-together=\"always\" ");
                }
                String str2 = ">";
                stringBuffer3.append(">");
                int i11 = 0;
                while (true) {
                    short s9 = tap._itcMac;
                    if (i11 < s9) {
                        TC tc2 = tap._rgtc[i11];
                        int i12 = size;
                        int i13 = i11;
                        int i14 = size;
                        String str3 = str2;
                        StringBuffer stringBuffer4 = stringBuffer2;
                        String str4 = str;
                        overrideCellBorder(i10, i11, i12, s9, tc2, tap);
                        stringBuffer3.append("<fo:table-cell ");
                        StringBuilder sb2 = new StringBuilder("width=\"");
                        short[] sArr = tap._rgdxaCenter;
                        i11 = i13 + 1;
                        sb2.append((sArr[i11] - sArr[i13]) / 1440.0f);
                        sb2.append(str4);
                        stringBuffer3.append(sb2.toString());
                        stringBuffer3.append("padding-start=\"" + (tap._dxaGapHalf / 1440.0f) + str4);
                        stringBuffer3.append("padding-end=\"" + (((float) tap._dxaGapHalf) / 1440.0f) + str4);
                        addBorder(stringBuffer3, tc2._brcTop, "top");
                        addBorder(stringBuffer3, tc2._brcLeft, TtmlNode.LEFT);
                        addBorder(stringBuffer3, tc2._brcBottom, "bottom");
                        addBorder(stringBuffer3, tc2._brcRight, TtmlNode.RIGHT);
                        stringBuffer3.append(str3);
                        stringBuffer3.append((String) cells.get(i13));
                        stringBuffer3.append("</fo:table-cell>");
                        str2 = str3;
                        str = str4;
                        size = i14;
                        stringBuffer2 = stringBuffer4;
                    }
                }
                stringBuffer3.append("</fo:table-row>");
            }
            StringBuffer stringBuffer5 = stringBuffer2;
            StringBuffer stringBuffer6 = new StringBuffer("<fo:table>");
            if (stringBuffer.length() > 0) {
                stringBuffer6.append("<fo:table-header>");
                stringBuffer6.append(stringBuffer.toString());
                stringBuffer6.append("</fo:table-header>");
            }
            stringBuffer6.append("<fo:table-body>");
            stringBuffer6.append(stringBuffer5.toString());
            stringBuffer6.append("</fo:table-body></fo:table>");
            this._bodyBuffer.append(stringBuffer6.toString());
            this._table = null;
        }
    }

    private void processComplexFile(boolean z4, int i10, int i11, int i12, int i13) throws IOException {
        int i14 = LittleEndian.getInt(this._header, 418);
        String str = z4 ? "1Table" : "0Table";
        byte[] bArr = new byte[((DocumentEntry) this.filesystem.getRoot().getEntry(str)).getSize()];
        this.filesystem.createDocumentInputStream(str).read(bArr);
        initDocProperties(bArr);
        initPclfHdd(bArr);
        findText(bArr, i14);
        findFormatting(bArr, i10, i11, i12, i13);
    }

    private void readFIB() throws IOException {
        this._header = new byte[((DocumentEntry) this.filesystem.getRoot().getEntry("WordDocument")).getSize()];
        this.filesystem.createDocumentInputStream("WordDocument").read(this._header);
        short s9 = LittleEndian.getShort(this._header, 10);
        this._fcMin = LittleEndian.getInt(this._header, 24);
        this._ccpText = LittleEndian.getInt(this._header, 76);
        this._ccpFtn = LittleEndian.getInt(this._header, 80);
        processComplexFile((s9 & 512) != 0, LittleEndian.getInt(this._header, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION), LittleEndian.getInt(this._header, 254), LittleEndian.getInt(this._header, 258), LittleEndian.getInt(this._header, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G5B5));
    }

    public void closeDoc() {
        this._headerBuffer.append("</fo:layout-master-set>");
        this._bodyBuffer.append("</fo:root>");
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(_outName), "8859_1");
            outputStreamWriter.write(this._headerBuffer.toString());
            outputStreamWriter.write(this._bodyBuffer.toString());
            outputStreamWriter.flush();
            outputStreamWriter.close();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void openDoc() {
        this._headerBuffer.append("<?xml version=\"1.0\" encoding=\"iso-8859-1\"?>\r\n");
        this._headerBuffer.append("<fo:root xmlns:fo=\"http://www.w3.org/1999/XSL/Format\">\r\n");
        this._headerBuffer.append("<fo:layout-master-set>\r\n");
    }

    public void writeAllText(Writer writer) throws IOException {
        ArrayList arrayListFindProperties = findProperties(Utils.convertBytesToInt(this._header, 24), Utils.convertBytesToInt(this._header, 28), this._text.root);
        int size = arrayListFindProperties.size();
        for (int i10 = 0; i10 < size; i10++) {
            TextPiece textPiece = (TextPiece) arrayListFindProperties.get(i10);
            int start = textPiece.getStart();
            int end = textPiece.getEnd();
            if (textPiece.usesUnicode()) {
                while (start < end) {
                    writer.write((char) Utils.convertBytesToShort(this._header, start));
                    start += 2;
                }
            } else {
                writer.write(new String(this._header, start, end - start));
            }
        }
    }

    public void writeSection(int i10, int i11, SEP sep, BTreeSet bTreeSet, BTreeSet bTreeSet2, BTreeSet bTreeSet3, StyleSheet styleSheet) {
        String str;
        String str2;
        HeaderFooter headerFooterFindSectionHdrFtr = findSectionHdrFtr(5, this._sectionCounter);
        HeaderFooter headerFooterFindSectionHdrFtr2 = findSectionHdrFtr(6, this._sectionCounter);
        HeaderFooter headerFooterFindSectionHdrFtr3 = findSectionHdrFtr(2, this._sectionCounter);
        HeaderFooter headerFooterFindSectionHdrFtr4 = findSectionHdrFtr(1, this._sectionCounter);
        HeaderFooter headerFooterFindSectionHdrFtr5 = findSectionHdrFtr(4, this._sectionCounter);
        HeaderFooter headerFooterFindSectionHdrFtr6 = findSectionHdrFtr(3, this._sectionCounter);
        String strCreatePageMaster = null;
        if (this._docProps._fFacingPages) {
            if (sep._fTitlePage) {
                str = "title-header";
                str2 = "title-footer";
                strCreatePageMaster = createPageMaster(sep, "first", this._sectionCounter, createRegion(true, headerFooterFindSectionHdrFtr, sep, "title-header" + this._sectionCounter), createRegion(false, headerFooterFindSectionHdrFtr2, sep, "title-footer" + this._sectionCounter));
            } else {
                str = "title-header";
                str2 = "title-footer";
            }
            String str3 = strCreatePageMaster;
            openPage(createEvenOddPageSequence(str3, createPageMaster(sep, "even", this._sectionCounter, createRegion(true, headerFooterFindSectionHdrFtr4, sep, "even-header" + this._sectionCounter), createRegion(false, headerFooterFindSectionHdrFtr6, sep, "even-footer" + this._sectionCounter)), createPageMaster(sep, "odd", this._sectionCounter, createRegion(true, headerFooterFindSectionHdrFtr3, sep, "odd-header" + this._sectionCounter), createRegion(false, headerFooterFindSectionHdrFtr5, sep, "odd-footer" + this._sectionCounter)), this._sectionCounter), "reference");
            if (sep._fTitlePage) {
                if (!headerFooterFindSectionHdrFtr.isEmpty()) {
                    addStaticContent(str + this._sectionCounter, headerFooterFindSectionHdrFtr);
                }
                if (!headerFooterFindSectionHdrFtr2.isEmpty()) {
                    addStaticContent(str2 + this._sectionCounter, headerFooterFindSectionHdrFtr2);
                }
            }
            if (!headerFooterFindSectionHdrFtr3.isEmpty()) {
                addStaticContent("odd-header" + this._sectionCounter, headerFooterFindSectionHdrFtr3);
            }
            if (!headerFooterFindSectionHdrFtr5.isEmpty()) {
                addStaticContent("odd-footer" + this._sectionCounter, headerFooterFindSectionHdrFtr5);
            }
            if (!headerFooterFindSectionHdrFtr4.isEmpty()) {
                addStaticContent("even-header" + this._sectionCounter, headerFooterFindSectionHdrFtr4);
            }
            if (!headerFooterFindSectionHdrFtr6.isEmpty()) {
                addStaticContent("even-footer" + this._sectionCounter, headerFooterFindSectionHdrFtr6);
            }
            openFlow();
            addBlockContent(i10, i11, bTreeSet, bTreeSet2, bTreeSet3);
            closeFlow();
            closePage();
        } else {
            String strCreatePageMaster2 = createPageMaster(sep, "page", this._sectionCounter, createRegion(true, headerFooterFindSectionHdrFtr3, sep, null), createRegion(false, headerFooterFindSectionHdrFtr5, sep, null));
            if (sep._fTitlePage) {
                openPage(createPageSequence(createPageMaster(sep, "first", this._sectionCounter, createRegion(true, headerFooterFindSectionHdrFtr, sep, "title-header" + this._sectionCounter), createRegion(false, headerFooterFindSectionHdrFtr2, sep, "title-footer" + this._sectionCounter)), strCreatePageMaster2, this._sectionCounter), "reference");
                if (!headerFooterFindSectionHdrFtr.isEmpty()) {
                    addStaticContent("title-header" + this._sectionCounter, headerFooterFindSectionHdrFtr);
                }
                if (!headerFooterFindSectionHdrFtr2.isEmpty()) {
                    addStaticContent("title-footer" + this._sectionCounter, headerFooterFindSectionHdrFtr2);
                }
            } else {
                openPage(strCreatePageMaster2, "name");
            }
            if (!headerFooterFindSectionHdrFtr3.isEmpty()) {
                addStaticContent("xsl-region-before", headerFooterFindSectionHdrFtr3);
            }
            if (!headerFooterFindSectionHdrFtr5.isEmpty()) {
                addStaticContent("xsl-region-after", headerFooterFindSectionHdrFtr5);
            }
            openFlow();
            addBlockContent(i10, i11, bTreeSet, bTreeSet2, bTreeSet3);
            closeFlow();
            closePage();
        }
        this._sectionCounter++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public WordDocument(InputStream inputStream) throws IOException {
        this._docProps = new DOP();
        this._currentList = -1;
        this._sectionCounter = 1;
        this._text = new BTreeSet();
        this._characterTable = new BTreeSet();
        this._paragraphTable = new BTreeSet();
        this._sectionTable = new BTreeSet();
        this._headerBuffer = new StringBuffer();
        this._bodyBuffer = new StringBuffer();
        this.istream = inputStream;
        this.filesystem = new POIFSFileSystem(this.istream);
        readFIB();
        int i10 = this._fcMin;
        ArrayList arrayListFindProperties = findProperties(i10, this._ccpText + i10, this._sectionTable.root);
        int size = arrayListFindProperties.size();
        for (int i11 = 0; i11 < size; i11++) {
            SepxNode sepxNode = (SepxNode) arrayListFindProperties.get(i11);
            int start = sepxNode.getStart();
            int end = sepxNode.getEnd();
            writeSection(Math.max(this._fcMin, start), Math.min(this._fcMin + this._ccpText, end), (SEP) StyleSheet.uncompressProperty(sepxNode.getSepx(), new SEP(), this._styleSheet), this._text, this._paragraphTable, this._characterTable, this._styleSheet);
        }
        this.istream.close();
    }

    private void addText(char c6, StringBuffer stringBuffer) {
        int i10 = 65535 & c6;
        if ((c6 < 'a' || c6 > 'z') && ((c6 < 'A' || c6 > 'Z') && ((c6 < '0' || c6 > '9') && c6 != '_' && c6 != ' ' && c6 != '-' && c6 != '.' && c6 != '$'))) {
            if (i10 == 7 && this._cellBuffer != null) {
                if (this._cells == null) {
                    this._cells = new ArrayList();
                }
                closeLine(this._cellBuffer);
                closeBlock(this._cellBuffer);
                this._cells.add(this._cellBuffer.toString());
                this._cellBuffer = null;
                return;
            }
            if (i10 < 32) {
                i10 = 32;
            }
            stringBuffer.append("&#");
            stringBuffer.append(i10);
            stringBuffer.append(';');
            return;
        }
        stringBuffer.append(c6);
    }

    private String createRegion(String str, String str2) {
        return N2.h("<fo:region-", str, " overflow=\"scroll\" region-name=\"", str2, "\"/>");
    }
}
