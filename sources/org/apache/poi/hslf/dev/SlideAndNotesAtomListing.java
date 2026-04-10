package org.apache.poi.hslf.dev;

import java.io.PrintStream;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.record.Notes;
import org.apache.poi.hslf.record.NotesAtom;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.Slide;
import org.apache.poi.hslf.record.SlideAtom;

/* JADX INFO: loaded from: classes7.dex */
public final class SlideAndNotesAtomListing {
    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 1) {
            System.err.println("Need to give a filename");
            System.exit(1);
        }
        HSLFSlideShow hSLFSlideShow = new HSLFSlideShow(strArr[0]);
        System.out.println("");
        Record[] records = hSLFSlideShow.getRecords();
        for (int i10 = 0; i10 < records.length; i10++) {
            Record record = records[i10];
            if (record instanceof Slide) {
                SlideAtom slideAtom = ((Slide) record).getSlideAtom();
                PrintStream printStream = System.out;
                printStream.println("Found Slide at " + i10);
                printStream.println("  Slide's master ID is " + slideAtom.getMasterID());
                printStream.println("  Slide's notes ID is  " + slideAtom.getNotesID());
                printStream.println("");
            }
            if (record instanceof Notes) {
                NotesAtom notesAtom = ((Notes) record).getNotesAtom();
                PrintStream printStream2 = System.out;
                printStream2.println("Found Notes at " + i10);
                printStream2.println("  Notes ID is " + notesAtom.getSlideID());
                printStream2.println("");
            }
        }
    }
}
