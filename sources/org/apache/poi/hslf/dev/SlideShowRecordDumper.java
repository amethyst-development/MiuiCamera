package org.apache.poi.hslf.dev;

import A.C0644w3;
import A.W;
import androidx.concurrent.futures.a;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import org.apache.poi.ddf.DefaultEscherRecordFactory;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherRecordFactory;
import org.apache.poi.ddf.EscherTextboxRecord;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.record.EscherTextboxWrapper;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.StyleTextPropAtom;
import org.apache.poi.hslf.record.TextBytesAtom;
import org.apache.poi.hslf.record.TextCharsAtom;
import org.apache.poi.util.HexDump;

/* JADX INFO: loaded from: classes7.dex */
public final class SlideShowRecordDumper {
    private HSLFSlideShow doc;
    private boolean optEscher;
    private boolean optVerbose;

    public SlideShowRecordDumper(String str, boolean z4, boolean z7) throws IOException {
        this.optVerbose = z4;
        this.optEscher = z7;
        this.doc = new HSLFSlideShow(str);
    }

    public static void main(String[] strArr) throws IOException {
        int i10 = 0;
        boolean z4 = false;
        boolean z7 = false;
        while (i10 < strArr.length && strArr[i10].substring(0, 1).equals("-")) {
            if (strArr[i10].equals("-escher")) {
                z7 = true;
            } else {
                if (!strArr[i10].equals("-verbose")) {
                    printUsage();
                    return;
                }
                z4 = true;
            }
            i10++;
        }
        if (i10 != strArr.length - 1) {
            printUsage();
        } else {
            new SlideShowRecordDumper(strArr[i10], z4, z7).printDump();
        }
    }

    public static void printUsage() {
        W.j(System.err, "Usage: SlideShowRecordDumper [-escher] [-verbose] <filename>", "Valid Options:", "-escher\t\t: dump contents of escher records", "-verbose\t: dump binary contents of each record");
    }

