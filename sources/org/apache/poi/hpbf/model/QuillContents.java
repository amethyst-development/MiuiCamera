package org.apache.poi.hpbf.model;

import A.Q;
import java.io.IOException;
import org.apache.poi.hpbf.model.qcbits.QCBit;
import org.apache.poi.hpbf.model.qcbits.QCPLCBit;
import org.apache.poi.hpbf.model.qcbits.QCTextBit;
import org.apache.poi.hpbf.model.qcbits.UnknownQCBit;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class QuillContents extends HPBFPart {
    private static final String[] PATH = {"Quill", "QuillSub", "CONTENTS"};
    private QCBit[] bits;

    public QuillContents(DirectoryNode directoryNode) throws IOException {
        super(directoryNode, PATH);
        String str = new String(this.data, 0, 8);
        if (!str.equals("CHNKINK ")) {
            throw new IllegalArgumentException(Q.e("Expecting 'CHNKINK ' but was '", str, "'"));
        }
        this.bits = new QCBit[20];
        for (int i10 = 0; i10 < 20; i10++) {
            int i11 = i10 * 24;
            byte[] bArr = this.data;
            if (bArr[i11 + 32] == 24 && bArr[i11 + 33] == 0) {
                String str2 = new String(bArr, i11 + 34, 4);
                int uShort = LittleEndian.getUShort(this.data, i11 + 38);
                int uShort2 = LittleEndian.getUShort(this.data, i11 + 40);
                int uShort3 = LittleEndian.getUShort(this.data, i11 + 42);
                String str3 = new String(this.data, i11 + 44, 4);
                int uInt = (int) LittleEndian.getUInt(this.data, i11 + 48);
                int uInt2 = (int) LittleEndian.getUInt(this.data, i11 + 52);
                byte[] bArr2 = new byte[uInt2];
                System.arraycopy(this.data, uInt, bArr2, 0, uInt2);
                if (str3.equals("TEXT")) {
                    this.bits[i10] = new QCTextBit(str2, str3, bArr2);
                } else if (str3.equals("PLC ")) {
                    this.bits[i10] = QCPLCBit.createQCPLCBit(str2, str3, bArr2);
                } else {
                    this.bits[i10] = new UnknownQCBit(str2, str3, bArr2);
                }
                this.bits[i10].setOptA(uShort);
                this.bits[i10].setOptB(uShort2);
                this.bits[i10].setOptC(uShort3);
                this.bits[i10].setDataOffset(uInt);
            }
        }
    }

    @Override // org.apache.poi.hpbf.model.HPBFPart
    public void generateData() {
        throw new IllegalStateException("Not done yet!");
    }

    public QCBit[] getBits() {
        return this.bits;
    }
}
