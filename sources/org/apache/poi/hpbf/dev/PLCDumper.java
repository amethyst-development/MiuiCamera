package org.apache.poi.hpbf.dev;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import org.apache.poi.hpbf.HPBFDocument;
import org.apache.poi.hpbf.model.QuillContents;
import org.apache.poi.hpbf.model.qcbits.QCBit;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.HexDump;

/* JADX INFO: loaded from: classes7.dex */
public final class PLCDumper {
    private HPBFDocument doc;

    /* JADX INFO: renamed from: qc, reason: collision with root package name */
    private QuillContents f27273qc;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PLCDumper(HPBFDocument hPBFDocument) {
        this.doc = hPBFDocument;
        this.f27273qc = hPBFDocument.getQuillContents();
    }

    private void dumpBit(QCBit qCBit, int i10) {
        PrintStream printStream = System.out;
        printStream.println("");
        printStream.println("Dumping " + qCBit.getBitType() + " bit at " + i10);
        printStream.println("  Is a " + qCBit.getThingType() + ", number is " + qCBit.getOptA());
        printStream.println("  Starts at " + qCBit.getDataOffset() + " (0x" + Integer.toHexString(qCBit.getDataOffset()) + ")");
        printStream.println("  Runs for  " + qCBit.getLength() + " (0x" + Integer.toHexString(qCBit.getLength()) + ")");
        printStream.println(HexDump.dump(qCBit.getData(), 0L, 0));
    }

    private void dumpPLC() {
        QCBit[] bits = this.f27273qc.getBits();
        for (int i10 = 0; i10 < bits.length; i10++) {
            QCBit qCBit = bits[i10];
            if (qCBit != null && qCBit.getBitType().equals("PLC ")) {
                dumpBit(bits[i10], i10);
            }
        }
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length < 1) {
            PrintStream printStream = System.err;
            printStream.println("Use:");
            printStream.println("  PLCDumper <filename>");
            System.exit(1);
        }
        PLCDumper pLCDumper = new PLCDumper(new FileInputStream(strArr[0]));
        System.out.println("Dumping " + strArr[0]);
        pLCDumper.dumpPLC();
    }

    public PLCDumper(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(new HPBFDocument(pOIFSFileSystem));
    }

    public PLCDumper(InputStream inputStream) throws IOException {
        this(new POIFSFileSystem(inputStream));
    }
}
