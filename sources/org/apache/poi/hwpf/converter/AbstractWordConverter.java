package org.apache.poi.hwpf.converter;

import A.C0644w3;
import A.S;
import A.W;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.poi.hpsf.SummaryInformation;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.HWPFDocumentCore;
import org.apache.poi.hwpf.converter.AbstractWordUtils;
import org.apache.poi.hwpf.converter.FontReplacer;
import org.apache.poi.hwpf.model.FieldsDocumentPart;
import org.apache.poi.hwpf.usermodel.Bookmark;
import org.apache.poi.hwpf.usermodel.Bookmarks;
import org.apache.poi.hwpf.usermodel.CharacterRun;
import org.apache.poi.hwpf.usermodel.Field;
import org.apache.poi.hwpf.usermodel.Notes;
import org.apache.poi.hwpf.usermodel.OfficeDrawing;
import org.apache.poi.hwpf.usermodel.Paragraph;
import org.apache.poi.hwpf.usermodel.Picture;
import org.apache.poi.hwpf.usermodel.PictureType;
import org.apache.poi.hwpf.usermodel.Range;
import org.apache.poi.hwpf.usermodel.Section;
import org.apache.poi.hwpf.usermodel.Table;
import org.apache.poi.hwpf.usermodel.TableCell;
import org.apache.poi.hwpf.usermodel.TableRow;
import org.apache.poi.poifs.filesystem.Entry;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractWordConverter {
    private static final byte BEL_MARK = 7;
    private static final byte FIELD_BEGIN_MARK = 19;
    private static final byte FIELD_END_MARK = 21;
    private static final byte FIELD_SEPARATOR_MARK = 20;
    private static final byte SPECCHAR_AUTONUMBERED_FOOTNOTE_REFERENCE = 2;
    private static final byte SPECCHAR_DRAWN_OBJECT = 8;
    protected static final char UNICODECHAR_NONBREAKING_HYPHEN = 8209;
    protected static final char UNICODECHAR_NO_BREAK_SPACE = 160;
    protected static final char UNICODECHAR_ZERO_WIDTH_SPACE = 8203;
    private final Set<Bookmark> bookmarkStack = new LinkedHashSet();
    private FontReplacer fontReplacer = new DefaultFontReplacer();
    private POILogger log = POILogFactory.getLogger(getClass());
    private AbstractWordUtils.NumberingState numberingState = new AbstractWordUtils.NumberingState();
    private PicturesManager picturesManager;
    private static final POILogger logger = POILogFactory.getLogger(AbstractWordConverter.class);
    private static final Pattern PATTERN_HYPERLINK_EXTERNAL = Pattern.compile("^[ \\t\\r\\n]*HYPERLINK \"(.*)\".*$");
    private static final Pattern PATTERN_HYPERLINK_LOCAL = Pattern.compile("^[ \\t\\r\\n]*HYPERLINK \\\\l \"(.*)\"[ ](.*)$");
    private static final Pattern PATTERN_PAGEREF = Pattern.compile("^[ \\t\\r\\n]*PAGEREF ([^ ]*)[ \\t\\r\\n]*\\\\h.*$");

    public static class DeadFieldBoundaries {
        final int beginMark;
        final int endMark;
        final int separatorMark;

        public DeadFieldBoundaries(int i10, int i11, int i12) {
            this.beginMark = i10;
            this.separatorMark = i11;
            this.endMark = i12;
        }
    }

    public static final class Structure implements Comparable<Structure> {
        final int end;
        final int start;
        final Object structure;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Structure(Bookmark bookmark) {
            this.start = bookmark.getStart();
            this.end = bookmark.getEnd();
            this.structure = bookmark;
        }

        public String toString() {
            return "Structure [" + this.start + "; " + this.end + "): " + this.structure.toString();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
        @Override // java.lang.Comparable
        public int compareTo(Structure structure) {
            int i10 = this.start;
            int i11 = structure.start;
            if (i10 < i11) {
                return -1;
            }
            return i10 == i11 ? 0 : 1;
        }

        public Structure(DeadFieldBoundaries deadFieldBoundaries, int i10, int i11) {
            this.start = i10;
            this.end = i11;
            this.structure = deadFieldBoundaries;
        }

        public Structure(Field field) {
            this.start = field.getFieldStartOffset();
            this.end = field.getFieldEndOffset();
            this.structure = field;
        }
    }

    private static void addToStructures(List<Structure> list, Structure structure) {
        Iterator<Structure> it = list.iterator();
        while (it.hasNext()) {
            Structure next = it.next();
            int i10 = next.start;
            int i11 = structure.start;
            if (i10 <= i11 && next.end >= i11) {
                return;
            }
            if ((i11 < i10 && i10 < structure.end) || ((i11 < i10 && next.end <= structure.end) || (i11 <= i10 && next.end < structure.end))) {
                it.remove();
            }
        }
        list.add(structure);
    }

    private int[] tryDeadField_lookupFieldSeparatorEnd(HWPFDocumentCore hWPFDocumentCore, Range range, int i10) {
        int i11 = i10 + 1;
        int i12 = -1;
        while (true) {
            if (i11 >= range.numCharacterRuns()) {
                i11 = -1;
                break;
            }
            String strText = range.getCharacterRun(i11).text();
            if (strText.getBytes().length != 0) {
                byte b = strText.getBytes()[0];
                if (b == 19) {
                    int[] iArrTryDeadField_lookupFieldSeparatorEnd = tryDeadField_lookupFieldSeparatorEnd(hWPFDocumentCore, range, i11);
                    if (iArrTryDeadField_lookupFieldSeparatorEnd != null) {
                        i11 = iArrTryDeadField_lookupFieldSeparatorEnd[1];
                    }
                } else if (b == 20) {
                    if (i12 != -1) {
                        return null;
                    }
                    i12 = i11;
                } else if (strText.getBytes()[0] == 21) {
                    break;
                }
            }
            i11++;
        }
        if (i12 == -1 || i11 == -1) {
            return null;
        }
        return new int[]{i12, i11};
    }

    public void afterProcess() {
    }

    public FontReplacer.Triplet getCharacterRunTriplet(CharacterRun characterRun) {
        FontReplacer.Triplet triplet = new FontReplacer.Triplet();
        triplet.bold = characterRun.isBold();
        triplet.italic = characterRun.isItalic();
        triplet.fontName = characterRun.getFontName();
        return getFontReplacer().update(triplet);
    }

    public abstract Document getDocument();

    public FontReplacer getFontReplacer() {
        return this.fontReplacer;
    }

    public int getNumberColumnsSpanned(int[] iArr, int i10, TableCell tableCell) {
        int i11 = 0;
        while (iArr[i10] < tableCell.getWidth() + tableCell.getLeftEdge()) {
            i11++;
            i10++;
        }
        return i11;
    }

    public int getNumberRowsSpanned(Table table, int[] iArr, int i10, int i11, TableCell tableCell) {
        int i12 = 1;
        if (!tableCell.isFirstVerticallyMerged()) {
            return 1;
        }
        int iNumRows = table.numRows();
        for (int i13 = i10 + 1; i13 < iNumRows; i13++) {
            TableRow row = table.getRow(i13);
            if (i11 >= row.numCells()) {
                break;
            }
            int i14 = 0;
            int numberColumnsSpanned = 0;
            while (true) {
                if (i14 < row.numCells()) {
                    TableCell cell = row.getCell(i14);
                    if (!cell.isVerticallyMerged() || cell.isFirstVerticallyMerged()) {
                        int numberColumnsSpanned2 = getNumberColumnsSpanned(iArr, numberColumnsSpanned, cell);
                        numberColumnsSpanned += numberColumnsSpanned2;
                        if (numberColumnsSpanned2 != 0) {
                            TableCell cell2 = row.getCell(i11);
                            if (!cell2.isVerticallyMerged() || cell2.isFirstVerticallyMerged()) {
                                break;
                            }
                            i12++;
                        }
                    } else {
                        numberColumnsSpanned = getNumberColumnsSpanned(iArr, numberColumnsSpanned, cell) + numberColumnsSpanned;
                    }
                    i14++;
                }
            }
        }
        return i12;
    }

    public PicturesManager getPicturesManager() {
        return this.picturesManager;
    }

    public abstract void outputCharacters(Element element, CharacterRun characterRun, String str);

    public abstract void processBookmarks(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, List<Bookmark> list);

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:226:0x03e0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0267  */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r19v0, types: [org.apache.poi.hwpf.converter.AbstractWordConverter] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v26, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v30, types: [org.apache.poi.hwpf.model.PicturesTable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean processCharacters(HWPFDocumentCore hWPFDocumentCore, int i10, Range range, Element element) {
        boolean z4;
        ?? r22;
        Iterator it;
        boolean z7;
        String strText;
        int i11 = 0;
        if (range == null) {
            return false;
        }
        LinkedList linkedList = new LinkedList();
        boolean z10 = hWPFDocumentCore instanceof HWPFDocument;
        char c6 = 19;
        boolean z11 = true;
        if (z10) {
            HWPFDocument hWPFDocument = (HWPFDocument) hWPFDocumentCore;
            Map<Integer, List<Bookmark>> bookmarksStartedBetween = hWPFDocument.getBookmarks().getBookmarksStartedBetween(range.getStartOffset(), range.getEndOffset());
            if (bookmarksStartedBetween != null) {
                Iterator<List<Bookmark>> it2 = bookmarksStartedBetween.values().iterator();
                while (it2.hasNext()) {
                    for (Bookmark bookmark : it2.next()) {
                        if (!this.bookmarkStack.contains(bookmark)) {
                            addToStructures(linkedList, new Structure(bookmark));
                        }
                    }
                }
            }
            int i12 = 0;
            while (i12 < range.numCharacterRuns()) {
                CharacterRun characterRun = range.getCharacterRun(i12);
                if (characterRun == null) {
                    throw new AssertionError();
                }
                if (characterRun.getStartOffset() >= -1 && (strText = characterRun.text()) != null && strText.length() != 0 && strText.charAt(i11) == c6) {
                    Field fieldByStartOffset = hWPFDocument.getFields().getFieldByStartOffset(FieldsDocumentPart.MAIN, characterRun.getStartOffset());
                    if (fieldByStartOffset != null) {
                        addToStructures(linkedList, new Structure(fieldByStartOffset));
                    } else {
                        int[] iArrTryDeadField_lookupFieldSeparatorEnd = tryDeadField_lookupFieldSeparatorEnd(hWPFDocumentCore, range, i12);
                        if (iArrTryDeadField_lookupFieldSeparatorEnd != null) {
                            addToStructures(linkedList, new Structure(new DeadFieldBoundaries(i12, iArrTryDeadField_lookupFieldSeparatorEnd[i11], iArrTryDeadField_lookupFieldSeparatorEnd[1]), characterRun.getStartOffset(), range.getCharacterRun(iArrTryDeadField_lookupFieldSeparatorEnd[1]).getEndOffset()));
                            i12 = iArrTryDeadField_lookupFieldSeparatorEnd[1];
                        }
                    }
                }
                i12++;
                i11 = 0;
                c6 = 19;
            }
        }
        ArrayList arrayList = new ArrayList(linkedList);
        Collections.sort(arrayList);
        int startOffset = range.getStartOffset();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Structure structure = (Structure) it3.next();
            int i13 = structure.start;
            if (i13 != startOffset) {
                processCharacters(hWPFDocumentCore, i10, new Range(startOffset, i13, range) { // from class: org.apache.poi.hwpf.converter.AbstractWordConverter.1
                    @Override // org.apache.poi.hwpf.usermodel.Range
                    public String toString() {
                        return "BetweenStructuresSubrange " + super.toString();
                    }
                }, element);
            }
            Object obj = structure.structure;
            if (obj instanceof Bookmark) {
                LinkedList linkedList2 = new LinkedList();
                Bookmarks bookmarks = ((HWPFDocument) hWPFDocumentCore).getBookmarks();
                int i14 = structure.start;
                for (Bookmark bookmark2 : bookmarks.getBookmarksStartedBetween(i14, i14 + 1).values().iterator().next()) {
                    if (bookmark2.getStart() == structure.start && bookmark2.getEnd() == structure.end) {
                        linkedList2.add(bookmark2);
                    }
                }
                this.bookmarkStack.addAll(linkedList2);
                try {
                    processBookmarks(hWPFDocumentCore, element, new Range(structure.start, Math.min(range.getEndOffset(), structure.end), range) { // from class: org.apache.poi.hwpf.converter.AbstractWordConverter.2
                        @Override // org.apache.poi.hwpf.usermodel.Range
                        public String toString() {
                            return "BookmarksSubrange " + super.toString();
                        }
                    }, i10, linkedList2);
                } finally {
                    this.bookmarkStack.removeAll(linkedList2);
                }
            } else if (obj instanceof Field) {
                processField((HWPFDocument) hWPFDocumentCore, range, i10, (Field) obj, element);
            } else {
                if (!(obj instanceof DeadFieldBoundaries)) {
                    throw new UnsupportedOperationException("NYI: " + structure.structure.getClass());
                }
                DeadFieldBoundaries deadFieldBoundaries = (DeadFieldBoundaries) obj;
                it = it3;
                z7 = z11;
                processDeadField(hWPFDocumentCore, element, range, i10, deadFieldBoundaries.beginMark, deadFieldBoundaries.separatorMark, deadFieldBoundaries.endMark);
                startOffset = Math.min(range.getEndOffset(), structure.end);
                z11 = z7;
                it3 = it;
            }
            it = it3;
            z7 = z11;
            startOffset = Math.min(range.getEndOffset(), structure.end);
            z11 = z7;
            it3 = it;
        }
        boolean z12 = z11;
        if (startOffset != range.getStartOffset()) {
            if (startOffset <= range.getEndOffset()) {
                if (startOffset < range.getEndOffset()) {
                    processCharacters(hWPFDocumentCore, i10, new Range(startOffset, range.getEndOffset(), range) { // from class: org.apache.poi.hwpf.converter.AbstractWordConverter.3
                        @Override // org.apache.poi.hwpf.usermodel.Range
                        public String toString() {
                            return "AfterStructureSubrange " + super.toString();
                        }
                    }, element);
                }
                return z12;
            }
            logger.log(5, "Latest structure in ", range, C0644w3.i(" ended at #", startOffset), " after range boundaries [", range.getStartOffset() + "; " + range.getEndOffset(), ")");
            return z12;
        }
        int i15 = 0;
        boolean z13 = false;
        ?? r13 = z12;
        while (i15 < range.numCharacterRuns()) {
            CharacterRun characterRun2 = range.getCharacterRun(i15);
            if (characterRun2 == null) {
                throw new AssertionError();
            }
            if (z10) {
                HWPFDocument hWPFDocument2 = (HWPFDocument) hWPFDocumentCore;
                if (hWPFDocument2.getPicturesTable().hasPicture(characterRun2)) {
                    processImage(element, characterRun2.text().charAt(0) == r13 ? r13 : 0, hWPFDocument2.getPicturesTable().extractPicture(characterRun2, r13));
                } else {
                    String strText2 = characterRun2.text();
                    if (strText2.getBytes().length != 0) {
                        if (characterRun2.isSpecialCharacter()) {
                            if (strText2.charAt(0) == 2 && z10) {
                                processNoteAnchor((HWPFDocument) hWPFDocumentCore, characterRun2, element);
                                r22 = 1;
                            } else if (strText2.charAt(0) == '\b' && z10) {
                                processDrawnObject((HWPFDocument) hWPFDocumentCore, characterRun2, element);
                            } else if (characterRun2.isOle2() && z10) {
                                processOle2((HWPFDocument) hWPFDocumentCore, characterRun2, element);
                            } else if (characterRun2.isSymbol() && z10) {
                                processSymbol((HWPFDocument) hWPFDocumentCore, characterRun2, element);
                            }
                        } else if (strText2.getBytes()[0] != 19) {
                            if (strText2.getBytes()[0] != 20 && strText2.getBytes()[0] != 21 && !characterRun2.isSpecialCharacter() && !characterRun2.isObj() && !characterRun2.isOle2()) {
                                if (strText2.endsWith("\r") || (strText2.charAt(strText2.length() - r13) == 7 && i10 != Integer.MIN_VALUE)) {
                                    strText2 = S.i(strText2, r13, 0);
                                }
                                StringBuilder sb2 = new StringBuilder();
                                for (char c10 : strText2.toCharArray()) {
                                    if (c10 == 11) {
                                        if (sb2.length() > 0) {
                                            outputCharacters(element, characterRun2, sb2.toString());
                                            sb2.setLength(0);
                                        }
                                        processLineBreak(element, characterRun2);
                                    } else if (c10 == 30) {
                                        sb2.append(UNICODECHAR_NONBREAKING_HYPHEN);
                                    } else if (c10 == 31) {
                                        sb2.append(UNICODECHAR_ZERO_WIDTH_SPACE);
                                    } else if (c10 >= ' ' || c10 == '\t' || c10 == '\n' || c10 == '\r') {
                                        sb2.append(c10);
                                    }
                                }
                                if (sb2.length() > 0) {
                                    outputCharacters(element, characterRun2, sb2.toString());
                                    z4 = false;
                                    sb2.setLength(0);
                                } else {
                                    z4 = false;
                                }
                                z13 |= strText2.trim().length() != 0 ? true : z4;
                            }
                            r22 = 1;
                        } else if (z10) {
                            HWPFDocument hWPFDocument3 = (HWPFDocument) hWPFDocumentCore;
                            Field fieldByStartOffset2 = hWPFDocument3.getFields().getFieldByStartOffset(FieldsDocumentPart.MAIN, characterRun2.getStartOffset());
                            if (fieldByStartOffset2 != null) {
                                processField(hWPFDocument3, range, i10, fieldByStartOffset2, element);
                                int fieldEndOffset = fieldByStartOffset2.getFieldEndOffset();
                                while (i15 < range.numCharacterRuns() && range.getCharacterRun(i15).getEndOffset() <= fieldEndOffset) {
                                    i15++;
                                }
                                if (i15 < range.numCharacterRuns()) {
                                    i15--;
                                }
                            } else {
                                int iTryDeadField = tryDeadField(hWPFDocumentCore, range, i10, i15, element);
                                if (iTryDeadField != i15) {
                                    i15 = iTryDeadField;
                                }
                            }
                            r22 = r13;
                        }
                    }
                }
                r22 = 1;
            }
            i15 += r22;
            r13 = r22;
        }
        return z13;
    }

    public void processDeadField(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = i11 + 1;
        if (i15 < i12 && (i14 = i12 + 1) < i13) {
            Range range2 = new Range(range.getCharacterRun(i15).getStartOffset(), range.getCharacterRun(i12 - 1).getEndOffset(), range) { // from class: org.apache.poi.hwpf.converter.AbstractWordConverter.4
                @Override // org.apache.poi.hwpf.usermodel.Range
                public String toString() {
                    return "Dead field formula subrange: " + super.toString();
                }
            };
            Range range3 = new Range(range.getCharacterRun(i14).getStartOffset(), range.getCharacterRun(i13 - 1).getEndOffset(), range) { // from class: org.apache.poi.hwpf.converter.AbstractWordConverter.5
                @Override // org.apache.poi.hwpf.usermodel.Range
                public String toString() {
                    return "Dead field value subrange: " + super.toString();
                }
            };
            Matcher matcher = PATTERN_HYPERLINK_LOCAL.matcher(range2.text());
            if (matcher.matches()) {
                processPageref(hWPFDocumentCore, element, range3, i10, matcher.group(1));
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder("Unsupported field type: \n");
        for (int i16 = i11; i16 <= i13; i16++) {
            sb2.append("\t");
            sb2.append(range.getCharacterRun(i16));
            sb2.append("\n");
        }
        logger.log(5, sb2);
        Range range4 = new Range(range.getCharacterRun(i12).getStartOffset() + 1, range.getCharacterRun(i13).getStartOffset(), range) { // from class: org.apache.poi.hwpf.converter.AbstractWordConverter.6
            @Override // org.apache.poi.hwpf.usermodel.Range
            public String toString() {
                return W.h(new StringBuilder("DeadFieldValueSubrange ("), super.toString(), ")");
            }
        };
        if (i12 + 1 < i13) {
            processCharacters(hWPFDocumentCore, i10, range4, element);
        }
    }

    public void processDocument(HWPFDocumentCore hWPFDocumentCore) {
        try {
            SummaryInformation summaryInformation = hWPFDocumentCore.getSummaryInformation();
            if (summaryInformation != null) {
                processDocumentInformation(summaryInformation);
            }
        } catch (Exception e) {
            logger.log(5, (Object) "Unable to process document summary information: ", (Object) e, (Throwable) e);
        }
        Range range = hWPFDocumentCore.getRange();
        if (range.numSections() == 1) {
            processSingleSection(hWPFDocumentCore, range.getSection(0));
            afterProcess();
        } else {
            processDocumentPart(hWPFDocumentCore, range);
            afterProcess();
        }
    }

    public abstract void processDocumentInformation(SummaryInformation summaryInformation);

    public void processDocumentPart(HWPFDocumentCore hWPFDocumentCore, Range range) {
        for (int i10 = 0; i10 < range.numSections(); i10++) {
            processSection(hWPFDocumentCore, range.getSection(i10), i10);
        }
    }

    public abstract void processDrawnObject(HWPFDocument hWPFDocument, CharacterRun characterRun, OfficeDrawing officeDrawing, String str, Element element);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void processDrawnObject(HWPFDocument hWPFDocument, CharacterRun characterRun, Element element) {
        if (getPicturesManager() == null) {
            return;
        }
        OfficeDrawing officeDrawingAt = hWPFDocument.getOfficeDrawingsMain().getOfficeDrawingAt(characterRun.getStartOffset());
        if (officeDrawingAt == null) {
            logger.log(5, "Characters #" + characterRun + " references missing drawn object");
            return;
        }
        byte[] pictureData = officeDrawingAt.getPictureData();
        if (pictureData == null) {
            return;
        }
        PictureType pictureTypeFindMatchingType = PictureType.findMatchingType(pictureData);
        PicturesManager picturesManager = getPicturesManager();
        processDrawnObject(hWPFDocument, characterRun, officeDrawingAt, picturesManager.savePicture(pictureData, pictureTypeFindMatchingType, "s" + characterRun.getStartOffset() + "." + pictureTypeFindMatchingType, (officeDrawingAt.getRectangleRight() - officeDrawingAt.getRectangleLeft()) / 1440.0f, (officeDrawingAt.getRectangleBottom() - officeDrawingAt.getRectangleTop()) / 1440.0f), element);
    }

    public void processDropDownList(Element element, CharacterRun characterRun, String[] strArr, int i10) {
        outputCharacters(element, characterRun, strArr[i10]);
    }

    public abstract void processEndnoteAutonumbered(HWPFDocument hWPFDocument, int i10, Element element, Range range);

    public void processField(HWPFDocument hWPFDocument, Range range, int i10, Field field, Element element) {
        Range rangeFirstSubrange;
        int type = field.getType();
        if (type == 37) {
            Range rangeFirstSubrange2 = field.firstSubrange(range);
            if (rangeFirstSubrange2 != null) {
                Matcher matcher = PATTERN_PAGEREF.matcher(rangeFirstSubrange2.text());
                if (matcher.find()) {
                    processPageref(hWPFDocument, element, field.secondSubrange(range), i10, matcher.group(1));
                    return;
                }
            }
        } else if (type != 58) {
            if (type == 83) {
                Range rangeFirstSubrange3 = field.firstSubrange(range);
                CharacterRun characterRun = rangeFirstSubrange3.getCharacterRun(rangeFirstSubrange3.numCharacterRuns() - 1);
                String[] dropDownListValues = characterRun.getDropDownListValues();
                Integer dropDownListDefaultItemIndex = characterRun.getDropDownListDefaultItemIndex();
                if (dropDownListValues != null) {
                    processDropDownList(element, characterRun, dropDownListValues, dropDownListDefaultItemIndex == null ? -1 : dropDownListDefaultItemIndex.intValue());
                    return;
                }
            } else if (type == 88 && (rangeFirstSubrange = field.firstSubrange(range)) != null) {
                Matcher matcher2 = PATTERN_HYPERLINK_EXTERNAL.matcher(rangeFirstSubrange.text());
                if (matcher2.matches()) {
                    processHyperlink(hWPFDocument, element, field.secondSubrange(range), i10, matcher2.group(1));
                    return;
                }
                matcher2.usePattern(PATTERN_HYPERLINK_LOCAL);
                if (matcher2.matches()) {
                    processPageref(hWPFDocument, element, AbstractWordUtils.isNotEmpty(matcher2.group(2)) ? new Range(matcher2.start(2) + rangeFirstSubrange.getStartOffset(), matcher2.end(2) + rangeFirstSubrange.getStartOffset(), rangeFirstSubrange) { // from class: org.apache.poi.hwpf.converter.AbstractWordConverter.7
                        @Override // org.apache.poi.hwpf.usermodel.Range
                        public String toString() {
                            return "Local hyperlink text";
                        }
                    } : null, i10, matcher2.group(1));
                    return;
                }
            }
        } else {
            if (!field.hasSeparator()) {
                logger.log(5, range + " contains " + field + " with 'Embedded Object' but without separator mark");
                return;
            }
            CharacterRun markSeparatorCharacterRun = field.getMarkSeparatorCharacterRun(range);
            if (markSeparatorCharacterRun.isOle2()) {
                if (processOle2(hWPFDocument, markSeparatorCharacterRun, element)) {
                    return;
                }
                processCharacters(hWPFDocument, i10, field.secondSubrange(range), element);
                return;
            }
        }
        logger.log(5, range + " contains " + field + " with unsupported type or format");
        processCharacters(hWPFDocument, i10, field.secondSubrange(range), element);
    }

    public abstract void processFootnoteAutonumbered(HWPFDocument hWPFDocument, int i10, Element element, Range range);

    public abstract void processHyperlink(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, String str);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void processImage(Element element, boolean z4, Picture picture) {
        PicturesManager picturesManager = getPicturesManager();
        if (picturesManager != null) {
            int horizontalScalingFactor = picture.getHorizontalScalingFactor();
            int verticalScalingFactor = picture.getVerticalScalingFactor();
            float dxaGoal = (horizontalScalingFactor > 0 ? (picture.getDxaGoal() * horizontalScalingFactor) / 1000 : picture.getDxaGoal()) / 1440.0f;
            int dyaGoal = picture.getDyaGoal();
            if (verticalScalingFactor > 0) {
                dyaGoal = (dyaGoal * verticalScalingFactor) / 1000;
            }
            String strSavePicture = picturesManager.savePicture(picture.getContent(), picture.suggestPictureType(), picture.suggestFullFileName(), dxaGoal, dyaGoal / 1440.0f);
            if (AbstractWordUtils.isNotEmpty(strSavePicture)) {
                processImage(element, z4, picture, strSavePicture);
                return;
            }
        }
        processImageWithoutPicturesManager(element, z4, picture);
    }

    public abstract void processImage(Element element, boolean z4, Picture picture, String str);

    @Internal
    public abstract void processImageWithoutPicturesManager(Element element, boolean z4, Picture picture);

    public abstract void processLineBreak(Element element, CharacterRun characterRun);

    public void processNoteAnchor(HWPFDocument hWPFDocument, CharacterRun characterRun, Element element) {
        Notes footnotes = hWPFDocument.getFootnotes();
        int noteIndexByAnchorPosition = footnotes.getNoteIndexByAnchorPosition(characterRun.getStartOffset());
        if (noteIndexByAnchorPosition != -1) {
            int startOffset = hWPFDocument.getFootnoteRange().getStartOffset();
            processFootnoteAutonumbered(hWPFDocument, noteIndexByAnchorPosition, element, new Range(footnotes.getNoteTextStartOffset(noteIndexByAnchorPosition) + startOffset, startOffset + footnotes.getNoteTextEndOffset(noteIndexByAnchorPosition), hWPFDocument));
            return;
        }
        Notes endnotes = hWPFDocument.getEndnotes();
        int noteIndexByAnchorPosition2 = endnotes.getNoteIndexByAnchorPosition(characterRun.getStartOffset());
        if (noteIndexByAnchorPosition2 != -1) {
            int startOffset2 = hWPFDocument.getEndnoteRange().getStartOffset();
            processEndnoteAutonumbered(hWPFDocument, noteIndexByAnchorPosition2, element, new Range(endnotes.getNoteTextStartOffset(noteIndexByAnchorPosition2) + startOffset2, startOffset2 + endnotes.getNoteTextEndOffset(noteIndexByAnchorPosition2), hWPFDocument));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean processOle2(HWPFDocument hWPFDocument, Element element, Entry entry) throws Exception {
        return false;
    }

    public abstract void processPageBreak(HWPFDocumentCore hWPFDocumentCore, Element element);

    public abstract void processPageref(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, String str);

    public abstract void processParagraph(HWPFDocumentCore hWPFDocumentCore, Element element, int i10, Paragraph paragraph, String str);

    public void processParagraphes(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10) {
        int iNumParagraphs = range.numParagraphs();
        int iNumParagraphs2 = 0;
        while (iNumParagraphs2 < iNumParagraphs) {
            Paragraph paragraph = range.getParagraph(iNumParagraphs2);
            if (!paragraph.isInTable() || paragraph.getTableLevel() == i10) {
                if (paragraph.text().equals("\f")) {
                    processPageBreak(hWPFDocumentCore, element);
                }
                if (paragraph.isInList()) {
                    try {
                        processParagraph(hWPFDocumentCore, element, i10, paragraph, AbstractWordUtils.getBulletText(this.numberingState, paragraph.getList(), (char) paragraph.getIlvl()));
                    } catch (Exception e) {
                        this.log.log(5, (Object) "Can't process paragraph as list entry, will be processed without list information", (Throwable) e);
                        processParagraph(hWPFDocumentCore, element, i10, paragraph, "");
                    }
                } else {
                    processParagraph(hWPFDocumentCore, element, i10, paragraph, "");
                }
            } else {
                if (paragraph.getTableLevel() < i10) {
                    throw new IllegalStateException("Trying to process table cell with higher level (" + paragraph.getTableLevel() + ") than current table level (" + i10 + ") as inner table part");
                }
                Table table = range.getTable(paragraph);
                processTable(hWPFDocumentCore, element, table);
                iNumParagraphs2 = (table.numParagraphs() + iNumParagraphs2) - 1;
            }
            iNumParagraphs2++;
        }
    }

    public abstract void processSection(HWPFDocumentCore hWPFDocumentCore, Section section, int i10);

    public void processSingleSection(HWPFDocumentCore hWPFDocumentCore, Section section) {
        processSection(hWPFDocumentCore, section, 0);
    }

    public void processSymbol(HWPFDocument hWPFDocument, CharacterRun characterRun, Element element) {
    }

    public abstract void processTable(HWPFDocumentCore hWPFDocumentCore, Element element, Table table);

    public void setFontReplacer(FontReplacer fontReplacer) {
        this.fontReplacer = fontReplacer;
    }

    public void setPicturesManager(PicturesManager picturesManager) {
        this.picturesManager = picturesManager;
    }

    public int tryDeadField(HWPFDocumentCore hWPFDocumentCore, Range range, int i10, int i11, Element element) {
        int[] iArrTryDeadField_lookupFieldSeparatorEnd = tryDeadField_lookupFieldSeparatorEnd(hWPFDocumentCore, range, i11);
        if (iArrTryDeadField_lookupFieldSeparatorEnd == null) {
            return i11;
        }
        processDeadField(hWPFDocumentCore, element, range, i10, i11, iArrTryDeadField_lookupFieldSeparatorEnd[0], iArrTryDeadField_lookupFieldSeparatorEnd[1]);
        return iArrTryDeadField_lookupFieldSeparatorEnd[1];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private boolean processOle2(HWPFDocument hWPFDocument, CharacterRun characterRun, Element element) {
        Entry objectById = hWPFDocument.getObjectsPool().getObjectById("_" + characterRun.getPicOffset());
        if (objectById == null) {
            logger.log(5, "Referenced OLE2 object '", Integer.valueOf(characterRun.getPicOffset()), "' not found in ObjectPool");
            return false;
        }
        try {
            return processOle2(hWPFDocument, element, objectById);
        } catch (Exception e) {
            logger.log(5, (Object) "Unable to convert internal OLE2 object '", (Object) Integer.valueOf(characterRun.getPicOffset()), (Object) "': ", (Object) e, (Throwable) e);
            return false;
        }
    }
}
