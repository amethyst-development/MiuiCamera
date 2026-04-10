package org.apache.poi.hwpf.usermodel;

import A.C0542c0;
import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class LineSpacingDescriptor implements Cloneable {
    short _dyaLine;
    short _fMultiLinespace;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LineSpacingDescriptor() {
        this._dyaLine = EscherProperties.GEOTEXT__REVERSEROWORDER;
        this._fMultiLinespace = (short) 1;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        LineSpacingDescriptor lineSpacingDescriptor = (LineSpacingDescriptor) obj;
        return this._dyaLine == lineSpacingDescriptor._dyaLine && this._fMultiLinespace == lineSpacingDescriptor._fMultiLinespace;
    }

    public boolean isEmpty() {
        return this._dyaLine == 0 && this._fMultiLinespace == 0;
    }

    public void serialize(byte[] bArr, int i10) {
        LittleEndian.putShort(bArr, i10, this._dyaLine);
        LittleEndian.putShort(bArr, i10 + 2, this._fMultiLinespace);
    }

    public void setDyaLine(short s9) {
        this._dyaLine = s9;
    }

    public void setMultiLinespace(short s9) {
        this._fMultiLinespace = s9;
    }

    public int toInt() {
        byte[] bArr = new byte[4];
        serialize(bArr, 0);
        return LittleEndian.getInt(bArr);
    }

    public String toString() {
        if (isEmpty()) {
            return "[LSPD] EMPTY";
        }
        StringBuilder sb2 = new StringBuilder("[LSPD] (dyaLine: ");
        sb2.append((int) this._dyaLine);
        sb2.append("; fMultLinespace: ");
        return C0542c0.k(sb2, ")", this._fMultiLinespace);
    }

    public LineSpacingDescriptor(byte[] bArr, int i10) {
        this._dyaLine = LittleEndian.getShort(bArr, i10);
        this._fMultiLinespace = LittleEndian.getShort(bArr, i10 + 2);
    }
}
