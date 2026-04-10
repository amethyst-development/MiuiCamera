package org.apache.poi.hwpf.model;

import java.io.IOException;
import java.util.LinkedList;
import org.apache.poi.hwpf.model.io.HWPFFileSystem;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.hwpf.sprm.SprmBuffer;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class ComplexFileTable {
    private static final byte GRPPRL_TYPE = 1;
    private static final byte TEXT_PIECE_TABLE_TYPE = 2;
    private SprmBuffer[] _grpprls;
    protected TextPieceTable _tpt;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ComplexFileTable() {
        this._tpt = new TextPieceTable();
    }

    public SprmBuffer[] getGrpprls() {
        return this._grpprls;
    }

    public TextPieceTable getTextPieceTable() {
        return this._tpt;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public void writeTo(HWPFFileSystem hWPFFileSystem) throws IOException {
        writeTo(hWPFFileSystem.getStream("WordDocument"), hWPFFileSystem.getStream("1Table"));
    }

    public ComplexFileTable(byte[] bArr, byte[] bArr2, int i10, int i11) throws IOException {
        LinkedList linkedList = new LinkedList();
        while (bArr2[i10] == 1) {
            short s9 = LittleEndian.getShort(bArr2, i10 + 1);
            int i12 = i10 + 3;
            byte[] byteArray = LittleEndian.getByteArray(bArr2, i12, s9);
            i10 = i12 + s9;
            linkedList.add(new SprmBuffer(byteArray, false, 0));
        }
        this._grpprls = (SprmBuffer[]) linkedList.toArray(new SprmBuffer[linkedList.size()]);
        if (bArr2[i10] == 2) {
            this._tpt = new TextPieceTable(bArr, bArr2, i10 + 5, LittleEndian.getInt(bArr2, i10 + 1), i11);
            return;
        }
        throw new IOException("The text piece table is corrupted");
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream, HWPFOutputStream hWPFOutputStream2) throws IOException {
        hWPFOutputStream2.write(2);
        byte[] bArrWriteTo = this._tpt.writeTo(hWPFOutputStream);
        byte[] bArr = new byte[4];
        LittleEndian.putInt(bArr, bArrWriteTo.length);
        hWPFOutputStream2.write(bArr);
        hWPFOutputStream2.write(bArrWriteTo);
    }
}
