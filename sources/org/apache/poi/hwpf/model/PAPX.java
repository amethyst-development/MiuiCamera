package org.apache.poi.hwpf.model;

import org.apache.poi.hwpf.sprm.ParagraphSprmUncompressor;
import org.apache.poi.hwpf.sprm.SprmBuffer;
import org.apache.poi.hwpf.sprm.SprmOperation;
import org.apache.poi.hwpf.usermodel.ParagraphProperties;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class PAPX extends BytePropertyNode<PAPX> {
    private ParagraphHeight _phe;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PAPX(int i10, int i11, CharIndexTranslator charIndexTranslator, byte[] bArr, ParagraphHeight paragraphHeight, byte[] bArr2) {
        super(i10, i11, charIndexTranslator, new SprmBuffer(bArr, 2));
        this._phe = paragraphHeight;
        SprmBuffer sprmBufferFindHuge = findHuge(new SprmBuffer(bArr, 2), bArr2);
        if (sprmBufferFindHuge != null) {
            this._buf = sprmBufferFindHuge;
        }
    }

    private SprmBuffer findHuge(SprmBuffer sprmBuffer, byte[] bArr) {
        byte[] byteArray = sprmBuffer.toByteArray();
        if (byteArray.length != 8 || bArr == null) {
            return null;
        }
        SprmOperation sprmOperation = new SprmOperation(byteArray, 2);
        if ((sprmOperation.getOperation() != 69 && sprmOperation.getOperation() != 70) || sprmOperation.getSizeCode() != 3) {
            return null;
        }
        int operand = sprmOperation.getOperand();
        if (operand + 1 >= bArr.length) {
            return null;
        }
        short s9 = LittleEndian.getShort(bArr, operand);
        if (operand + s9 >= bArr.length) {
            return null;
        }
        byte[] bArr2 = new byte[s9 + 2];
        bArr2[0] = byteArray[0];
        bArr2[1] = byteArray[1];
        System.arraycopy(bArr, operand + 2, bArr2, 2, s9);
        return new SprmBuffer(bArr2, 2);
    }

    @Override // org.apache.poi.hwpf.model.PropertyNode
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return this._phe.equals(((PAPX) obj)._phe);
        }
        return false;
    }

    public byte[] getGrpprl() {
        Object obj = this._buf;
        return obj == null ? new byte[0] : ((SprmBuffer) obj).toByteArray();
    }

    public short getIstd() {
        if (this._buf == null) {
            return (short) 0;
        }
        byte[] grpprl = getGrpprl();
        if (grpprl.length == 0) {
            return (short) 0;
        }
        return grpprl.length == 1 ? (short) LittleEndian.getUnsignedByte(grpprl, 0) : LittleEndian.getShort(grpprl);
    }

    public ParagraphHeight getParagraphHeight() {
        return this._phe;
    }

    @Internal
    @Deprecated
    public ParagraphProperties getParagraphProperties(StyleSheet styleSheet) {
        return styleSheet == null ? new ParagraphProperties() : ParagraphSprmUncompressor.uncompressPAP(styleSheet.getParagraphStyle(getIstd()), getGrpprl(), 2);
    }

    public SprmBuffer getSprmBuf() {
        return (SprmBuffer) this._buf;
    }

    public String toString() {
        return "PAPX from " + getStart() + " to " + getEnd() + " (in bytes " + getStartBytes() + " to " + getEndBytes() + ")";
    }

    public PAPX(int i10, int i11, byte[] bArr, ParagraphHeight paragraphHeight, byte[] bArr2) {
        super(i10, i11, new SprmBuffer(bArr, 2));
        this._phe = paragraphHeight;
        SprmBuffer sprmBufferFindHuge = findHuge(new SprmBuffer(bArr, 2), bArr2);
        if (sprmBufferFindHuge != null) {
            this._buf = sprmBufferFindHuge;
        }
    }

    @Deprecated
    public PAPX(int i10, int i11, CharIndexTranslator charIndexTranslator, SprmBuffer sprmBuffer, byte[] bArr) {
        super(i10, i11, charIndexTranslator, sprmBuffer);
        this._phe = new ParagraphHeight();
        SprmBuffer sprmBufferFindHuge = findHuge(sprmBuffer, bArr);
        if (sprmBufferFindHuge != null) {
            this._buf = sprmBufferFindHuge;
        }
    }

    public PAPX(int i10, int i11, SprmBuffer sprmBuffer) {
        super(i10, i11, sprmBuffer);
        this._phe = new ParagraphHeight();
    }
}
