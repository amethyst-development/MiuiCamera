package org.apache.poi.hslf.dev;

import Mf.f;
import java.io.PrintStream;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.record.Document;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.SlideListWithText;
import org.apache.poi.hslf.record.SlidePersistAtom;
import org.apache.poi.hslf.record.TextBytesAtom;
import org.apache.poi.hslf.record.TextCharsAtom;

/* JADX INFO: loaded from: classes7.dex */
public final class SLWTTextListing {
    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 1) {
            System.err.println("Need to give a filename");
            System.exit(1);
        }
        Record[] records = new HSLFSlideShow(strArr[0]).getRecords();
        for (int i10 = 0; i10 < records.length; i10++) {
            Record record = records[i10];
            if (record instanceof Document) {
                Record[] childRecords = record.getChildRecords();
                for (int i11 = 0; i11 < childRecords.length; i11++) {
                    if (childRecords[i11] instanceof SlideListWithText) {
                        PrintStream printStream = System.out;
                        printStream.println("Found SLWT at pos " + i11 + " in the Document at " + i10);
                        StringBuilder sb2 = new StringBuilder("  Has ");
                        sb2.append(childRecords[i11].getChildRecords().length);
                        sb2.append(" children");
                        printStream.println(sb2.toString());
                        SlideListWithText.SlideAtomsSet[] slideAtomsSets = ((SlideListWithText) childRecords[i11]).getSlideAtomsSets();
                        printStream.println("  Has " + slideAtomsSets.length + " AtomSets in it");
                        for (int i12 = 0; i12 < slideAtomsSets.length; i12++) {
                            SlidePersistAtom slidePersistAtom = slideAtomsSets[i12].getSlidePersistAtom();
                            PrintStream printStream2 = System.out;
                            StringBuilder sbG = f.g(i12, "    ", " has slide id ");
                            sbG.append(slidePersistAtom.getSlideIdentifier());
                            printStream2.println(sbG.toString());
                            printStream2.println("    " + i12 + " has ref id " + slidePersistAtom.getRefID());
                            Record[] slideRecords = slideAtomsSets[i12].getSlideRecords();
                            for (int i13 = 0; i13 < slideRecords.length; i13++) {
                                Record record2 = slideRecords[i13];
                                String text = record2 instanceof TextBytesAtom ? ((TextBytesAtom) record2).getText() : null;
                                Record record3 = slideRecords[i13];
                                if (record3 instanceof TextCharsAtom) {
                                    text = ((TextCharsAtom) record3).getText();
                                }
                                if (text != null) {
                                    String strReplace = text.replace('\r', '\n');
                                    System.out.println("        ''" + strReplace + "''");
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
