package org.apache.poi.hslf.dev;

import Mf.f;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Hashtable;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.record.Document;
import org.apache.poi.hslf.record.Notes;
import org.apache.poi.hslf.record.NotesAtom;
import org.apache.poi.hslf.record.PersistPtrHolder;
import org.apache.poi.hslf.record.PositionDependentRecord;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.Slide;
import org.apache.poi.hslf.record.SlideAtom;
import org.apache.poi.hslf.record.SlideListWithText;
import org.apache.poi.hslf.record.SlidePersistAtom;
import org.apache.poi.hslf.usermodel.SlideShow;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class SlideIdListing {
    private static byte[] fileContents;

    public static Record findRecordAtPos(int i10) {
        return Record.createRecordForType(LittleEndian.getUShort(fileContents, i10 + 2), fileContents, i10, ((int) LittleEndian.getUInt(fileContents, i10 + 4)) + 8);
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 1) {
            System.err.println("Need to give a filename");
            System.exit(1);
        }
        HSLFSlideShow hSLFSlideShow = new HSLFSlideShow(strArr[0]);
        SlideShow slideShow = new SlideShow(hSLFSlideShow);
        fileContents = hSLFSlideShow.getUnderlyingBytes();
        Record[] records = hSLFSlideShow.getRecords();
        Record[] mostRecentCoreRecords = slideShow.getMostRecentCoreRecords();
        Document document = null;
        for (Record record : mostRecentCoreRecords) {
            if (record instanceof Document) {
                document = (Document) record;
            }
        }
        System.out.println("");
        for (SlideListWithText slideListWithText : document.getSlideListWithTexts()) {
            for (Record record2 : slideListWithText.getChildRecords()) {
                if (record2 instanceof SlidePersistAtom) {
                    SlidePersistAtom slidePersistAtom = (SlidePersistAtom) record2;
                    PrintStream printStream = System.out;
                    printStream.println("SlidePersistAtom knows about slide:");
                    printStream.println("\t" + slidePersistAtom.getRefID());
                    printStream.println("\t" + slidePersistAtom.getSlideIdentifier());
                }
            }
        }
        System.out.println("");
        for (int i10 = 0; i10 < mostRecentCoreRecords.length; i10++) {
            Record record3 = mostRecentCoreRecords[i10];
            if (record3 instanceof Slide) {
                Slide slide = (Slide) record3;
                SlideAtom slideAtom = slide.getSlideAtom();
                PrintStream printStream2 = System.out;
                printStream2.println("Found the latest version of a slide record:");
                printStream2.println("\tCore ID is " + slide.getSheetId());
                printStream2.println("\t(Core Records count is " + i10 + ")");
                StringBuilder sb2 = new StringBuilder("\tDisk Position is ");
                sb2.append(slide.getLastOnDiskOffset());
                printStream2.println(sb2.toString());
                printStream2.println("\tMaster ID is " + slideAtom.getMasterID());
                printStream2.println("\tNotes ID is " + slideAtom.getNotesID());
            }
        }
        System.out.println("");
        for (int i11 = 0; i11 < mostRecentCoreRecords.length; i11++) {
            Record record4 = mostRecentCoreRecords[i11];
            if (record4 instanceof Notes) {
                Notes notes = (Notes) record4;
                NotesAtom notesAtom = notes.getNotesAtom();
                PrintStream printStream3 = System.out;
                printStream3.println("Found the latest version of a notes record:");
                printStream3.println("\tCore ID is " + notes.getSheetId());
                printStream3.println("\t(Core Records count is " + i11 + ")");
                StringBuilder sb3 = new StringBuilder("\tDisk Position is ");
                sb3.append(notes.getLastOnDiskOffset());
                printStream3.println(sb3.toString());
                printStream3.println("\tMatching slide is " + notesAtom.getSlideID());
            }
        }
        System.out.println("");
        int size = 0;
        for (Record record5 : records) {
            if (record5.getRecordType() == 6001) {
                PrintStream printStream4 = System.out;
                StringBuilder sbG = f.g(size, "Found PersistPtrFullBlock at ", " (");
                sbG.append(Integer.toHexString(size));
                sbG.append(")");
                printStream4.println(sbG.toString());
            }
            if (record5.getRecordType() == 6002) {
                PrintStream printStream5 = System.out;
                StringBuilder sbG2 = f.g(size, "Found PersistPtrIncrementalBlock at ", " (");
                sbG2.append(Integer.toHexString(size));
                sbG2.append(")");
                printStream5.println(sbG2.toString());
                PersistPtrHolder persistPtrHolder = (PersistPtrHolder) record5;
                int[] knownSlideIDs = persistPtrHolder.getKnownSlideIDs();
                Hashtable<Integer, Integer> slideLocationsLookup = persistPtrHolder.getSlideLocationsLookup();
                for (int i12 : knownSlideIDs) {
                    Integer numValueOf = Integer.valueOf(i12);
                    Integer num = slideLocationsLookup.get(numValueOf);
                    PrintStream printStream6 = System.out;
                    printStream6.println("  Knows about sheet " + numValueOf);
                    printStream6.println("    That sheet lives at " + num);
                    Record recordFindRecordAtPos = findRecordAtPos(num.intValue());
                    printStream6.println("    The record at that pos is of type " + recordFindRecordAtPos.getRecordType());
                    printStream6.println("    The record at that pos has class ".concat(recordFindRecordAtPos.getClass().getName()));
                    if (!(recordFindRecordAtPos instanceof PositionDependentRecord)) {
                        printStream6.println("    ** The record class isn't position aware! **");
                    }
                }
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            record5.writeOut(byteArrayOutputStream);
            size += byteArrayOutputStream.size();
        }
        System.out.println("");
    }
}
