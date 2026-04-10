package org.apache.poi.hwpf.dev;

import A.W;
import Mf.f;
import androidx.constraintlayout.core.a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.poi.POIDocument;
import org.apache.poi.hssf.record.EscherAggregate;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.HWPFDocumentCore;
import org.apache.poi.hwpf.HWPFOldDocument;
import org.apache.poi.hwpf.OldWordFileFormatException;
import org.apache.poi.hwpf.model.CHPX;
import org.apache.poi.hwpf.model.FieldsDocumentPart;
import org.apache.poi.hwpf.model.LFO;
import org.apache.poi.hwpf.model.ListLevel;
import org.apache.poi.hwpf.model.ListTables;
import org.apache.poi.hwpf.model.PAPFormattedDiskPage;
import org.apache.poi.hwpf.model.PAPX;
import org.apache.poi.hwpf.model.PlexOfCps;
import org.apache.poi.hwpf.model.StyleDescription;
import org.apache.poi.hwpf.model.TextPiece;
import org.apache.poi.hwpf.sprm.SprmIterator;
import org.apache.poi.hwpf.sprm.SprmOperation;
import org.apache.poi.hwpf.usermodel.Bookmark;
import org.apache.poi.hwpf.usermodel.Bookmarks;
import org.apache.poi.hwpf.usermodel.Field;
import org.apache.poi.hwpf.usermodel.OfficeDrawing;
import org.apache.poi.hwpf.usermodel.Paragraph;
import org.apache.poi.hwpf.usermodel.ParagraphProperties;
import org.apache.poi.hwpf.usermodel.Picture;
import org.apache.poi.hwpf.usermodel.Range;
import org.apache.poi.poifs.filesystem.DirectoryEntry;
import org.apache.poi.poifs.filesystem.Entry;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.IOUtils;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class HWPFLister {
    private final HWPFDocumentCore _doc;
    private LinkedHashMap<Integer, String> paragraphs;

    public HWPFLister(HWPFDocumentCore hWPFDocumentCore) {
        this._doc = hWPFDocumentCore;
        buildParagraphs();
    }

    private void buildParagraphs() {
        this.paragraphs = new LinkedHashMap<>();
        StringBuilder sb2 = new StringBuilder();
        String documentText = this._doc.getDocumentText();
        for (int i10 = 0; i10 < documentText.length(); i10++) {
            char cCharAt = documentText.charAt(i10);
            sb2.append(cCharAt);
            if (cCharAt == '\r' || cCharAt == 7 || cCharAt == '\f') {
                this.paragraphs.put(Integer.valueOf(i10), sb2.toString());
                sb2.setLength(0);
            }
        }
    }

    private void dumpBookmarks() {
        HWPFDocumentCore hWPFDocumentCore = this._doc;
        if (!(hWPFDocumentCore instanceof HWPFDocument)) {
            System.out.println("Word 95 not supported so far");
            return;
        }
        Bookmarks bookmarks = ((HWPFDocument) hWPFDocumentCore).getBookmarks();
        for (int i10 = 0; i10 < bookmarks.getBookmarksCount(); i10++) {
            Bookmark bookmark = bookmarks.getBookmark(i10);
            System.out.println("[" + bookmark.getStart() + "; " + bookmark.getEnd() + "): " + bookmark.getName());
        }
    }

    private void dumpDop() {
        HWPFDocumentCore hWPFDocumentCore = this._doc;
        if (hWPFDocumentCore instanceof HWPFDocument) {
            System.out.println(((HWPFDocument) hWPFDocumentCore).getDocProperties());
        } else {
            System.out.println("Word 95 not supported so far");
        }
    }

    private void dumpEscher() {
        HWPFDocumentCore hWPFDocumentCore = this._doc;
        if (hWPFDocumentCore instanceof HWPFOldDocument) {
            System.out.println("Word 95 not supported so far");
        } else {
            System.out.println(((HWPFDocument) hWPFDocumentCore).getEscherRecordHolder());
        }
    }

    private void dumpFields() {
        HWPFDocumentCore hWPFDocumentCore = this._doc;
        if (!(hWPFDocumentCore instanceof HWPFDocument)) {
            System.out.println("Word 95 not supported so far");
            return;
        }
        HWPFDocument hWPFDocument = (HWPFDocument) hWPFDocumentCore;
        for (FieldsDocumentPart fieldsDocumentPart : FieldsDocumentPart.values()) {
            System.out.println("=== Document part: " + fieldsDocumentPart + " ===");
            Iterator<Field> it = hWPFDocument.getFields().getFields(fieldsDocumentPart).iterator();
            while (it.hasNext()) {
                System.out.println(it.next());
            }
        }
    }

    private void dumpOfficeDrawings() {
        HWPFDocumentCore hWPFDocumentCore = this._doc;
        if (!(hWPFDocumentCore instanceof HWPFDocument)) {
            System.out.println("Word 95 not supported so far");
            return;
        }
        HWPFDocument hWPFDocument = (HWPFDocument) hWPFDocumentCore;
        if (hWPFDocument.getOfficeDrawingsHeaders() != null) {
            System.out.println("=== Document part: HEADER ===");
            Iterator<OfficeDrawing> it = hWPFDocument.getOfficeDrawingsHeaders().getOfficeDrawings().iterator();
            while (it.hasNext()) {
                System.out.println(it.next());
            }
        }
        if (hWPFDocument.getOfficeDrawingsHeaders() != null) {
            System.out.println("=== Document part: MAIN ===");
            Iterator<OfficeDrawing> it2 = hWPFDocument.getOfficeDrawingsMain().getOfficeDrawings().iterator();
            while (it2.hasNext()) {
                System.out.println(it2.next());
            }
        }
    }

    private void dumpPictures() {
        HWPFDocumentCore hWPFDocumentCore = this._doc;
        if (hWPFDocumentCore instanceof HWPFOldDocument) {
            System.out.println("Word 95 not supported so far");
            return;
        }
        Iterator<Picture> it = ((HWPFDocument) hWPFDocumentCore).getPicturesTable().getAllPictures().iterator();
        while (it.hasNext()) {
            System.out.println(it.next().toString());
        }
    }

    private void dumpStyles() {
        HWPFDocumentCore hWPFDocumentCore = this._doc;
        if (hWPFDocumentCore instanceof HWPFOldDocument) {
            System.out.println("Word 95 not supported so far");
            return;
        }
        HWPFDocument hWPFDocument = (HWPFDocument) hWPFDocumentCore;
        for (int i10 = 0; i10 < hWPFDocument.getStyleSheet().numStyles(); i10++) {
            StyleDescription styleDescription = hWPFDocument.getStyleSheet().getStyleDescription(i10);
            if (styleDescription != null) {
                PrintStream printStream = System.out;
                StringBuilder sbG = f.g(i10, "=== Style #", " '");
                sbG.append(styleDescription.getName());
                sbG.append("' ===");
                printStream.println(sbG.toString());
                printStream.println(styleDescription);
                if (styleDescription.getPAPX() != null) {
                    dumpSprms(new SprmIterator(styleDescription.getPAPX(), 2), "Style's PAP SPRM: ");
                }
                if (styleDescription.getCHPX() != null) {
                    dumpSprms(new SprmIterator(styleDescription.getCHPX(), 0), "Style's CHP SPRM: ");
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static HWPFDocumentCore loadDoc(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return loadDoc(fileInputStream);
        } finally {
            IOUtils.closeQuietly(fileInputStream);
        }
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length == 0) {
            PrintStream printStream = System.err;
            printStream.println("Use:");
            printStream.println("\tHWPFLister <filename>\n\t\t[--dop]\n\t\t[--textPieces] [--textPiecesText]\n\t\t[--chpx] [--chpxProperties] [--chpxSprms]\n\t\t[--papx] [--papxProperties] [--papxSprms]\n\t\t[--paragraphs] [--paragraphsText]\n\t\t[--bookmarks]\n\t\t[--escher]\n\t\t[--fields]\n\t\t[--pictures]\n\t\t[--officeDrawings]\n\t\t[--styles]\n\t\t[--writereadback]\n");
            System.exit(1);
        }
        boolean z4 = false;
        boolean z7 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        boolean z21 = false;
        boolean z22 = false;
        boolean z23 = false;
        boolean z24 = false;
        boolean z25 = false;
        for (String str : Arrays.asList(strArr).subList(1, strArr.length)) {
            if ("--dop".equals(str)) {
                z7 = true;
            }
            if ("--textPieces".equals(str)) {
                z10 = true;
            }
            if ("--textPiecesText".equals(str)) {
                z11 = true;
            }
            if ("--chpx".equals(str)) {
                z12 = true;
            }
            if ("--chpxProperties".equals(str)) {
                z13 = true;
            }
            if ("--chpxSprms".equals(str)) {
                z14 = true;
            }
            if ("--paragraphs".equals(str)) {
                z18 = true;
            }
            if ("--paragraphsText".equals(str)) {
                z19 = true;
            }
            if ("--papx".equals(str)) {
                z15 = true;
            }
            if ("--papxProperties".equals(str)) {
                z16 = true;
            }
            if ("--papxSprms".equals(str)) {
                z17 = true;
            }
            if ("--bookmarks".equals(str)) {
                z20 = true;
            }
            if ("--escher".equals(str)) {
                z21 = true;
            }
            if ("--fields".equals(str)) {
                z22 = true;
            }
            if ("--pictures".equals(str)) {
                z24 = true;
            }
            if ("--officeDrawings".equals(str)) {
                z23 = true;
            }
            if ("--styles".equals(str)) {
                z25 = true;
            }
            if ("--writereadback".equals(str)) {
                z4 = true;
            }
        }
        HWPFDocumentCore hWPFDocumentCoreLoadDoc = loadDoc(new File(strArr[0]));
        if (z4) {
            hWPFDocumentCoreLoadDoc = writeOutAndReadBack(hWPFDocumentCoreLoadDoc);
        }
        Boolean bool = Boolean.TRUE;
        boolean z26 = z19;
        System.setProperty("org.apache.poi.hwpf.preserveBinTables", bool.toString());
        System.setProperty("org.apache.poi.hwpf.preserveTextTable", bool.toString());
        HWPFDocumentCore hWPFDocumentCoreLoadDoc2 = loadDoc(new File(strArr[0]));
        if (z4) {
            hWPFDocumentCoreLoadDoc2 = writeOutAndReadBack(hWPFDocumentCoreLoadDoc2);
        }
        HWPFLister hWPFLister = new HWPFLister(hWPFDocumentCoreLoadDoc2);
        HWPFLister hWPFLister2 = new HWPFLister(hWPFDocumentCoreLoadDoc);
        PrintStream printStream2 = System.out;
        printStream2.println("== OLE streams ==");
        hWPFLister.dumpFileSystem();
        printStream2.println("== FIB (original) ==");
        hWPFLister.dumpFIB();
        if (z7) {
            printStream2.println("== Document properties ==");
            hWPFLister.dumpDop();
        }
        if (z10) {
            printStream2.println("== Text pieces (original) ==");
            hWPFLister.dumpTextPieces(z11);
        }
        if (z12) {
            printStream2.println("== CHPX (original) ==");
            hWPFLister.dumpChpx(z13, z14);
            printStream2.println("== CHPX (rebuilded) ==");
            hWPFLister2.dumpChpx(z13, z14);
        }
        if (z15) {
            printStream2.println("== PAPX (original) ==");
            hWPFLister.dumpPapx(z16, z17);
            printStream2.println("== PAPX (rebuilded) ==");
            hWPFLister2.dumpPapx(z16, z17);
        }
        if (z18) {
            printStream2.println("== Text paragraphs (original) ==");
            hWPFLister2.dumpParagraphs(true);
            printStream2.println("== DOM paragraphs (rebuilded) ==");
            hWPFLister2.dumpParagraphsDom(z26);
        }
        if (z20) {
            printStream2.println("== BOOKMARKS (rebuilded) ==");
            hWPFLister2.dumpBookmarks();
        }
        if (z21) {
            printStream2.println("== ESCHER PROPERTIES (rebuilded) ==");
            hWPFLister2.dumpEscher();
        }
        if (z22) {
            printStream2.println("== FIELDS (rebuilded) ==");
            hWPFLister2.dumpFields();
        }
        if (z23) {
            printStream2.println("== OFFICE DRAWINGS (rebuilded) ==");
            hWPFLister2.dumpOfficeDrawings();
        }
        if (z24) {
            printStream2.println("== PICTURES (rebuilded) ==");
            hWPFLister2.dumpPictures();
        }
        if (z25) {
            printStream2.println("== STYLES (rebuilded) ==");
            hWPFLister2.dumpStyles();
        }
    }

    private static HWPFDocumentCore writeOutAndReadBack(HWPFDocumentCore hWPFDocumentCore) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
            hWPFDocumentCore.write(byteArrayOutputStream);
            return loadDoc(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void dumpChpx(boolean z4, boolean z7) {
        for (CHPX chpx : this._doc.getCharacterTable().getTextRuns()) {
            PrintStream printStream = System.out;
            printStream.println(chpx);
            if (z4) {
                printStream.println(chpx.getCharacterProperties(this._doc.getStyleSheet(), EscherAggregate.ST_NIL));
            }
            if (z7) {
                SprmIterator sprmIterator = new SprmIterator(chpx.getGrpprl(), 0);
                while (sprmIterator.hasNext()) {
                    System.out.println("\t" + sprmIterator.next().toString());
                }
            }
            String strText = new Range(chpx.getStart(), chpx.getEnd(), this._doc.getOverallRange()) { // from class: org.apache.poi.hwpf.dev.HWPFLister.1
                @Override // org.apache.poi.hwpf.usermodel.Range
                public String toString() {
                    return W.h(new StringBuilder("CHPX range ("), super.toString(), ")");
                }
            }.text();
            StringBuilder sb2 = new StringBuilder();
            for (char c6 : strText.toCharArray()) {
                if (c6 < 30) {
                    sb2.append("\\0x" + Integer.toHexString(c6));
                } else {
                    sb2.append(c6);
                }
            }
            System.out.println(sb2);
        }
    }

    public void dumpFIB() {
        System.out.println(this._doc.getFileInformationBlock());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void dumpFileSystem() throws Exception {
        java.lang.reflect.Field declaredField = POIDocument.class.getDeclaredField("directory");
        declaredField.setAccessible(true);
        System.out.println(dumpFileSystem((DirectoryEntry) declaredField.get(this._doc)));
    }

    public void dumpPapx(boolean z4, boolean z7) throws Exception {
        if (this._doc instanceof HWPFDocument) {
            System.out.println("binary PAP pages ");
            HWPFDocument hWPFDocument = (HWPFDocument) this._doc;
            java.lang.reflect.Field declaredField = HWPFDocumentCore.class.getDeclaredField("_mainStream");
            declaredField.setAccessible(true);
            byte[] bArr = (byte[]) declaredField.get(this._doc);
            PlexOfCps plexOfCps = new PlexOfCps(hWPFDocument.getTableStream(), hWPFDocument.getFileInformationBlock().getFcPlcfbtePapx(), hWPFDocument.getFileInformationBlock().getLcbPlcfbtePapx(), 4);
            ArrayList<PAPX> arrayList = new ArrayList();
            int length = plexOfCps.length();
            for (int i10 = 0; i10 < length; i10++) {
                PAPFormattedDiskPage pAPFormattedDiskPage = new PAPFormattedDiskPage(bArr, hWPFDocument.getDataStream(), LittleEndian.getInt(plexOfCps.getProperty(i10).getBytes()) * 512, hWPFDocument.getTextTable());
                System.out.println("* PFKP: " + pAPFormattedDiskPage);
                for (PAPX papx : pAPFormattedDiskPage.getPAPXs()) {
                    System.out.println("** " + papx);
                    arrayList.add(papx);
                    if (papx != null && z7) {
                        dumpSprms(new SprmIterator(papx.getGrpprl(), 2), "*** ");
                    }
                }
            }
            Collections.sort(arrayList);
            System.out.println("* Sorted by END");
            for (PAPX papx2 : arrayList) {
                System.out.println("** " + papx2);
                if (papx2 != null && z7) {
                    dumpSprms(new SprmIterator(papx2.getGrpprl(), 2), "*** ");
                }
            }
        }
        Method declaredMethod = Paragraph.class.getDeclaredMethod("newParagraph", Range.class, PAPX.class);
        declaredMethod.setAccessible(true);
        java.lang.reflect.Field declaredField2 = Paragraph.class.getDeclaredField("_props");
        declaredField2.setAccessible(true);
        for (PAPX papx3 : this._doc.getParagraphTable().getParagraphs()) {
            PrintStream printStream = System.out;
            printStream.println(papx3);
            if (z4) {
                printStream.println(declaredField2.get((Paragraph) declaredMethod.invoke(null, this._doc.getOverallRange(), papx3)));
            }
            dumpSprms(new SprmIterator(papx3.getGrpprl(), 2), "\t");
        }
    }

    public void dumpParagraphLevels(ListTables listTables, ParagraphProperties paragraphProperties) {
        if (paragraphProperties.getIlfo() != 0) {
            LFO lfo = listTables.getLfo(paragraphProperties.getIlfo());
            PrintStream printStream = System.out;
            printStream.println("PAP's LFO: " + lfo);
            printStream.println("PAP's LFOData: " + listTables.getLfoData(paragraphProperties.getIlfo()));
            if (lfo != null) {
                ListLevel level = listTables.getLevel(lfo.getLsid(), paragraphProperties.getIlvl());
                printStream.println("PAP's ListLevel: " + level);
                if (level.getGrpprlPapx() != null) {
                    printStream.println("PAP's ListLevel PAPX:");
                    dumpSprms(new SprmIterator(level.getGrpprlPapx(), 0), "* ");
                }
                if (level.getGrpprlPapx() != null) {
                    printStream.println("PAP's ListLevel CHPX:");
                    dumpSprms(new SprmIterator(level.getGrpprlChpx(), 0), "* ");
                }
            }
        }
    }

    public void dumpParagraphs(boolean z4) {
        for (Map.Entry<Integer, String> entry : this.paragraphs.entrySet()) {
            Integer key = entry.getKey();
            System.out.println("[...; " + (key.intValue() + 1) + "): " + entry.getValue());
            if (z4) {
                boolean z7 = false;
                for (PAPX papx : this._doc.getParagraphTable().getParagraphs()) {
                    if (papx.getStart() <= key.intValue() && key.intValue() < papx.getEnd()) {
                        System.out.println("* " + papx);
                        dumpSprms(new SprmIterator(papx.getGrpprl(), 2), "** ");
                        z7 = true;
                    }
                }
                if (!z7) {
                    System.out.println("* NO PAPX ASSOTIATED WITH PARAGRAPH!");
                }
            }
        }
    }

    public void dumpParagraphsDom(boolean z4) {
        Range overallRange = this._doc.getOverallRange();
        for (int i10 = 0; i10 < overallRange.numParagraphs(); i10++) {
            Paragraph paragraph = overallRange.getParagraph(i10);
            PrintStream printStream = System.out;
            printStream.println(i10 + ":\t" + paragraph.toString());
            if (z4) {
                printStream.println(paragraph.text());
            }
        }
    }

    public void dumpSprms(SprmIterator sprmIterator, String str) {
        while (sprmIterator.hasNext()) {
            SprmOperation next = sprmIterator.next();
            PrintStream printStream = System.out;
            StringBuilder sbG = a.g(str);
            sbG.append(next.toString());
            printStream.println(sbG.toString());
        }
    }

    public void dumpTextPieces(boolean z4) {
        for (TextPiece textPiece : this._doc.getTextTable().getTextPieces()) {
            PrintStream printStream = System.out;
            printStream.println(textPiece);
            if (z4) {
                printStream.println("\t" + ((Object) textPiece.getStringBuilder()));
            }
        }
    }

    private static HWPFDocumentCore loadDoc(InputStream inputStream) throws IOException {
        POIFSFileSystem pOIFSFileSystemVerifyAndBuildPOIFS = HWPFDocumentCore.verifyAndBuildPOIFS(inputStream);
        try {
            return new HWPFDocument(pOIFSFileSystemVerifyAndBuildPOIFS);
        } catch (OldWordFileFormatException unused) {
            return new HWPFOldDocument(pOIFSFileSystemVerifyAndBuildPOIFS);
        }
    }

    private String dumpFileSystem(DirectoryEntry directoryEntry) {
        StringBuilder sb2 = new StringBuilder("+ ");
        sb2.append(directoryEntry.getName());
        Iterator<Entry> entries = directoryEntry.getEntries();
        while (entries.hasNext()) {
            sb2.append(("\n" + dumpFileSystem(entries.next())).replaceAll("\n", "\n+---"));
        }
        sb2.append("\n");
        return sb2.toString();
    }

    private String dumpFileSystem(Entry entry) {
        if (entry instanceof DirectoryEntry) {
            return dumpFileSystem((DirectoryEntry) entry);
        }
        return entry.getName();
    }
}
