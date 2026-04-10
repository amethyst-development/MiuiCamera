package org.apache.poi.hwpf;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import org.apache.poi.hwpf.model.ComplexFileTable;
import org.apache.poi.hwpf.model.OldCHPBinTable;
import org.apache.poi.hwpf.model.OldPAPBinTable;
import org.apache.poi.hwpf.model.OldSectionTable;
import org.apache.poi.hwpf.model.PieceDescriptor;
import org.apache.poi.hwpf.model.TextPiece;
import org.apache.poi.hwpf.model.TextPieceTable;
import org.apache.poi.hwpf.usermodel.Range;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class HWPFOldDocument extends HWPFDocumentCore {
    private StringBuilder _text;
    private TextPieceTable tpt;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HWPFOldDocument(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(pOIFSFileSystem.getRoot());
    }

    @Override // org.apache.poi.hwpf.HWPFDocumentCore
    public Range getOverallRange() {
        return new Range(0, this._fib.getFibBase().getFcMac() - this._fib.getFibBase().getFcMin(), this);
    }

    @Override // org.apache.poi.hwpf.HWPFDocumentCore
    public Range getRange() {
        return getOverallRange();
    }

    @Override // org.apache.poi.hwpf.HWPFDocumentCore
    public StringBuilder getText() {
        return this._text;
    }

    @Override // org.apache.poi.hwpf.HWPFDocumentCore
    public TextPieceTable getTextTable() {
        return this.tpt;
    }

    @Override // org.apache.poi.POIDocument
    public void write(OutputStream outputStream) throws IOException {
        throw new IllegalStateException("Writing is not available for the older file formats");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Deprecated
    public HWPFOldDocument(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(directoryNode);
    }

    public HWPFOldDocument(DirectoryNode directoryNode) throws IOException {
        ComplexFileTable complexFileTable;
        boolean z4;
        super(directoryNode);
        int i10 = LittleEndian.getInt(this._mainStream, 136);
        int i11 = LittleEndian.getInt(this._mainStream, 140);
        int i12 = LittleEndian.getInt(this._mainStream, 184);
        int i13 = LittleEndian.getInt(this._mainStream, 188);
        int i14 = LittleEndian.getInt(this._mainStream, 192);
        int i15 = LittleEndian.getInt(this._mainStream, 196);
        int i16 = LittleEndian.getInt(this._mainStream, 352);
        StringBuffer stringBuffer = new StringBuffer();
        if (this._fib.getFibBase().isFComplex()) {
            byte[] bArr = this._mainStream;
            complexFileTable = new ComplexFileTable(bArr, bArr, i16, this._fib.getFibBase().getFcMin());
            TextPieceTable textPieceTable = complexFileTable.getTextPieceTable();
            this.tpt = textPieceTable;
            Iterator<TextPiece> it = textPieceTable.getTextPieces().iterator();
            while (it.hasNext()) {
                stringBuffer.append((CharSequence) it.next().getStringBuilder());
            }
        } else {
            PieceDescriptor pieceDescriptor = new PieceDescriptor(new byte[]{0, 0, 0, 0, 0, Ascii.DEL, 0, 0}, 0);
            pieceDescriptor.setFilePosition(this._fib.getFibBase().getFcMin());
            this.tpt = new TextPieceTable();
            int fcMac = this._fib.getFibBase().getFcMac() - this._fib.getFibBase().getFcMin();
            byte[] bArr2 = new byte[fcMac];
            System.arraycopy(this._mainStream, this._fib.getFibBase().getFcMin(), bArr2, 0, fcMac);
            TextPiece textPiece = new TextPiece(0, fcMac, bArr2, pieceDescriptor);
            this.tpt.add(textPiece);
            stringBuffer.append((CharSequence) textPiece.getStringBuilder());
            complexFileTable = null;
        }
        ComplexFileTable complexFileTable2 = complexFileTable;
        this._text = this.tpt.getText();
        this._cbt = new OldCHPBinTable(this._mainStream, i12, i13, this._fib.getFibBase().getFcMin(), this.tpt);
        this._pbt = new OldPAPBinTable(this._mainStream, i14, i15, this._fib.getFibBase().getFcMin(), this.tpt);
        this._st = new OldSectionTable(this._mainStream, i10, i11, this._fib.getFibBase().getFcMin(), this.tpt);
        try {
            z4 = Boolean.parseBoolean(System.getProperty("org.apache.poi.hwpf.preserveBinTables"));
        } catch (Exception unused) {
            z4 = false;
        }
        if (z4) {
            return;
        }
        this._cbt.rebuild(complexFileTable2);
        this._pbt.rebuild(this._text, complexFileTable2);
    }
}
