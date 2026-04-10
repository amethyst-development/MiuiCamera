package org.apache.poi.hslf.extractor;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Vector;
import org.apache.poi.hslf.dev.PPTXMLDump;
import org.apache.poi.hslf.model.TextRun;
import org.apache.poi.hslf.record.CString;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.hslf.record.StyleTextPropAtom;
import org.apache.poi.hslf.record.TextBytesAtom;
import org.apache.poi.hslf.record.TextCharsAtom;
import org.apache.poi.hslf.record.TextHeaderAtom;
import org.apache.poi.poifs.filesystem.DocumentEntry;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class QuickButCruddyTextExtractor {
    private POIFSFileSystem fs;
    private InputStream is;
    private byte[] pptContents;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public QuickButCruddyTextExtractor(String str) throws IOException {
        this(new FileInputStream(str));
    }

    public static void main(String[] strArr) throws IOException {
        if (strArr.length < 1) {
            PrintStream printStream = System.err;
            printStream.println("Useage:");
            printStream.println("\tQuickButCruddyTextExtractor <file>");
            System.exit(1);
        }
        QuickButCruddyTextExtractor quickButCruddyTextExtractor = new QuickButCruddyTextExtractor(strArr[0]);
        System.out.println(quickButCruddyTextExtractor.getTextAsString());
        quickButCruddyTextExtractor.close();
    }

    public void close() throws IOException {
        InputStream inputStream = this.is;
        if (inputStream != null) {
            inputStream.close();
        }
        this.fs = null;
    }

    public int findTextRecords(int i10, Vector<String> vector) {
        int uInt = (int) LittleEndian.getUInt(this.pptContents, i10 + 4);
        byte[] bArr = this.pptContents;
        if ((bArr[i10] & 15) == 15) {
            return i10 + 8;
        }
        long uShort = LittleEndian.getUShort(bArr, i10 + 2);
        TextRun textRun = uShort == ((long) RecordTypes.TextBytesAtom.typeID) ? new TextRun((TextHeaderAtom) null, (TextBytesAtom) Record.createRecordForType(uShort, this.pptContents, i10, uInt + 8), (StyleTextPropAtom) null) : null;
        if (uShort == RecordTypes.TextCharsAtom.typeID) {
            textRun = new TextRun((TextHeaderAtom) null, (TextCharsAtom) Record.createRecordForType(uShort, this.pptContents, i10, uInt + 8), (StyleTextPropAtom) null);
        }
        if (uShort == RecordTypes.CString.typeID) {
            String text = ((CString) Record.createRecordForType(uShort, this.pptContents, i10, uInt + 8)).getText();
            if (!text.equals("___PPT10") && !text.equals("Default Design")) {
                vector.add(text);
            }
        }
        if (textRun != null) {
            vector.add(textRun.getText());
        }
        int i11 = i10 + 8 + uInt;
        if (i11 > this.pptContents.length - 8) {
            return -1;
        }
        return i11;
    }

    public String getTextAsString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : getTextAsVector()) {
            stringBuffer.append(str);
            if (!str.endsWith("\n")) {
                stringBuffer.append('\n');
            }
        }
        return stringBuffer.toString();
    }

    public Vector<String> getTextAsVector() {
        Vector<String> vector = new Vector<>();
        int iFindTextRecords = 0;
        while (iFindTextRecords != -1) {
            iFindTextRecords = findTextRecords(iFindTextRecords, vector);
        }
        return vector;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public QuickButCruddyTextExtractor(InputStream inputStream) throws IOException {
        this(new POIFSFileSystem(inputStream));
        this.is = inputStream;
    }

    public QuickButCruddyTextExtractor(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this.fs = pOIFSFileSystem;
        this.pptContents = new byte[((DocumentEntry) pOIFSFileSystem.getRoot().getEntry(PPTXMLDump.PPDOC_ENTRY)).getSize()];
        this.fs.createDocumentInputStream(PPTXMLDump.PPDOC_ENTRY).read(this.pptContents);
    }
}
