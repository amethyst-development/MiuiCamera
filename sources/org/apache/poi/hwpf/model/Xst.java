package org.apache.poi.hwpf.model;

import java.util.Arrays;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class Xst {
    private int _cch;
    private char[] _rgtchar;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Xst() {
        this._cch = 0;
        this._rgtchar = new char[0];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Xst xst = (Xst) obj;
        return this._cch == xst._cch && Arrays.equals(this._rgtchar, xst._rgtchar);
    }

    public String getAsJavaString() {
        return new String(this._rgtchar);
    }

    public int getCch() {
        return this._cch;
    }

    public char[] getRgtchar() {
        return this._rgtchar;
    }

    public int getSize() {
        return (this._rgtchar.length * 2) + 2;
    }

    public int hashCode() {
        return Arrays.hashCode(this._rgtchar) + ((this._cch + 31) * 31);
    }

    public void serialize(byte[] bArr, int i10) {
        LittleEndian.putUShort(bArr, i10, this._cch);
        int i11 = i10 + 2;
        for (char c6 : this._rgtchar) {
            LittleEndian.putShort(bArr, i11, (short) c6);
            i11 += 2;
        }
    }

    public String toString() {
        return new String("Xst [" + this._cch + "; " + ((Object) this._rgtchar) + "]");
    }

    public Xst(byte[] bArr, int i10) {
        int uShort = LittleEndian.getUShort(bArr, i10);
        this._cch = uShort;
        int i11 = i10 + 2;
        this._rgtchar = new char[uShort];
        for (int i12 = 0; i12 < this._cch; i12++) {
            this._rgtchar[i12] = (char) LittleEndian.getShort(bArr, i11);
            i11 += 2;
        }
    }

    public Xst(String str) {
        this._cch = str.length();
        this._rgtchar = str.toCharArray();
    }
}
