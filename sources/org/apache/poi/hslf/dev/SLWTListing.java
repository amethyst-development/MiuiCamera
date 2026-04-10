package org.apache.poi.hslf.dev;

import A.X;
import Mf.f;
import java.io.PrintStream;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.record.Document;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.hslf.record.SlideListWithText;

/* JADX INFO: loaded from: classes7.dex */
public final class SLWTListing {
    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 1) {
            System.err.println("Need to give a filename");
            System.exit(1);
        }
        Record[] records = new HSLFSlideShow(strArr[0]).getRecords();
        for (int i10 = 0; i10 < records.length; i10++) {
            Record record = records[i10];
            if (record instanceof Document) {
                SlideListWithText[] slideListWithTexts = ((Document) record).getSlideListWithTexts();
                PrintStream printStream = System.out;
                StringBuilder sbG = f.g(i10, "Document at ", " had ");
                sbG.append(slideListWithTexts.length);
                sbG.append(" SlideListWithTexts");
                printStream.println(sbG.toString());
                if (slideListWithTexts.length == 0) {
                    System.err.println("** Warning: Should have had at least 1! **");
                }
                if (slideListWithTexts.length > 3) {
                    System.err.println("** Warning: Shouldn't have more than 3!");
                }
                for (int i11 = 0; i11 < slideListWithTexts.length; i11++) {
                    SlideListWithText slideListWithText = slideListWithTexts[i11];
                    Record[] childRecords = slideListWithText.getChildRecords();
                    PrintStream printStream2 = System.out;
                    StringBuilder sbG2 = f.g(i11, " - SLWT at ", " had ");
                    sbG2.append(childRecords.length);
                    sbG2.append(" children:");
                    printStream2.println(sbG2.toString());
                    int length = slideListWithText.getSlideAtomsSets().length;
                    if (i11 == 1) {
                        if (length == 0) {
                            System.err.println("  ** 2nd SLWT didn't have any SlideAtomSets!");
                        } else {
                            printStream2.println("  - Contains " + length + " SlideAtomSets");
                        }
                    } else if (length > 0) {
                        System.err.println(X.g(i11, length, "  ** SLWT ", " had ", " SlideAtomSets! (expected 0)"));
                    }
                    int length2 = childRecords.length < 5 ? childRecords.length : 5;
                    for (int i12 = 0; i12 < length2; i12++) {
                        int recordType = (int) childRecords[i12].getRecordType();
                        String strRecordName = RecordTypes.recordName(recordType);
                        System.out.println("   - " + recordType + " (" + strRecordName + ")");
                    }
                }
            }
        }
    }
}
