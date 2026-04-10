package org.apache.poi.hpbf.dev;

import A.C0644w3;
import A.W;
import A3.H2;
import V1.A;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import org.apache.poi.ddf.DefaultEscherRecordFactory;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherRecordFactory;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentEntry;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class HPBFDumper {
    private POIFSFileSystem fs;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HPBFDumper(POIFSFileSystem pOIFSFileSystem) {
        this.fs = pOIFSFileSystem;
    }

    private String dumpBytes(byte[] bArr, int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = bArr[i12 + i10];
            if (i13 < 0) {
                i13 += 256;
            }
            String hexString = Integer.toHexString(i13);
            if (hexString.length() == 1) {
                stringBuffer.append('0');
            }
            stringBuffer.append(hexString);
            stringBuffer.append(' ');
        }
        return stringBuffer.toString();
    }

    private void dumpEscherStream(byte[] bArr) {
        EscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
        int length = bArr.length;
        while (length > 0) {
            EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(bArr, 0);
            escherRecordCreateRecord.fillFields(bArr, 0, defaultEscherRecordFactory);
            length -= escherRecordCreateRecord.getRecordSize();
            System.out.println(escherRecordCreateRecord.toString());
        }
    }

    private static byte[] getData(DirectoryNode directoryNode, String str) throws IOException {
        byte[] bArr = new byte[((DocumentEntry) directoryNode.getEntry(str)).getSize()];
        directoryNode.createDocumentInputStream(str).read(bArr);
        return bArr;
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 1) {
            PrintStream printStream = System.err;
            printStream.println("Use:");
            printStream.println("  HPBFDumper <filename>");
            System.exit(1);
        }
        HPBFDumper hPBFDumper = new HPBFDumper(new FileInputStream(strArr[0]));
        System.out.println("Dumping " + strArr[0]);
        hPBFDumper.dumpContents();
        hPBFDumper.dumpEnvelope();
        hPBFDumper.dumpEscher();
        hPBFDumper.dump001CompObj(hPBFDumper.fs.getRoot());
        hPBFDumper.dumpQuill();
    }

    public void dump001CompObj(DirectoryNode directoryNode) {
    }

    public void dumpCONTENTSguessed(DirectoryNode directoryNode) throws IOException {
        byte[] bArr;
        byte[] bArr2;
        String str;
        byte[] data = getData(directoryNode, "CONTENTS");
        PrintStream printStream = System.out;
        String str2 = "";
        printStream.println("");
        printStream.println("CONTENTS - " + data.length + " bytes long:");
        String[] strArr = new String[20];
        String[] strArr2 = new String[20];
        int[] iArr = new int[20];
        int[] iArr2 = new int[20];
        int[] iArr3 = new int[20];
        int[] iArr4 = new int[20];
        int[] iArr5 = new int[20];
        int i10 = 0;
        for (int i11 = 20; i10 < i11; i11 = 20) {
            int i12 = i10 * 24;
            if (data[i12 + 32] == 24 && data[i12 + 33] == 0) {
                strArr[i10] = new String(data, i12 + 34, 4);
                iArr[i10] = LittleEndian.getUShort(data, i12 + 38);
                iArr2[i10] = LittleEndian.getUShort(data, i12 + 40);
                iArr3[i10] = LittleEndian.getUShort(data, i12 + 42);
                strArr2[i10] = new String(data, i12 + 44, 4);
                str = str2;
                iArr4[i10] = (int) LittleEndian.getUInt(data, i12 + 48);
                iArr5[i10] = (int) LittleEndian.getUInt(data, i12 + 52);
            } else {
                str = str2;
            }
            i10++;
            str2 = str;
        }
        String str3 = str2;
        String fromUnicodeLE = StringUtil.getFromUnicodeLE(data, iArr4[0], iArr5[0] / 2);
        int i13 = 0;
        while (i13 < 20) {
            String strI = i13 < 10 ? C0644w3.i(SessionDescription.SUPPORTED_SDP_VERSION, i13) : Integer.toString(i13);
            String str4 = str3;
            PrintStream printStream2 = System.out;
            printStream2.print(strI + " ");
            if (strArr[i13] == null) {
                printStream2.println("(not present)");
                bArr2 = data;
            } else {
                StringBuilder sb2 = new StringBuilder("\t");
                bArr2 = data;
                sb2.append(strArr[i13]);
                sb2.append(" ");
                sb2.append(iArr[i13]);
                sb2.append(" ");
                sb2.append(iArr2[i13]);
                sb2.append(" ");
                sb2.append(iArr3[i13]);
                printStream2.println(sb2.toString());
                StringBuilder sb3 = new StringBuilder("\t");
                sb3.append(strArr2[i13]);
                sb3.append(" from: ");
                A.j(sb3, " (", iArr4[i13]);
                sb3.append(iArr4[i13]);
                sb3.append("), len: ");
                A.j(sb3, " (", iArr5[i13]);
                sb3.append(iArr5[i13]);
                sb3.append(")");
                printStream2.println(sb3.toString());
            }
            i13++;
            str3 = str4;
            data = bArr2;
        }
        byte[] bArr3 = data;
        String str5 = str3;
        W.j(System.out, str5, "TEXT:", fromUnicodeLE, str5);
        int i14 = 0;
        while (i14 < 20) {
            if (strArr[i14] == null) {
                bArr = bArr3;
            } else {
                int i15 = iArr4[i14];
                PrintStream printStream3 = System.out;
                printStream3.println(strArr[i14] + " -> " + strArr2[i14] + " @ " + Integer.toHexString(i15) + " (" + i15 + ")");
                StringBuilder sb4 = new StringBuilder("\t");
                bArr = bArr3;
                sb4.append(dumpBytes(bArr, i15, 4));
                printStream3.println(sb4.toString());
                StringBuilder sb5 = new StringBuilder("\t");
                sb5.append(dumpBytes(bArr, i15 + 4, 4));
                printStream3.println(sb5.toString());
                printStream3.println("\t" + dumpBytes(bArr, i15 + 8, 4));
                printStream3.println("\t(etc)");
            }
            i14++;
            bArr3 = bArr;
        }
    }

    public void dumpCONTENTSraw(DirectoryNode directoryNode) throws IOException {
        byte[] data = getData(directoryNode, "CONTENTS");
        PrintStream printStream = System.out;
        printStream.println("");
        printStream.println("CONTENTS - " + data.length + " bytes long:");
        printStream.println(new String(data, 0, 8) + dumpBytes(data, 8, 24));
        int i10 = 32;
        boolean z4 = true;
        while (i10 < 512) {
            if (z4) {
                System.out.println(dumpBytes(data, i10, 2));
                i10 += 2;
            }
            String str = new String(data, i10, 4);
            int i11 = z4 ? 6 : 8;
            PrintStream printStream2 = System.out;
            StringBuilder sbI = H2.i(str, " ");
            sbI.append(dumpBytes(data, i10 + 4, i11));
            printStream2.println(sbI.toString());
            i10 += i11 + 4;
            z4 = !z4;
        }
        int i12 = -1;
        for (int i13 = 512; i13 < data.length - 2 && i12 == -1; i13++) {
            if (data[i13] == 0 && data[i13 + 1] == 0 && data[i13 + 2] == 0) {
                i12 = i13;
            }
        }
        if (i12 > 0) {
            PrintStream printStream3 = System.out;
            printStream3.println("");
            printStream3.println(StringUtil.getFromUnicodeLE(data, 512, (i12 - 512) / 2));
        }
    }

    public void dumpContents() throws IOException {
        byte[] data = getData(this.fs.getRoot(), "Contents");
        PrintStream printStream = System.out;
        printStream.println("");
        printStream.println("Contents - " + data.length + " bytes long:");
    }

    public void dumpEnvelope() throws IOException {
        byte[] data = getData(this.fs.getRoot(), "Envelope");
        PrintStream printStream = System.out;
        printStream.println("");
        printStream.println("Envelope - " + data.length + " bytes long:");
    }

    public void dumpEscher() throws IOException {
        DirectoryNode directoryNode = (DirectoryNode) this.fs.getRoot().getEntry("Escher");
        dumpEscherStm(directoryNode);
        dumpEscherDelayStm(directoryNode);
    }

    public void dumpEscherDelayStm(DirectoryNode directoryNode) throws IOException {
        byte[] data = getData(directoryNode, "EscherDelayStm");
        PrintStream printStream = System.out;
        printStream.println("");
        printStream.println("EscherDelayStm - " + data.length + " bytes long:");
        if (data.length > 0) {
            dumpEscherStream(data);
        }
    }

    public void dumpEscherStm(DirectoryNode directoryNode) throws IOException {
        byte[] data = getData(directoryNode, "EscherStm");
        PrintStream printStream = System.out;
        printStream.println("");
        printStream.println("EscherStm - " + data.length + " bytes long:");
        if (data.length > 0) {
            dumpEscherStream(data);
        }
    }

    public void dumpQuill() throws IOException {
        DirectoryNode directoryNode = (DirectoryNode) ((DirectoryNode) this.fs.getRoot().getEntry("Quill")).getEntry("QuillSub");
        dump001CompObj(directoryNode);
        dumpCONTENTSraw(directoryNode);
        dumpCONTENTSguessed(directoryNode);
    }

    public HPBFDumper(InputStream inputStream) throws IOException {
        this(new POIFSFileSystem(inputStream));
    }
}
