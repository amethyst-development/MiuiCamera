package org.apache.poi.hslf.dev;

import Mf.f;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Hashtable;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.record.CurrentUserAtom;
import org.apache.poi.hslf.record.PersistPtrHolder;
import org.apache.poi.hslf.record.PositionDependentRecord;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.UserEditAtom;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class UserEditAndPersistListing {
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
        fileContents = hSLFSlideShow.getUnderlyingBytes();
        System.out.println("");
        Record[] records = hSLFSlideShow.getRecords();
        int size = 0;
        for (Record record : records) {
            if (record.getRecordType() == 6001) {
                PrintStream printStream = System.out;
                StringBuilder sbG = f.g(size, "Found PersistPtrFullBlock at ", " (");
                sbG.append(Integer.toHexString(size));
                sbG.append(")");
                printStream.println(sbG.toString());
            }
            if (record.getRecordType() == 6002) {
                PrintStream printStream2 = System.out;
                StringBuilder sbG2 = f.g(size, "Found PersistPtrIncrementalBlock at ", " (");
                sbG2.append(Integer.toHexString(size));
                sbG2.append(")");
                printStream2.println(sbG2.toString());
                PersistPtrHolder persistPtrHolder = (PersistPtrHolder) record;
                int[] knownSlideIDs = persistPtrHolder.getKnownSlideIDs();
                Hashtable<Integer, Integer> slideLocationsLookup = persistPtrHolder.getSlideLocationsLookup();
                for (int i10 : knownSlideIDs) {
                    Integer numValueOf = Integer.valueOf(i10);
                    Integer num = slideLocationsLookup.get(numValueOf);
                    PrintStream printStream3 = System.out;
                    printStream3.println("  Knows about sheet " + numValueOf);
                    printStream3.println("    That sheet lives at " + num);
                    Record recordFindRecordAtPos = findRecordAtPos(num.intValue());
                    printStream3.println("    The record at that pos is of type " + recordFindRecordAtPos.getRecordType());
                    printStream3.println("    The record at that pos has class ".concat(recordFindRecordAtPos.getClass().getName()));
                    if (!(recordFindRecordAtPos instanceof PositionDependentRecord)) {
                        printStream3.println("    ** The record class isn't position aware! **");
                    }
                }
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            record.writeOut(byteArrayOutputStream);
            size += byteArrayOutputStream.size();
        }
        System.out.println("");
        int size2 = 0;
        for (Record record2 : records) {
            if (record2 instanceof UserEditAtom) {
                UserEditAtom userEditAtom = (UserEditAtom) record2;
                PrintStream printStream4 = System.out;
                StringBuilder sbG3 = f.g(size2, "Found UserEditAtom at ", " (");
                sbG3.append(Integer.toHexString(size2));
                sbG3.append(")");
                printStream4.println(sbG3.toString());
                printStream4.println("  lastUserEditAtomOffset = " + userEditAtom.getLastUserEditAtomOffset());
                printStream4.println("  persistPointersOffset  = " + userEditAtom.getPersistPointersOffset());
                printStream4.println("  docPersistRef          = " + userEditAtom.getDocPersistRef());
                printStream4.println("  maxPersistWritten      = " + userEditAtom.getMaxPersistWritten());
            }
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            record2.writeOut(byteArrayOutputStream2);
            size2 += byteArrayOutputStream2.size();
        }
        PrintStream printStream5 = System.out;
        printStream5.println("");
        CurrentUserAtom currentUserAtom = hSLFSlideShow.getCurrentUserAtom();
        printStream5.println("Checking Current User Atom");
        printStream5.println("  Thinks the CurrentEditOffset is " + currentUserAtom.getCurrentEditOffset());
        printStream5.println("");
    }
}
