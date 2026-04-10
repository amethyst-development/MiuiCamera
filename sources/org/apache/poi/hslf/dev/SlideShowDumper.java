package org.apache.poi.hslf.dev;

import A.X;
import androidx.concurrent.futures.a;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import org.apache.poi.ddf.DefaultEscherRecordFactory;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherRecordFactory;
import org.apache.poi.ddf.EscherTextboxRecord;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.poifs.filesystem.DocumentEntry;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class SlideShowDumper {
    private byte[] _docstream;
    private boolean basicEscher;
    private boolean ddfEscher;
    private POIFSFileSystem filesystem;
    private InputStream istream;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SlideShowDumper(String str) throws IOException {
        this(new FileInputStream(str));
    }

    public static void main(String[] strArr) throws IOException {
        if (strArr.length == 0) {
            System.err.println("Useage: SlideShowDumper [-escher|-basicescher] <filename>");
            return;
        }
        String str = strArr[0];
        if (strArr.length > 1) {
            str = strArr[1];
        }
        SlideShowDumper slideShowDumper = new SlideShowDumper(str);
        if (strArr.length > 1) {
            if (strArr[0].equalsIgnoreCase("-escher")) {
                slideShowDumper.setDDFEscher(true);
            } else {
                slideShowDumper.setBasicEscher(true);
            }
        }
        slideShowDumper.printDump();
        slideShowDumper.close();
    }

    public void close() throws IOException {
        InputStream inputStream = this.istream;
        if (inputStream != null) {
            inputStream.close();
        }
        this.filesystem = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String makeHex(short s9) {
        String upperCase = Integer.toHexString(s9).toUpperCase();
        return upperCase.length() == 1 ? SessionDescription.SUPPORTED_SDP_VERSION.concat(upperCase) : upperCase;
    }

    public void printDump() {
        walkTree(0, 0, this._docstream.length);
    }

    public void setBasicEscher(boolean z4) {
        this.basicEscher = z4;
        this.ddfEscher = !z4;
    }

    public void setDDFEscher(boolean z4) {
        this.ddfEscher = z4;
        this.basicEscher = !z4;
    }

    public void walkEscherBasic(int i10, int i11, int i12) {
        long j10;
        if (i12 < 8) {
            return;
        }
        String strG = "";
        for (int i13 = 0; i13 < i10; i13++) {
            strG = a.g(strG, " ");
        }
        long uShort = LittleEndian.getUShort(this._docstream, i11 + 2);
        long uInt = LittleEndian.getUInt(this._docstream, i11 + 4);
        int i14 = (int) uShort;
        String strMakeHex = makeHex(i14);
        PrintStream printStream = System.out;
        printStream.println(strG + "At position " + i11 + " (" + makeHex(i11) + "):");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strG);
        sb2.append("Type is ");
        sb2.append(uShort);
        X.n(sb2, " (", strMakeHex, "), len is ");
        sb2.append(uInt);
        sb2.append(" (");
        int i15 = (int) uInt;
        sb2.append(makeHex(i15));
        sb2.append(")");
        printStream.println(sb2.toString());
        String strRecordName = RecordTypes.recordName(i14);
        if (strRecordName != null) {
            printStream.println(strG + "That's an Escher Record: " + strRecordName);
        } else {
            printStream.println(strG + "(Unknown Escher Record)");
        }
        if (uShort == 61453) {
            printStream.print(strG);
            int i16 = 8;
            while (i16 < 16) {
                short s9 = this._docstream[i16 + i11];
                if (s9 < 0) {
                    s9 = (short) (s9 + 256);
                }
                long j11 = uInt;
                System.out.print(i16 + "=" + ((int) s9) + " (" + makeHex(s9) + ")  ");
                i16++;
                uInt = j11;
            }
            j10 = uInt;
            PrintStream printStream2 = System.out;
            printStream2.println("");
            printStream2.print(strG);
            for (int i17 = 20; i17 < 28; i17++) {
                short s10 = this._docstream[i17 + i11];
                if (s10 < 0) {
                    s10 = (short) (s10 + 256);
                }
                System.out.print(i17 + "=" + ((int) s10) + " (" + makeHex(s10) + ")  ");
            }
            System.out.println("");
        } else {
            j10 = uInt;
        }
        System.out.println("");
        if (uShort == 61443 || uShort == 61444) {
            walkEscherBasic(i10 + 3, i11 + 8, i15);
        }
        if (j10 < i12) {
            walkEscherBasic(i10, i11 + i15 + 8, (i12 - i15) - 8);
        }
    }

    public void walkEscherDDF(int i10, int i11, int i12) {
        int i13;
        int i14;
        if (i12 < 8) {
            return;
        }
        String strG = "";
        for (int i15 = 0; i15 < i10; i15++) {
            strG = a.g(strG, " ");
        }
        byte[] bArr = new byte[i12];
        System.arraycopy(this._docstream, i11, bArr, 0, i12);
        EscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
        EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(bArr, 0);
        escherRecordCreateRecord.fillFields(bArr, 0, defaultEscherRecordFactory);
        long uShort = LittleEndian.getUShort(bArr, 2);
        long uShort2 = LittleEndian.getUShort(bArr, 4);
        int recordSize = escherRecordCreateRecord.getRecordSize();
        PrintStream printStream = System.out;
        printStream.println(strG + "At position " + i11 + " (" + makeHex(i11) + "):");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strG);
        sb2.append("Type is ");
        sb2.append(uShort);
        sb2.append(" (");
        sb2.append(makeHex((int) uShort));
        sb2.append("), len is ");
        sb2.append(uShort2);
        sb2.append(" (");
        int i16 = (int) uShort2;
        sb2.append(makeHex(i16));
        sb2.append(") (");
        long j10 = uShort2 + 8;
        sb2.append(j10);
        sb2.append(") - record claims ");
        sb2.append(recordSize);
        printStream.println(sb2.toString());
        if (recordSize != 8 && recordSize != j10) {
            printStream.println(strG + "** Atom length of " + uShort2 + " (" + j10 + ") doesn't match record length of " + recordSize);
        }
        if (escherRecordCreateRecord instanceof EscherContainerRecord) {
            StringBuilder sbG = androidx.constraintlayout.core.a.g(strG);
            sbG.append(((EscherContainerRecord) escherRecordCreateRecord).toString());
            printStream.println(sbG.toString());
            walkEscherDDF(i10 + 3, i11 + 8, i16);
        } else {
            StringBuilder sbG2 = androidx.constraintlayout.core.a.g(strG);
            sbG2.append(escherRecordCreateRecord.toString());
            printStream.println(sbG2.toString());
        }
        if (uShort == 61451) {
            recordSize = i16 + 8;
        }
        if (uShort == 61453) {
            recordSize = i16 + 8;
            escherRecordCreateRecord.fillFields(bArr, 0, defaultEscherRecordFactory);
            if (!(escherRecordCreateRecord instanceof EscherTextboxRecord)) {
                printStream.println(strG + "** Really a msofbtClientTextbox !");
            }
        }
        if (recordSize != 8 || uShort2 <= 8) {
            i13 = i12;
            i14 = ((int) (((long) i11) + uShort2)) + 8;
        } else {
            walkEscherDDF(i10 + 3, i11 + 8, i16);
            i14 = ((int) (((long) i11) + uShort2)) + 8;
            i13 = i12;
        }
        int i17 = ((int) (((long) i13) - uShort2)) - 8;
        if (i17 >= 8) {
            walkEscherDDF(i10, i14, i17);
        }
    }

    public void walkTree(int i10, int i11, int i12) {
        int i13 = i12 + i11;
        while (i11 <= i13 - 8) {
            long uShort = LittleEndian.getUShort(this._docstream, i11 + 2);
            long uInt = LittleEndian.getUInt(this._docstream, i11 + 4);
            byte b = this._docstream[i11];
            String strG = "";
            for (int i14 = 0; i14 < i10; i14++) {
                strG = a.g(strG, " ");
            }
            PrintStream printStream = System.out;
            printStream.println(strG + "At position " + i11 + " (" + makeHex(i11) + "):");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strG);
            sb2.append("Type is ");
            sb2.append(uShort);
            sb2.append(" (");
            int i15 = (int) uShort;
            sb2.append(makeHex(i15));
            sb2.append("), len is ");
            sb2.append(uInt);
            sb2.append(" (");
            int i16 = (int) uInt;
            sb2.append(makeHex(i16));
            sb2.append(")");
            printStream.println(sb2.toString());
            String strRecordName = RecordTypes.recordName(i15);
            int i17 = i11 + 8;
            if (strRecordName != null) {
                printStream.println(strG + "That's a " + strRecordName);
                int i18 = b & 15;
                if (uShort == 5003 && b == 0) {
                    i18 = 15;
                }
                if (uShort == 0 || i18 != 15) {
                    printStream.println();
                } else if (uShort == 1035 || uShort == 1036) {
                    printStream.println();
                    if (this.ddfEscher) {
                        walkEscherDDF(i10 + 3, i11 + 16, i16 - 8);
                    } else if (this.basicEscher) {
                        walkEscherBasic(i10 + 3, i11 + 16, i16 - 8);
                    }
                } else {
                    printStream.println();
                    walkTree(i10 + 2, i17, i16);
                }
            } else {
                printStream.println(strG + "** unknown record **");
                printStream.println();
            }
            i11 = i17 + i16;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SlideShowDumper(InputStream inputStream) throws IOException {
        this(new POIFSFileSystem(inputStream));
        this.istream = inputStream;
    }

    public String makeHex(int i10) {
        String upperCase = Integer.toHexString(i10).toUpperCase();
        return upperCase.length() == 1 ? "000".concat(upperCase) : upperCase.length() == 2 ? "00".concat(upperCase) : upperCase.length() == 3 ? SessionDescription.SUPPORTED_SDP_VERSION.concat(upperCase) : upperCase;
    }

    public SlideShowDumper(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this.ddfEscher = false;
        this.basicEscher = false;
        this.filesystem = pOIFSFileSystem;
        this._docstream = new byte[((DocumentEntry) pOIFSFileSystem.getRoot().getEntry(PPTXMLDump.PPDOC_ENTRY)).getSize()];
        pOIFSFileSystem.createDocumentInputStream(PPTXMLDump.PPDOC_ENTRY).read(this._docstream);
    }
}
