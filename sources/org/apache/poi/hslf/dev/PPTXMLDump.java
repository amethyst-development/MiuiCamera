package org.apache.poi.hslf.dev;

import A.C0542c0;
import A.M;
import A.N;
import Mf.f;
import androidx.concurrent.futures.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringWriter;
import java.io.Writer;
import org.apache.poi.hslf.model.PPFont;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.openxml4j.opc.ContentTypes;
import org.apache.poi.poifs.filesystem.DocumentEntry;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class PPTXMLDump {
    public static final int HEADER_SIZE = 8;
    public static final String PICTURES_ENTRY = "Pictures";
    public static final int PICT_HEADER_SIZE = 25;
    public static final String PPDOC_ENTRY = "PowerPoint Document";
    protected byte[] docstream;
    protected boolean hexHeader = true;
    protected Writer out;
    protected byte[] pictstream;
    public static String CR = System.getProperty("line.separator");
    private static final byte[] hexval = {PPFont.FF_MODERN, 49, 50, 51, 52, 53, 54, 55, PaletteRecord.STANDARD_PALETTE_SIZE, 57, 65, 66, 67, 68, 69, 70};

    public PPTXMLDump(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        POIFSFileSystem pOIFSFileSystem = new POIFSFileSystem(fileInputStream);
        fileInputStream.close();
        this.docstream = new byte[((DocumentEntry) pOIFSFileSystem.getRoot().getEntry(PPDOC_ENTRY)).getSize()];
        pOIFSFileSystem.createDocumentInputStream(PPDOC_ENTRY).read(this.docstream);
        try {
            this.pictstream = new byte[((DocumentEntry) pOIFSFileSystem.getRoot().getEntry(PICTURES_ENTRY)).getSize()];
            pOIFSFileSystem.createDocumentInputStream(PICTURES_ENTRY).read(this.pictstream);
        } catch (FileNotFoundException unused) {
        }
    }

    private String getPictureType(byte[] bArr) {
        int uShort = LittleEndian.getUShort(bArr, 0);
        return uShort != 8544 ? uShort != 18080 ? uShort != 28160 ? "unknown" : ContentTypes.EXTENSION_PNG : ContentTypes.EXTENSION_JPG_2 : "wmf";
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length == 0) {
            System.out.println("Usage: PPTXMLDump (options) pptfile\nWhere options include:\n    -f     write output to <pptfile>.xml file in the current directory");
            return;
        }
        boolean z4 = false;
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (!strArr[i10].startsWith("-")) {
                File file = new File(strArr[i10]);
                PPTXMLDump pPTXMLDump = new PPTXMLDump(file);
                PrintStream printStream = System.out;
                printStream.println("Dumping " + strArr[i10]);
                if (z4) {
                    FileWriter fileWriter = new FileWriter(file.getName() + ".xml");
                    pPTXMLDump.dump(fileWriter);
                    fileWriter.close();
                } else {
                    StringWriter stringWriter = new StringWriter();
                    pPTXMLDump.dump(stringWriter);
                    printStream.println(stringWriter.toString());
                }
            } else if ("-f".equals(strArr[i10])) {
                z4 = true;
            }
        }
    }

    private static void write(Writer writer, String str, int i10) throws IOException {
        for (int i11 = 0; i11 < i10; i11++) {
            writer.write("  ");
        }
        writer.write(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void dump(Writer writer) throws IOException {
        this.out = writer;
        write(writer, "<Presentation>" + CR, 0);
        if (this.pictstream != null) {
            write(writer, "<Pictures>" + CR, 1);
            dumpPictures(this.pictstream, 1);
            write(writer, "</Pictures>" + CR, 1);
        }
        write(writer, "<PowerPointDocument>" + CR, 1);
        byte[] bArr = this.docstream;
        dump(bArr, 0, bArr.length, 2);
        write(writer, "</PowerPointDocument>" + CR, 1);
        write(writer, "</Presentation>", 0);
    }

    public void dumpPictures(byte[] bArr, int i10) throws IOException {
        int i11 = 0;
        while (i11 < bArr.length) {
            byte[] bArr2 = new byte[25];
            System.arraycopy(bArr, i11, bArr2, 0, 25);
            int i12 = LittleEndian.getInt(bArr2, 4);
            int i13 = i12 - 17;
            byte[] bArr3 = new byte[i13];
            System.arraycopy(bArr, i11 + 25, bArr3, 0, i13);
            i11 += i12 + 8;
            Writer writer = this.out;
            StringBuilder sbG = f.g(i13, "<picture size=\"", "\" type=\"");
            sbG.append(getPictureType(bArr2));
            sbG.append("\">");
            sbG.append(CR);
            write(writer, sbG.toString(), i10 + 1);
            int i14 = i10 + 2;
            write(this.out, "<header>" + CR, i14);
            dump(this.out, bArr2, 0, 25, i14, true);
            write(this.out, "</header>" + CR, i14);
            write(this.out, "<imgdata>" + CR, i14);
            dump(this.out, bArr3, 0, Math.min(i13, 100), i14, true);
            write(this.out, "</imgdata>" + CR, i14);
            write(this.out, "</picture>" + CR, i10 + 1);
        }
    }

    public void dump(byte[] bArr, int i10, int i11, int i12) throws IOException {
        int i13 = i10;
        while (i13 <= (i10 + i11) - 8 && i13 >= 0) {
            int uShort = LittleEndian.getUShort(bArr, i13);
            int uShort2 = LittleEndian.getUShort(bArr, i13 + 2);
            int uInt = (int) LittleEndian.getUInt(bArr, i13 + 4);
            int i14 = i13 + 8;
            String strRecordName = RecordTypes.recordName(uShort2);
            Writer writer = this.out;
            StringBuilder sbH = M.h("<", strRecordName, " info=\"", uShort, "\" type=\"");
            a.h(sbH, uShort2, "\" size=\"", uInt, "\" offset=\"");
            write(writer, C0542c0.k(sbH, "\"", i13), i12);
            if (this.hexHeader) {
                this.out.write(" header=\"");
                dump(this.out, bArr, i13, 8, 0, false);
                this.out.write("\"");
            }
            this.out.write(">" + CR);
            int i15 = i12 + 1;
            if ((uShort & 15) == 15) {
                dump(bArr, i14, uInt, i15);
            } else {
                dump(this.out, bArr, i14, Math.min(uInt, bArr.length - i14), i15, true);
            }
            Writer writer2 = this.out;
            StringBuilder sbI = N.i("</", strRecordName, ">");
            sbI.append(CR);
            write(writer2, sbI.toString(), i12);
            i13 = i14 + uInt;
        }
    }

    private static void dump(Writer writer, byte[] bArr, int i10, int i11, int i12, boolean z4) throws IOException {
        for (int i13 = 0; i13 < i12; i13++) {
            writer.write("  ");
        }
        int i14 = i10;
        while (true) {
            int i15 = i10 + i11;
            if (i14 >= i15) {
                break;
            }
            byte b = bArr[i14];
            byte[] bArr2 = hexval;
            writer.write((char) bArr2[(b & 240) >> 4]);
            writer.write((char) bArr2[b & 15]);
            writer.write(32);
            int i16 = i14 + 1;
            if ((i16 - i10) % 25 == 0 && i14 != i15 - 1) {
                writer.write(CR);
                for (int i17 = 0; i17 < i12; i17++) {
                    writer.write("  ");
                }
            }
            i14 = i16;
        }
        if (!z4 || i11 <= 0) {
            return;
        }
        writer.write(CR);
    }
}
