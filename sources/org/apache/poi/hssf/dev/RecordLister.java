package org.apache.poi.hssf.dev;

import A.N2;
import Mf.f;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintStream;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.hssf.record.RecordFactory;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public class RecordLister {
    String file;

    private static String byteToHex(byte b) {
        int i10 = b;
        if (b < 0) {
            i10 = b + 256;
        }
        String hexString = Integer.toHexString(i10);
        return i10 < 16 ? N2.g(SessionDescription.SUPPORTED_SDP_VERSION, hexString) : hexString;
    }

    private static String formatData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (bArr.length > 9) {
            stringBuffer.append(byteToHex(bArr[0]));
            stringBuffer.append(' ');
            stringBuffer.append(byteToHex(bArr[1]));
            stringBuffer.append(' ');
            stringBuffer.append(byteToHex(bArr[2]));
            stringBuffer.append(' ');
            stringBuffer.append(byteToHex(bArr[3]));
            stringBuffer.append("  ....  ");
            stringBuffer.append(byteToHex(bArr[bArr.length - 4]));
            stringBuffer.append(' ');
            stringBuffer.append(byteToHex(bArr[bArr.length - 3]));
            stringBuffer.append(' ');
            stringBuffer.append(byteToHex(bArr[bArr.length - 2]));
            stringBuffer.append(' ');
            stringBuffer.append(byteToHex(bArr[bArr.length - 1]));
        } else {
            for (byte b : bArr) {
                stringBuffer.append(byteToHex(b));
                stringBuffer.append(' ');
            }
        }
        return stringBuffer.toString();
    }

    private static String formatSID(int i10) {
        String hexString = Integer.toHexString(i10);
        String string = Integer.toString(i10);
        StringBuffer stringBuffer = new StringBuffer("0x");
        for (int length = hexString.length(); length < 4; length++) {
            stringBuffer.append('0');
        }
        stringBuffer.append(hexString);
        stringBuffer.append(" (");
        for (int length2 = string.length(); length2 < 4; length2++) {
            stringBuffer.append('0');
        }
        return f.f(stringBuffer, string, ")");
    }

    private static String formatSize(int i10) {
        String hexString = Integer.toHexString(i10);
        String string = Integer.toString(i10);
        StringBuffer stringBuffer = new StringBuffer();
        for (int length = hexString.length(); length < 3; length++) {
            stringBuffer.append('0');
        }
        stringBuffer.append(hexString);
        stringBuffer.append(" (");
        for (int length2 = string.length(); length2 < 3; length2++) {
            stringBuffer.append('0');
        }
        return f.f(stringBuffer, string, ")");
    }

    public static void main(String[] strArr) {
        if (strArr.length != 1 || strArr[0].equals("--help")) {
            PrintStream printStream = System.out;
            printStream.println("RecordLister");
            printStream.println("Outputs the summary of the records in file order");
            printStream.println("usage: java org.apache.poi.hssf.dev.RecordLister filename");
            return;
        }
        try {
            RecordLister recordLister = new RecordLister();
            recordLister.setFile(strArr[0]);
            recordLister.run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void run() throws IOException {
        RecordInputStream recordInputStream = new RecordInputStream(new POIFSFileSystem(new FileInputStream(this.file)).createDocumentInputStream("Workbook"));
        while (recordInputStream.hasNextRecord()) {
            int nextSid = recordInputStream.getNextSid();
            recordInputStream.nextRecord();
            int iAvailable = recordInputStream.available();
            Class<? extends Record> recordClass = RecordFactory.getRecordClass(nextSid);
            PrintStream printStream = System.out;
            printStream.print(formatSID(nextSid) + " - " + formatSize(iAvailable) + " bytes");
            if (recordClass != null) {
                printStream.print("  \t");
                printStream.print(recordClass.getName().replace("org.apache.poi.hssf.record.", ""));
            }
            printStream.println();
            byte[] remainder = recordInputStream.readRemainder();
            if (remainder.length > 0) {
                printStream.print("   ");
                printStream.println(formatData(remainder));
            }
        }
    }

    public void setFile(String str) {
        this.file = str;
    }
}
