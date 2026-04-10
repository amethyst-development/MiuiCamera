package org.apache.poi.hdf.event;

import java.util.ArrayList;
import org.apache.poi.hdf.model.hdftypes.CharacterProperties;
import org.apache.poi.hdf.model.hdftypes.ChpxNode;
import org.apache.poi.hdf.model.hdftypes.DocumentProperties;
import org.apache.poi.hdf.model.hdftypes.FontTable;
import org.apache.poi.hdf.model.hdftypes.HeaderFooter;
import org.apache.poi.hdf.model.hdftypes.LVL;
import org.apache.poi.hdf.model.hdftypes.ListTables;
import org.apache.poi.hdf.model.hdftypes.PapxNode;
import org.apache.poi.hdf.model.hdftypes.ParagraphProperties;
import org.apache.poi.hdf.model.hdftypes.SectionProperties;
import org.apache.poi.hdf.model.hdftypes.SepxNode;
import org.apache.poi.hdf.model.hdftypes.StyleDescription;
import org.apache.poi.hdf.model.hdftypes.StyleSheet;
import org.apache.poi.hdf.model.hdftypes.TableProperties;
import org.apache.poi.hdf.model.hdftypes.TextPiece;
import org.apache.poi.hdf.model.util.BTreeSet;
import org.apache.poi.hdf.model.util.NumberFormatter;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class EventBridge implements HDFLowLevelParsingListener {
    private static int FOOTER_EVEN_INDEX = 2;
    private static int FOOTER_FIRST_INDEX = 5;
    private static int FOOTER_ODD_INDEX = 3;
    private static int HEADER_EVEN_INDEX = 0;
    private static int HEADER_FIRST_INDEX = 4;
    private static int HEADER_ODD_INDEX = 1;
    private boolean _beginHeaders;
    int _ccpFtn;
    int _ccpText;
    StyleDescription _currentStd;
    DocumentProperties _dop;
    int _fcMin;
    int _hdrOffset;
    int _hdrSize;
    ListTables _listTables;
    HDFParsingListener _listener;
    byte[] _mainDocument;
    private ArrayList _onHold;
    StyleSheet _stsh;
    byte[] _tableStream;
    BTreeSet _text = new BTreeSet();
    BTreeSet _hdrSections = new BTreeSet();
    BTreeSet _hdrParagraphs = new BTreeSet();
    BTreeSet _hdrCharacterRuns = new BTreeSet();
    int _sectionCounter = 1;
    ArrayList _hdrs = new ArrayList();
    private boolean _holdParagraph = false;
    private int _endHoldIndex = -1;

    public EventBridge(HDFParsingListener hDFParsingListener) {
        this._listener = hDFParsingListener;
    }

    private HeaderFooter createSectionHdrFtr(int i10, int i11) {
        HeaderFooter headerFooter;
        int i12;
        int i13 = 0;
        if (this._hdrSize < 50) {
            return new HeaderFooter(0, 0, 0);
        }
        int i14 = this._fcMin + this._ccpText + this._ccpFtn;
        switch (i11) {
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
                int i15 = LittleEndian.getInt(this._tableStream, (i13 * 4) + this._hdrOffset) + i14;
                int i16 = LittleEndian.getInt(this._tableStream, ((i13 + 1) * 4) + this._hdrOffset) + i14;
                headerFooter = new HeaderFooter(i11, i15, i16);
                return (i16 - i15 != 0 || i10 <= 1) ? headerFooter : createSectionHdrFtr(i11, i10 - 1);
        }
        i13 = (i10 * 6) + i12;
        int i152 = LittleEndian.getInt(this._tableStream, (i13 * 4) + this._hdrOffset) + i14;
        int i162 = LittleEndian.getInt(this._tableStream, ((i13 + 1) * 4) + this._hdrOffset) + i14;
        headerFooter = new HeaderFooter(i11, i152, i162);
        if (i162 - i152 != 0) {
            return headerFooter;
        }
    }

    private HeaderFooter[] findSectionHdrFtrs(int i10) {
        HeaderFooter[] headerFooterArr = new HeaderFooter[6];
        for (int i11 = 1; i11 < 7; i11++) {
            headerFooterArr[i11 - 1] = createSectionHdrFtr(i10, i11);
        }
        return headerFooterArr;
    }

    private void flushHeaderProps(int i10, int i11) {
        int i12 = i10;
        int i13 = i11;
        ArrayList arrayListFindProperties = BTreeSet.findProperties(i12, i13, this._hdrSections.root);
        int size = arrayListFindProperties.size();
        int i14 = 0;
        while (i14 < size) {
            SepxNode sepxNode = (SepxNode) arrayListFindProperties.get(i14);
            int iMax = Math.max(sepxNode.getStart(), i12);
            int iMin = Math.min(sepxNode.getEnd(), i13);
            ArrayList arrayListFindProperties2 = BTreeSet.findProperties(iMax, iMin, this._hdrParagraphs.root);
            int size2 = arrayListFindProperties2.size();
            for (int i15 = 0; i15 < size2; i15++) {
                PapxNode papxNode = (PapxNode) arrayListFindProperties2.get(i15);
                int iMax2 = Math.max(papxNode.getStart(), iMax);
                int iMin2 = Math.min(papxNode.getEnd(), iMin);
                paragraph(new PapxNode(iMax2, iMin2, papxNode.getPapx()));
                ArrayList arrayListFindProperties3 = BTreeSet.findProperties(iMax2, iMin2, this._hdrCharacterRuns.root);
                int size3 = arrayListFindProperties3.size();
                int i16 = 0;
                while (i16 < size3) {
                    ChpxNode chpxNode = (ChpxNode) arrayListFindProperties3.get(i16);
                    characterRun(new ChpxNode(Math.max(chpxNode.getStart(), iMax2), Math.min(chpxNode.getEnd(), iMin2), chpxNode.getChpx()));
                    i16++;
                    arrayListFindProperties = arrayListFindProperties;
                    size = size;
                }
            }
            i14++;
            i12 = i10;
            i13 = i11;
        }
    }

    private void flushHeldParagraph() {
        PapxNode papxNode = (PapxNode) this._onHold.get(0);
        byte[] papx = papxNode.getPapx();
        StyleDescription styleDescription = this._stsh.getStyleDescription(LittleEndian.getShort(papx, 0));
        ParagraphProperties paragraphProperties = (ParagraphProperties) StyleSheet.uncompressProperty(papx, this._currentStd.getPAP(), this._stsh);
        LVL level = this._listTables.getLevel(paragraphProperties.getIlfo(), paragraphProperties.getIlvl());
        ParagraphProperties paragraphProperties2 = (ParagraphProperties) StyleSheet.uncompressProperty(level._papx, paragraphProperties, this._stsh, false);
        int size = this._onHold.size() - 1;
        CharacterProperties characterProperties = (CharacterProperties) StyleSheet.uncompressProperty(level._chpx, (CharacterProperties) StyleSheet.uncompressProperty(((ChpxNode) this._onHold.get(size)).getChpx(), styleDescription.getCHP(), this._stsh), this._stsh);
        this._listener.listEntry(getBulletText(level, paragraphProperties2), characterProperties, paragraphProperties2, papxNode.getStart() - this._fcMin, papxNode.getEnd() - this._fcMin);
        for (int i10 = 1; i10 <= size; i10++) {
            characterRun((ChpxNode) this._onHold.get(i10));
        }
    }

    private String getBulletText(LVL lvl, ParagraphProperties paragraphProperties) {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 0;
        while (true) {
            char[] cArr = lvl._xst;
            if (i10 >= cArr.length) {
                break;
            }
            char c6 = cArr[i10];
            if (c6 < '\t') {
                LVL level = this._listTables.getLevel(paragraphProperties.getIlfo(), lvl._xst[i10]);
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
        byte b = lvl._ixchFollow;
        if (b == 0) {
            stringBuffer.append('\t');
        } else if (b == 1) {
            stringBuffer.append(' ');
        }
        return stringBuffer.toString();
    }

    private String getTextFromNodes(ArrayList arrayList, int i10, int i11) {
        int size = arrayList.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < size; i12++) {
            TextPiece textPiece = (TextPiece) arrayList.get(i12);
            int iMax = Math.max(i10, textPiece.getStart());
            int iMin = Math.min(i11, textPiece.getEnd());
            if (textPiece.usesUnicode()) {
                while (iMax < iMin) {
                    stringBuffer.append((char) LittleEndian.getShort(this._mainDocument, iMax));
                    iMax += 2;
                }
            } else {
                while (iMax < iMin) {
                    stringBuffer.append((int) this._mainDocument[iMax]);
                    iMax++;
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void bodySection(SepxNode sepxNode) {
        SectionProperties sectionProperties = (SectionProperties) StyleSheet.uncompressProperty(sepxNode.getSepx(), new SectionProperties(), this._stsh);
        this._hdrs.add(findSectionHdrFtrs(this._sectionCounter));
        this._listener.section(sectionProperties, sepxNode.getStart() - this._fcMin, sepxNode.getEnd() - this._fcMin);
        this._sectionCounter++;
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void characterRun(ChpxNode chpxNode) {
        if (this._beginHeaders) {
            this._hdrCharacterRuns.add(chpxNode);
        }
        int start = chpxNode.getStart();
        int end = chpxNode.getEnd();
        if (this._holdParagraph) {
            this._onHold.add(chpxNode);
            if (end >= this._endHoldIndex) {
                this._holdParagraph = false;
                this._endHoldIndex = -1;
                flushHeldParagraph();
                this._onHold = new ArrayList();
            }
        }
        CharacterProperties characterProperties = (CharacterProperties) StyleSheet.uncompressProperty(chpxNode.getChpx(), this._currentStd.getCHP(), this._stsh);
        String textFromNodes = getTextFromNodes(BTreeSet.findProperties(start, end, this._text.root), start, end);
        HDFParsingListener hDFParsingListener = this._listener;
        int i10 = this._fcMin;
        hDFParsingListener.characterRun(characterProperties, textFromNodes, start - i10, end - i10);
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void document(DocumentProperties documentProperties) {
        this._dop = documentProperties;
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void endSections() {
        for (int i10 = 1; i10 < this._sectionCounter; i10++) {
            int i11 = i10 - 1;
            HeaderFooter[] headerFooterArr = (HeaderFooter[]) this._hdrs.get(i11);
            if (!headerFooterArr[0].isEmpty()) {
                HeaderFooter headerFooter = headerFooterArr[0];
                this._listener.header(i11, 1);
                flushHeaderProps(headerFooter.getStart(), headerFooter.getEnd());
            }
            if (!headerFooterArr[1].isEmpty()) {
                HeaderFooter headerFooter2 = headerFooterArr[1];
                this._listener.header(i11, 2);
                flushHeaderProps(headerFooter2.getStart(), headerFooter2.getEnd());
            }
            if (!headerFooterArr[2].isEmpty()) {
                HeaderFooter headerFooter3 = headerFooterArr[2];
                this._listener.footer(i11, 3);
                flushHeaderProps(headerFooter3.getStart(), headerFooter3.getEnd());
            }
            if (!headerFooterArr[3].isEmpty()) {
                HeaderFooter headerFooter4 = headerFooterArr[2];
                this._listener.footer(i11, 3);
                flushHeaderProps(headerFooter4.getStart(), headerFooter4.getEnd());
            }
            if (!headerFooterArr[4].isEmpty()) {
                HeaderFooter headerFooter5 = headerFooterArr[4];
                this._listener.header(i11, 5);
                flushHeaderProps(headerFooter5.getStart(), headerFooter5.getEnd());
            }
            if (!headerFooterArr[5].isEmpty()) {
                HeaderFooter headerFooter6 = headerFooterArr[5];
                this._listener.footer(i11, 6);
                flushHeaderProps(headerFooter6.getStart(), headerFooter6.getEnd());
            }
        }
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void fonts(FontTable fontTable) {
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void hdrSection(SepxNode sepxNode) {
        this._beginHeaders = true;
        this._hdrSections.add(sepxNode);
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void lists(ListTables listTables) {
        this._listTables = listTables;
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void mainDocument(byte[] bArr) {
        this._mainDocument = bArr;
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void miscellaneous(int i10, int i11, int i12, int i13, int i14) {
        this._fcMin = i10;
        this._ccpText = i11;
        this._ccpFtn = i12;
        this._hdrOffset = i13;
        this._hdrSize = i14;
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void paragraph(PapxNode papxNode) {
        if (this._beginHeaders) {
            this._hdrParagraphs.add(papxNode);
        }
        byte[] papx = papxNode.getPapx();
        StyleDescription styleDescription = this._stsh.getStyleDescription(LittleEndian.getShort(papx, 0));
        this._currentStd = styleDescription;
        ParagraphProperties paragraphProperties = (ParagraphProperties) StyleSheet.uncompressProperty(papx, styleDescription.getPAP(), this._stsh);
        if (paragraphProperties.getFTtp() > 0) {
            this._listener.tableRowEnd((TableProperties) StyleSheet.uncompressProperty(papx, new TableProperties(), this._stsh), papxNode.getStart() - this._fcMin, papxNode.getEnd() - this._fcMin);
        } else {
            if (paragraphProperties.getIlfo() <= 0) {
                this._listener.paragraph(paragraphProperties, papxNode.getStart() - this._fcMin, papxNode.getEnd() - this._fcMin);
                return;
            }
            this._holdParagraph = true;
            this._endHoldIndex = papxNode.getEnd();
            this._onHold.add(papxNode);
        }
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void styleSheet(StyleSheet styleSheet) {
        this._stsh = styleSheet;
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void tableStream(byte[] bArr) {
        this._tableStream = bArr;
    }

    @Override // org.apache.poi.hdf.event.HDFLowLevelParsingListener
    public void text(TextPiece textPiece) {
        this._text.add(textPiece);
    }
}