    public int getDiskLen(Record record) throws IOException {
        if (record == null) {
            return 0;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        record.writeOut(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray().length;
    }

    public String getPrintableRecordContents(Record record) throws IOException {
        if (record == null) {
            return "<<null>>";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        record.writeOut(byteArrayOutputStream);
        return HexDump.dump(byteArrayOutputStream.toByteArray(), 0L, 0);
    }

    public String makeHex(int i10, int i11) {
        String upperCase = Integer.toHexString(i10).toUpperCase();
        while (upperCase.length() < i11) {
            upperCase = SessionDescription.SUPPORTED_SDP_VERSION.concat(upperCase);
        }
        return upperCase;
    }

    public void printDump() throws IOException {
        walkTree(0, 0, this.doc.getRecords());
    }

    public String printEscherContainerRecord(EscherContainerRecord escherContainerRecord) {
        String property = System.getProperty("line.separator");
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<EscherRecord> childIterator = escherContainerRecord.getChildIterator();
        int i10 = 0;
        while (childIterator.hasNext()) {
            if (i10 < 1) {
                stringBuffer.append("  children: " + property);
            }
            EscherRecord next = childIterator.next();
            stringBuffer.append("   Child " + i10 + ":" + property);
            stringBuffer.append(printEscherRecord(next));
            i10++;
        }
        return "" + EscherContainerRecord.class.getName() + " (" + escherContainerRecord.getRecordName() + "):" + property + "  isContainer: " + escherContainerRecord.isContainerRecord() + property + "  options: 0x" + HexDump.toHex(escherContainerRecord.getOptions()) + property + "  recordId: 0x" + HexDump.toHex(escherContainerRecord.getRecordId()) + property + "  numchildren: " + escherContainerRecord.getChildRecords().size() + property + "" + stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String printEscherRecord(EscherRecord escherRecord) {
        String property = System.getProperty("line.separator");
        StringBuffer stringBuffer = new StringBuffer();
        if (escherRecord instanceof EscherContainerRecord) {
            stringBuffer.append(printEscherContainerRecord((EscherContainerRecord) escherRecord));
        } else if (escherRecord instanceof EscherTextboxRecord) {
            stringBuffer.append("EscherTextboxRecord:" + property);
            Record[] childRecords = new EscherTextboxWrapper((EscherTextboxRecord) escherRecord).getChildRecords();
            for (int i10 = 0; i10 < childRecords.length; i10++) {
                if (!(childRecords[i10] instanceof StyleTextPropAtom)) {
                    stringBuffer.append(childRecords[i10].toString() + property);
                } else if (i10 > 0) {
                    Record record = childRecords[i10 - 1];
                    if ((record instanceof TextCharsAtom) || (record instanceof TextBytesAtom)) {
                        ((StyleTextPropAtom) childRecords[i10]).setParentTextSize((record instanceof TextCharsAtom ? ((TextCharsAtom) record).getText() : ((TextBytesAtom) record).getText()).length());
                    } else {
                        stringBuffer.append("Error! Couldn't find preceding TextAtom for style\n");
                    }
                    stringBuffer.append(childRecords[i10].toString() + property);
                }
            }
        } else {
            stringBuffer.append(escherRecord.toString());
        }
        return stringBuffer.toString();
    }

    public String reverseHex(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if ((str.length() / 2) * 2 != str.length()) {
            str = SessionDescription.SUPPORTED_SDP_VERSION.concat(str);
        }
        char[] charArray = str.toCharArray();
        for (int length = charArray.length; length > 0; length -= 2) {
            stringBuffer.append(charArray[length - 2]);
            stringBuffer.append(charArray[length - 1]);
            if (length != 2) {
                stringBuffer.append(' ');
            }
        }
        return stringBuffer.toString();
    }

    public void walkTree(int i10, int i11, Record[] recordArr) throws IOException {
        String strG = "";
        for (int i12 = 0; i12 < i10; i12++) {
            strG = a.g(strG, " ");
        }
        int i13 = i11;
        for (Record record : recordArr) {
            if (record == null) {
                PrintStream printStream = System.out;
                printStream.println(strG + "At position " + i13 + " (" + makeHex(i13, 6) + "):");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strG);
                sb2.append("Warning! Null record found.");
                printStream.println(sb2.toString());
            } else {
                int diskLen = getDiskLen(record);
                String strMakeHex = makeHex((int) record.getRecordType(), 4);
                String strReverseHex = reverseHex(strMakeHex);
                String string = record.getClass().toString();
                if (string.startsWith("class ")) {
                    string = string.substring(6);
                }
                if (string.startsWith("org.apache.poi.hslf.record.")) {
                    string = string.substring(27);
                }
                PrintStream printStream2 = System.out;
                printStream2.println(strG + "At position " + i13 + " (" + makeHex(i13, 6) + "):");
                StringBuilder sb3 = new StringBuilder();
                sb3.append(strG);
                sb3.append(" Record is of type ");
                sb3.append(string);
                printStream2.println(sb3.toString());
                StringBuilder sb4 = new StringBuilder();
                sb4.append(strG);
                sb4.append(" Type is ");
                sb4.append(record.getRecordType());
                sb4.append(" (");
                printStream2.println(C0644w3.l(sb4, strMakeHex, " -> ", strReverseHex, " )"));
                StringBuilder sb5 = new StringBuilder();
                sb5.append(strG);
                sb5.append(" Len is ");
                int i14 = diskLen - 8;
                sb5.append(i14);
                sb5.append(" (");
                sb5.append(makeHex(i14, 8));
                sb5.append("), on disk len is ");
                sb5.append(diskLen);
                printStream2.println(sb5.toString());
                if (this.optEscher && string.equals("PPDrawing")) {
                    EscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    record.writeOut(byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(byteArray, 0);
                    escherRecordCreateRecord.fillFields(byteArray, 0, defaultEscherRecordFactory);
                    printStream2.println(printEscherRecord(escherRecordCreateRecord));
                } else if (this.optVerbose && record.getChildRecords() == null) {
                    printStream2.println(strG + getPrintableRecordContents(record));
                }
                printStream2.println();
                if (record.getChildRecords() != null) {
                    walkTree(i10 + 3, i13 + 8, record.getChildRecords());
                }
                i13 += diskLen;
            }
        }
    }
}
