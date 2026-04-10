package org.apache.poi.hwpf.usermodel;

import A.C0542c0;
import A.C0644w3;
import A3.H2;
import Mf.f;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.NoSuchElementException;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.HWPFDocumentCore;
import org.apache.poi.hwpf.model.CHPX;
import org.apache.poi.hwpf.model.FileInformationBlock;
import org.apache.poi.hwpf.model.ListTables;
import org.apache.poi.hwpf.model.PAPX;
import org.apache.poi.hwpf.model.PropertyNode;
import org.apache.poi.hwpf.model.SEPX;
import org.apache.poi.hwpf.model.StyleSheet;
import org.apache.poi.hwpf.model.SubdocumentType;
import org.apache.poi.hwpf.sprm.CharacterSprmCompressor;
import org.apache.poi.hwpf.sprm.ParagraphSprmCompressor;
import org.apache.poi.hwpf.sprm.SprmBuffer;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public class Range {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @Deprecated
    public static final int TYPE_CHARACTER = 1;

    @Deprecated
    public static final int TYPE_LISTENTRY = 4;

    @Deprecated
    public static final int TYPE_PARAGRAPH = 0;

    @Deprecated
    public static final int TYPE_SECTION = 2;

    @Deprecated
    public static final int TYPE_TABLE = 5;

    @Deprecated
    public static final int TYPE_TEXT = 3;

    @Deprecated
    public static final int TYPE_UNDEFINED = 6;
    protected int _charEnd;
    protected boolean _charRangeFound;
    protected int _charStart;
    protected List<CHPX> _characters;
    protected HWPFDocumentCore _doc;
    protected int _end;
    protected int _parEnd;
    protected boolean _parRangeFound;
    protected int _parStart;
    protected List<PAPX> _paragraphs;
    private WeakReference<Range> _parent;
    protected int _sectionEnd;
    boolean _sectionRangeFound;
    protected int _sectionStart;
    protected List<SEPX> _sections;
    protected int _start;
    protected StringBuilder _text;
    private POILogger logger;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Range(int i10, int i11, HWPFDocumentCore hWPFDocumentCore) {
        this.logger = POILogFactory.getLogger(Range.class);
        this._start = i10;
        this._end = i11;
        this._doc = hWPFDocumentCore;
        this._sections = hWPFDocumentCore.getSectionTable().getSections();
        this._paragraphs = this._doc.getParagraphTable().getParagraphs();
        this._characters = this._doc.getCharacterTable().getTextRuns();
        this._text = this._doc.getText();
        this._parent = new WeakReference<>(null);
        sanityCheckStartEnd();
    }

    private void adjustForInsert(int i10) {
        this._end += i10;
        reset();
        Range range = this._parent.get();
        if (range != null) {
            range.adjustForInsert(i10);
        }
    }

    private static int binarySearchEnd(List<? extends PropertyNode<?>> list, int i10, int i11) {
        if (((PropertyNode) H2.g(1, list)).getEnd() <= i11) {
            return list.size() - 1;
        }
        int size = list.size() - 1;
        while (i10 <= size) {
            int i12 = (i10 + size) >>> 1;
            PropertyNode<?> propertyNode = list.get(i12);
            if (propertyNode.getEnd() < i11) {
                i10 = i12 + 1;
            } else {
                if (propertyNode.getEnd() <= i11) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return i10;
    }

    private static int binarySearchStart(List<? extends PropertyNode<?>> list, int i10) {
        int i11 = 0;
        if (list.get(0).getStart() >= i10) {
            return 0;
        }
        int size = list.size() - 1;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            PropertyNode<?> propertyNode = list.get(i12);
            if (propertyNode.getStart() < i10) {
                i11 = i12 + 1;
            } else {
                if (propertyNode.getStart() <= i10) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return i11 - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private int[] findRange(List<? extends PropertyNode<?>> list, int i10, int i11) {
        int iBinarySearchStart = binarySearchStart(list, i10);
        while (iBinarySearchStart > 0 && list.get(iBinarySearchStart - 1).getStart() >= i10) {
            iBinarySearchStart--;
        }
        int iBinarySearchEnd = binarySearchEnd(list, iBinarySearchStart, i11);
        while (iBinarySearchEnd < list.size() - 1) {
            int i12 = iBinarySearchEnd + 1;
            if (list.get(i12).getEnd() > i11) {
                break;
            }
            iBinarySearchEnd = i12;
        }
        if (iBinarySearchStart < 0 || iBinarySearchStart >= list.size() || iBinarySearchStart > iBinarySearchEnd || iBinarySearchEnd < 0 || iBinarySearchEnd >= list.size()) {
            throw new AssertionError();
        }
        return new int[]{iBinarySearchStart, iBinarySearchEnd + 1};
    }

    private void initCharacterRuns() {
        if (this._charRangeFound) {
            return;
        }
        int[] iArrFindRange = findRange(this._characters, this._start, this._end);
        this._charStart = iArrFindRange[0];
        this._charEnd = iArrFindRange[1];
        this._charRangeFound = true;
    }

    private void initParagraphs() {
        if (this._parRangeFound) {
            return;
        }
        int[] iArrFindRange = findRange(this._paragraphs, this._start, this._end);
        this._parStart = iArrFindRange[0];
        this._parEnd = iArrFindRange[1];
        this._parRangeFound = true;
    }

    private void initSections() {
        if (this._sectionRangeFound) {
            return;
        }
        int[] iArrFindRange = findRange(this._sections, this._sectionStart, this._start, this._end);
        this._sectionStart = iArrFindRange[0];
        this._sectionEnd = iArrFindRange[1];
        this._sectionRangeFound = true;
    }

    private void sanityCheckStartEnd() {
        int i10 = this._start;
        if (i10 < 0) {
            throw new IllegalArgumentException("Range start must not be negative. Given " + this._start);
        }
        if (this._end >= i10) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("The end (");
        sb2.append(this._end);
        sb2.append(") must not be before the start (");
        throw new IllegalArgumentException(C0542c0.k(sb2, ")", this._start));
    }

    public static String stripFields(String str) {
        if (str.indexOf(19) == -1) {
            return str;
        }
        while (str.indexOf(19) > -1 && str.indexOf(21) > -1) {
            int iIndexOf = str.indexOf(19);
            int i10 = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(19, i10);
            int iIndexOf3 = str.indexOf(20, i10);
            int iLastIndexOf = str.lastIndexOf(21);
            if (iLastIndexOf < iIndexOf) {
                return str;
            }
            if (iIndexOf2 == -1 && iIndexOf3 == -1) {
                return str.substring(0, iIndexOf) + str.substring(iLastIndexOf + 1);
            }
            if (iIndexOf3 == -1 || (iIndexOf3 >= iIndexOf2 && iIndexOf2 != -1)) {
                str = str.substring(0, iIndexOf) + str.substring(iLastIndexOf + 1);
            } else {
                str = str.substring(0, iIndexOf) + str.substring(iIndexOf3 + 1, iLastIndexOf) + str.substring(iLastIndexOf + 1);
            }
        }
        return str;
    }

    public void adjustFIB(int i10) {
        FileInformationBlock fileInformationBlock = this._doc.getFileInformationBlock();
        int i11 = 0;
        for (SubdocumentType subdocumentType : SubdocumentType.ORDERED) {
            int subdocumentTextStreamLength = fileInformationBlock.getSubdocumentTextStreamLength(subdocumentType);
            i11 += subdocumentTextStreamLength;
            if (this._start <= i11) {
                fileInformationBlock.setSubdocumentTextStreamLength(subdocumentType, subdocumentTextStreamLength + i10);
                return;
            }
        }
    }

    public void delete() {
        initAll();
        int size = this._sections.size();
        int size2 = this._characters.size();
        int size3 = this._paragraphs.size();
        for (int i10 = this._charStart; i10 < size2; i10++) {
            CHPX chpx = this._characters.get(i10);
            int i11 = this._start;
            chpx.adjustForDelete(i11, this._end - i11);
        }
        for (int i12 = this._parStart; i12 < size3; i12++) {
            PAPX papx = this._paragraphs.get(i12);
            int i13 = this._start;
            papx.adjustForDelete(i13, this._end - i13);
        }
        for (int i14 = this._sectionStart; i14 < size; i14++) {
            SEPX sepx = this._sections.get(i14);
            int i15 = this._start;
            sepx.adjustForDelete(i15, this._end - i15);
        }
        HWPFDocumentCore hWPFDocumentCore = this._doc;
        if (hWPFDocumentCore instanceof HWPFDocument) {
            BookmarksImpl bookmarksImpl = (BookmarksImpl) ((HWPFDocument) hWPFDocumentCore).getBookmarks();
            int i16 = this._start;
            bookmarksImpl.afterDelete(i16, this._end - i16);
        }
        this._text.delete(this._start, this._end);
        Range range = this._parent.get();
        if (range != null) {
            range.adjustForInsert(-(this._end - this._start));
        }
        adjustFIB(-(this._end - this._start));
    }

    public CharacterRun getCharacterRun(int i10) {
        short istd;
        initCharacterRuns();
        int i11 = this._charStart;
        if (i10 + i11 >= this._charEnd) {
            StringBuilder sbG = f.g(i10, "CHPX #", " (");
            sbG.append(i10 + this._charStart);
            sbG.append(") not in range [");
            sbG.append(this._charStart);
            sbG.append("; ");
            throw new IndexOutOfBoundsException(C0542c0.k(sbG, ")", this._charEnd));
        }
        CHPX chpx = this._characters.get(i10 + i11);
        if (chpx == null) {
            return null;
        }
        if (this instanceof Paragraph) {
            istd = ((Paragraph) this)._istd;
        } else {
            int[] iArrFindRange = findRange(this._paragraphs, Math.max(chpx.getStart(), this._start), Math.min(chpx.getEnd(), this._end));
            initParagraphs();
            if (Math.max(iArrFindRange[0], this._parStart) >= this._paragraphs.size()) {
                return null;
            }
            istd = this._paragraphs.get(iArrFindRange[0]).getIstd();
        }
        return new CharacterRun(chpx, this._doc.getStyleSheet(), istd, this);
    }

    public HWPFDocumentCore getDocument() {
        return this._doc;
    }

    public int getEndOffset() {
        return this._end;
    }

    public Paragraph getParagraph(int i10) {
        initParagraphs();
        int i11 = this._parStart;
        if (i10 + i11 < this._parEnd) {
            return Paragraph.newParagraph(this, this._paragraphs.get(i10 + i11));
        }
        StringBuilder sbG = f.g(i10, "Paragraph #", " (");
        sbG.append(i10 + this._parStart);
        sbG.append(") not in range [");
        sbG.append(this._parStart);
        sbG.append("; ");
        throw new IndexOutOfBoundsException(C0542c0.k(sbG, ")", this._parEnd));
    }

    public Section getSection(int i10) {
        initSections();
        return new Section(this._sections.get(i10 + this._sectionStart), this);
    }

    public int getStartOffset() {
        return this._start;
    }

    public Table getTable(Paragraph paragraph) {
        if (!paragraph.isInTable()) {
            throw new IllegalArgumentException("This paragraph doesn't belong to a table");
        }
        if (paragraph._parent.get() != this) {
            throw new IllegalArgumentException("This paragraph is not a child of this range instance");
        }
        paragraph.initAll();
        int tableLevel = paragraph.getTableLevel();
        int i10 = paragraph._parStart;
        if (i10 != 0) {
            Paragraph paragraphNewParagraph = Paragraph.newParagraph(this, this._paragraphs.get(i10 - 1));
            if (paragraphNewParagraph.isInTable() && paragraphNewParagraph.getTableLevel() == tableLevel && paragraphNewParagraph._sectionEnd >= paragraph._sectionStart) {
                throw new IllegalArgumentException("This paragraph is not the first one in the table");
            }
        }
        Range overallRange = this._doc.getOverallRange();
        int size = this._paragraphs.size();
        while (i10 < size - 1) {
            int i11 = i10 + 1;
            Paragraph paragraphNewParagraph2 = Paragraph.newParagraph(overallRange, this._paragraphs.get(i11));
            if (!paragraphNewParagraph2.isInTable() || paragraphNewParagraph2.getTableLevel() < tableLevel) {
                break;
            }
            i10 = i11;
        }
        initAll();
        if (i10 >= this._parEnd) {
            POILogger pOILogger = this.logger;
            String strK = C0644w3.k(new StringBuilder("["), this._parStart, "; ", i10, ")");
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(this._parStart);
            sb2.append("; ");
            pOILogger.log(5, "The table's bounds ", strK, " fall outside of this Range paragraphs numbers ", C0542c0.k(sb2, ")", this._parEnd));
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("The table's end is negative, which isn't allowed!");
        }
        return new Table(paragraph.getStartOffset(), this._paragraphs.get(i10).getEnd(), this, paragraph.getTableLevel());
    }

    public void initAll() {
        initCharacterRuns();
        initParagraphs();
        initSections();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharacterRun insertAfter(String str) {
        initAll();
        this._text.insert(this._end, str);
        this._doc.getCharacterTable().adjustForInsert(this._charEnd - 1, str.length());
        this._doc.getParagraphTable().adjustForInsert(this._parEnd - 1, str.length());
        this._doc.getSectionTable().adjustForInsert(this._sectionEnd - 1, str.length());
        HWPFDocumentCore hWPFDocumentCore = this._doc;
        if (hWPFDocumentCore instanceof HWPFDocument) {
            ((BookmarksImpl) ((HWPFDocument) hWPFDocumentCore).getBookmarks()).afterInsert(this._end, str.length());
        }
        adjustForInsert(str.length());
        return getCharacterRun(numCharacterRuns() - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CharacterRun insertBefore(String str) {
        initAll();
        this._text.insert(this._start, str);
        this._doc.getCharacterTable().adjustForInsert(this._charStart, str.length());
        this._doc.getParagraphTable().adjustForInsert(this._parStart, str.length());
        this._doc.getSectionTable().adjustForInsert(this._sectionStart, str.length());
        HWPFDocumentCore hWPFDocumentCore = this._doc;
        if (hWPFDocumentCore instanceof HWPFDocument) {
            ((BookmarksImpl) ((HWPFDocument) hWPFDocumentCore).getBookmarks()).afterInsert(this._start, str.length());
        }
        adjustForInsert(str.length());
        adjustFIB(str.length());
        return getCharacterRun(0);
    }

    public Table insertTableBefore(short s9, int i10) {
        ParagraphProperties paragraphProperties = new ParagraphProperties();
        paragraphProperties.setFInTable(true);
        paragraphProperties.setItap(1);
        int i11 = this._end;
        for (int i12 = 0; i12 < i10; i12++) {
            Paragraph paragraphInsertBefore = insertBefore(paragraphProperties, 4095);
            paragraphInsertBefore.insertAfter(String.valueOf((char) 7));
            for (int i13 = 1; i13 < s9; i13++) {
                paragraphInsertBefore = paragraphInsertBefore.insertAfter(paragraphProperties, 4095);
                paragraphInsertBefore.insertAfter(String.valueOf((char) 7));
            }
            paragraphInsertBefore.insertAfter(paragraphProperties, 4095, String.valueOf((char) 7)).setTableRowEnd(new TableProperties(s9));
        }
        int i14 = this._end - i11;
        int i15 = this._start;
        return new Table(i15, i14 + i15, this, 1);
    }

    public int numCharacterRuns() {
        initCharacterRuns();
        return this._charEnd - this._charStart;
    }

    public int numParagraphs() {
        initParagraphs();
        return this._parEnd - this._parStart;
    }

    public int numSections() {
        initSections();
        return this._sectionEnd - this._sectionStart;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void replaceText(String str, boolean z4) {
        if (z4) {
            int endOffset = getEndOffset();
            insertAfter(str);
            new Range(getStartOffset(), endOffset, this).delete();
        } else {
            int startOffset = getStartOffset();
            int endOffset2 = getEndOffset();
            insertBefore(str);
            new Range(str.length() + startOffset, str.length() + endOffset2, this).delete();
        }
    }

    public void reset() {
        this._charRangeFound = false;
        this._parRangeFound = false;
        this._sectionRangeFound = false;
    }

    public boolean sanityCheck() {
        int i10 = this._start;
        if (i10 < 0) {
            throw new AssertionError();
        }
        if (i10 > this._text.length()) {
            throw new AssertionError();
        }
        int i11 = this._end;
        if (i11 < 0) {
            throw new AssertionError();
        }
        if (i11 > this._text.length()) {
            throw new AssertionError();
        }
        if (this._start > this._end) {
            throw new AssertionError();
        }
        if (this._charRangeFound) {
            for (int i12 = this._charStart; i12 < this._charEnd; i12++) {
                CHPX chpx = this._characters.get(i12);
                if (Math.max(this._start, chpx.getStart()) >= Math.min(this._end, chpx.getEnd())) {
                    throw new AssertionError();
                }
            }
        }
        if (!this._parRangeFound) {
            return true;
        }
        for (int i13 = this._parStart; i13 < this._parEnd; i13++) {
            PAPX papx = this._paragraphs.get(i13);
            if (Math.max(this._start, papx.getStart()) >= Math.min(this._end, papx.getEnd())) {
                throw new AssertionError();
            }
        }
        return true;
    }

    public String text() {
        return this._text.substring(this._start, this._end);
    }

    public String toString() {
        return "Range from " + getStartOffset() + " to " + getEndOffset() + " (chars)";
    }

    @Deprecated
    public int type() {
        return 6;
    }

    @Deprecated
    public boolean usesUnicode() {
        return true;
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:7:0x0011 */
    private int[] findRange(List<? extends PropertyNode<?>> list, int i10, int i11, int i12) {
        PropertyNode<?> propertyNode;
        if (list.size() == i10) {
            return new int[]{i10, i10};
        }
        PropertyNode<?> propertyNode2 = list.get(i10);
        while (true) {
            propertyNode = propertyNode2;
            if (propertyNode != null && (propertyNode.getEnd() > i11 || i10 >= list.size() - 1)) {
                break;
            }
            i10++;
            if (i10 >= list.size()) {
                return new int[]{0, 0};
            }
            propertyNode2 = list.get(i10);
        }
        if (propertyNode.getStart() > i12) {
            return new int[]{0, 0};
        }
        if (propertyNode.getEnd() <= i11) {
            return new int[]{list.size(), list.size()};
        }
        for (int i13 = i10; i13 < list.size(); i13++) {
            PropertyNode<?> propertyNode3 = list.get(i13);
            if (propertyNode3 != null && (propertyNode3.getStart() >= i12 || propertyNode3.getEnd() > i12)) {
                if (propertyNode3.getStart() < i12) {
                    return new int[]{i10, i13 + 1};
                }
                return new int[]{i10, i13};
            }
        }
        return new int[]{i10, list.size()};
    }

    @Internal
    public void replaceText(String str, String str2, int i10) {
        int startOffset = getStartOffset() + i10;
        new Range(startOffset, str.length() + startOffset, this).insertBefore(str2);
        new Range(str2.length() + startOffset, str2.length() + str.length() + startOffset, this).delete();
    }

    @Deprecated
    public CharacterRun insertAfter(String str, CharacterProperties characterProperties) {
        initAll();
        this._doc.getCharacterTable().insert(this._charEnd, this._end, new SprmBuffer(CharacterSprmCompressor.compressCharacterProperty(characterProperties, this._doc.getStyleSheet().getCharacterStyle(this._paragraphs.get(this._parEnd - 1).getIstd())), 0));
        this._charEnd++;
        return insertAfter(str);
    }

    @Deprecated
    public CharacterRun insertBefore(String str, CharacterProperties characterProperties) {
        initAll();
        this._doc.getCharacterTable().insert(this._charStart, this._start, new SprmBuffer(CharacterSprmCompressor.compressCharacterProperty(characterProperties, this._doc.getStyleSheet().getCharacterStyle(this._paragraphs.get(this._parStart).getIstd())), 0));
        return insertBefore(str);
    }

    public Range(int i10, int i11, Range range) {
        this.logger = POILogFactory.getLogger(Range.class);
        this._start = i10;
        this._end = i11;
        this._doc = range._doc;
        this._sections = range._sections;
        this._paragraphs = range._paragraphs;
        this._characters = range._characters;
        this._text = range._text;
        this._parent = new WeakReference<>(range);
        sanityCheckStartEnd();
    }

    public void replaceText(String str, String str2) {
        boolean z4 = true;
        while (z4) {
            int iIndexOf = text().indexOf(str);
            if (iIndexOf >= 0) {
                replaceText(str, str2, iIndexOf);
            } else {
                z4 = false;
            }
        }
    }

    @Deprecated
    public Paragraph insertAfter(ParagraphProperties paragraphProperties, int i10) {
        return insertAfter(paragraphProperties, i10, "\r");
    }

    @Deprecated
    public Paragraph insertBefore(ParagraphProperties paragraphProperties, int i10) {
        return insertBefore(paragraphProperties, i10, "\r");
    }

    @Deprecated
    public Paragraph insertAfter(ParagraphProperties paragraphProperties, int i10, String str) {
        initAll();
        StyleSheet styleSheet = this._doc.getStyleSheet();
        ParagraphProperties paragraphStyle = styleSheet.getParagraphStyle(i10);
        CharacterProperties characterStyle = styleSheet.getCharacterStyle(i10);
        byte[] bArrCompressParagraphProperty = ParagraphSprmCompressor.compressParagraphProperty(paragraphProperties, paragraphStyle);
        byte[] bArr = new byte[bArrCompressParagraphProperty.length + 2];
        LittleEndian.putShort(bArr, (short) i10);
        System.arraycopy(bArrCompressParagraphProperty, 0, bArr, 2, bArrCompressParagraphProperty.length);
        this._doc.getParagraphTable().insert(this._parEnd, this._end, new SprmBuffer(bArr, 2));
        this._parEnd++;
        insertAfter(str, characterStyle);
        return getParagraph(numParagraphs() - 1);
    }

    @Deprecated
    public Paragraph insertBefore(ParagraphProperties paragraphProperties, int i10, String str) {
        initAll();
        StyleSheet styleSheet = this._doc.getStyleSheet();
        ParagraphProperties paragraphStyle = styleSheet.getParagraphStyle(i10);
        CharacterProperties characterStyle = styleSheet.getCharacterStyle(i10);
        byte[] bArrCompressParagraphProperty = ParagraphSprmCompressor.compressParagraphProperty(paragraphProperties, paragraphStyle);
        byte[] bArr = new byte[bArrCompressParagraphProperty.length + 2];
        LittleEndian.putShort(bArr, (short) i10);
        System.arraycopy(bArrCompressParagraphProperty, 0, bArr, 2, bArrCompressParagraphProperty.length);
        this._doc.getParagraphTable().insert(this._parStart, this._start, new SprmBuffer(bArr, 2));
        insertBefore(str, characterStyle);
        return getParagraph(0);
    }

    @Deprecated
    public Range(int i10, int i11, int i12, Range range) {
        this.logger = POILogFactory.getLogger(Range.class);
        this._doc = range._doc;
        this._sections = range._sections;
        this._paragraphs = range._paragraphs;
        this._characters = range._characters;
        this._text = range._text;
        this._parent = new WeakReference<>(range);
        sanityCheckStartEnd();
    }

    @Deprecated
    public Table insertBefore(TableProperties tableProperties, int i10) {
        ParagraphProperties paragraphProperties = new ParagraphProperties();
        paragraphProperties.setFInTable(true);
        paragraphProperties.setItap(1);
        int i11 = this._end;
        short itcMac = tableProperties.getItcMac();
        for (int i12 = 0; i12 < i10; i12++) {
            Paragraph paragraphInsertBefore = insertBefore(paragraphProperties, 4095);
            paragraphInsertBefore.insertAfter(String.valueOf((char) 7));
            for (int i13 = 1; i13 < itcMac; i13++) {
                paragraphInsertBefore = paragraphInsertBefore.insertAfter(paragraphProperties, 4095);
                paragraphInsertBefore.insertAfter(String.valueOf((char) 7));
            }
            paragraphInsertBefore.insertAfter(paragraphProperties, 4095, String.valueOf((char) 7)).setTableRowEnd(tableProperties);
        }
        int i14 = this._end - i11;
        int i15 = this._start;
        return new Table(i15, i14 + i15, this, 1);
    }

    @Deprecated
    public ListEntry insertAfter(ParagraphProperties paragraphProperties, int i10, int i11, int i12) {
        ListTables listTables = this._doc.getListTables();
        if (listTables.getLevel(i10, i11) != null) {
            paragraphProperties.setIlfo(listTables.getOverrideIndexFromListID(i10));
            paragraphProperties.setIlvl((byte) i11);
            return (ListEntry) insertAfter(paragraphProperties, i12);
        }
        throw new NoSuchElementException("The specified list and level do not exist");
    }

    @Deprecated
    public ListEntry insertBefore(ParagraphProperties paragraphProperties, int i10, int i11, int i12) {
        ListTables listTables = this._doc.getListTables();
        if (listTables.getLevel(i10, i11) != null) {
            paragraphProperties.setIlfo(listTables.getOverrideIndexFromListID(i10));
            paragraphProperties.setIlvl((byte) i11);
            return (ListEntry) insertBefore(paragraphProperties, i12);
        }
        throw new NoSuchElementException("The specified list and level do not exist");
    }
}
