package org.apache.poi.hslf.dev;

import A.C0589l2;
import Mf.f;
import java.io.PrintStream;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.record.EscherTextboxWrapper;
import org.apache.poi.hslf.record.PPDrawing;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.TextBytesAtom;
import org.apache.poi.hslf.record.TextCharsAtom;

/* JADX INFO: loaded from: classes7.dex */
public final class PPDrawingTextListing {
    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 1) {
            System.err.println("Need to give a filename");
            System.exit(1);
        }
        Record[] records = new HSLFSlideShow(strArr[0]).getRecords();
        for (int i10 = 0; i10 < records.length; i10++) {
            Record[] childRecords = records[i10].getChildRecords();
            if (childRecords != null && childRecords.length != 0) {
                for (int i11 = 0; i11 < childRecords.length; i11++) {
                    if (childRecords[i11] instanceof PPDrawing) {
                        PrintStream printStream = System.out;
                        StringBuilder sbB = C0589l2.b(i11, i10, "Found PPDrawing at ", " in top level record ", " (");
                        sbB.append(records[i10].getRecordType());
                        sbB.append(")");
                        printStream.println(sbB.toString());
                        EscherTextboxWrapper[] textboxWrappers = ((PPDrawing) childRecords[i11]).getTextboxWrappers();
                        printStream.println("  Has " + textboxWrappers.length + " textbox wrappers within");
                        for (int i12 = 0; i12 < textboxWrappers.length; i12++) {
                            EscherTextboxWrapper escherTextboxWrapper = textboxWrappers[i12];
                            PrintStream printStream2 = System.out;
                            StringBuilder sbG = f.g(i12, "    ", " has ");
                            sbG.append(escherTextboxWrapper.getChildRecords().length);
                            sbG.append(" PPT atoms within");
                            printStream2.println(sbG.toString());
                            Record[] childRecords2 = escherTextboxWrapper.getChildRecords();
                            for (int i13 = 0; i13 < childRecords2.length; i13++) {
                                Record record = childRecords2[i13];
                                String text = record instanceof TextBytesAtom ? ((TextBytesAtom) record).getText() : null;
                                Record record2 = childRecords2[i13];
                                if (record2 instanceof TextCharsAtom) {
                                    text = ((TextCharsAtom) record2).getText();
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
