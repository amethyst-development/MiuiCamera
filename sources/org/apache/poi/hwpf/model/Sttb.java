package org.apache.poi.hwpf.model;

import org.apache.poi.util.ArrayUtil;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public class Sttb {
    private final int _cDataLength;
    private int _cbExtra;
    private String[] _data;
    private byte[][] _extraData;
    private final boolean _fExtend;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Sttb(byte[] bArr, int i10) {
        this(2, bArr, i10);
    }

    public void fillFields(byte[] bArr, int i10) {
        short s9 = LittleEndian.getShort(bArr, i10);
        int i11 = i10 + 2;
        if (s9 != -1) {
            throw new UnsupportedOperationException("Non-extended character Pascal strings are not supported right now. Please, contact POI developers for update.");
        }
        int uShort = this._cDataLength == 2 ? LittleEndian.getUShort(bArr, i11) : LittleEndian.getInt(bArr, i11);
        int i12 = i11 + this._cDataLength;
        this._cbExtra = LittleEndian.getUShort(bArr, i12);
        int i13 = i12 + 2;
        this._data = new String[uShort];
        this._extraData = new byte[uShort][];
        for (int i14 = 0; i14 < uShort; i14++) {
            short s10 = LittleEndian.getShort(bArr, i13);
            i13 += 2;
            if (s10 >= 0) {
                this._data[i14] = StringUtil.getFromUnicodeLE(bArr, i13, s10);
                int i15 = (s10 * 2) + i13;
                this._extraData[i14] = LittleEndian.getByteArray(bArr, i15, this._cbExtra);
                i13 = i15 + this._cbExtra;
            }
        }
    }

    public String[] getData() {
        return this._data;
    }

    public int getSize() {
        int length = this._cDataLength + 4;
        for (String str : this._data) {
            length = length + 2 + (str.length() * 2);
        }
        return this._extraData != null ? length + (this._cbExtra * this._data.length) : length;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] serialize() {
        byte[] bArr = new byte[getSize()];
        LittleEndian.putShort(bArr, 0, (short) -1);
        String[] strArr = this._data;
        int i10 = 6;
        if (strArr == null || strArr.length == 0) {
            if (this._cDataLength == 4) {
                LittleEndian.putInt(bArr, 2, 0);
                LittleEndian.putUShort(bArr, 6, this._cbExtra);
                return bArr;
            }
            LittleEndian.putUShort(bArr, 2, 0);
            LittleEndian.putUShort(bArr, 4, this._cbExtra);
            return bArr;
        }
        if (this._cDataLength == 4) {
            LittleEndian.putInt(bArr, 2, strArr.length);
            LittleEndian.putUShort(bArr, 6, this._cbExtra);
            i10 = 8;
        } else {
            LittleEndian.putUShort(bArr, 2, strArr.length);
            LittleEndian.putUShort(bArr, 4, this._cbExtra);
        }
        int i11 = 0;
        while (true) {
            String[] strArr2 = this._data;
            if (i11 >= strArr2.length) {
                return bArr;
            }
            String str = strArr2[i11];
            if (str == null) {
                bArr[i10] = -1;
                bArr[i10 + 1] = 0;
                i10 += 2;
            } else {
                LittleEndian.putUShort(bArr, i10, str.length());
                int i12 = i10 + 2;
                StringUtil.putUnicodeLE(str, bArr, i12);
                int length = (str.length() * 2) + i12;
                int i13 = this._cbExtra;
                if (i13 != 0) {
                    byte[] bArr2 = this._extraData[i11];
                    if (bArr2 != null && bArr2.length != 0) {
                        System.arraycopy(bArr2, 0, bArr, length, Math.min(bArr2.length, i13));
                    }
                    length += this._cbExtra;
                }
                i10 = length;
            }
            i11++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Sttb(int i10, byte[] bArr, int i11) {
        this._fExtend = true;
        this._cDataLength = i10;
        fillFields(bArr, i11);
    }

    public Sttb(int i10, String[] strArr) {
        this._fExtend = true;
        this._cDataLength = i10;
        this._data = (String[]) ArrayUtil.copyOf(strArr, new String[strArr.length]);
        this._cbExtra = 0;
        this._extraData = null;
    }

    public int serialize(byte[] bArr, int i10) {
        byte[] bArrSerialize = serialize();
        System.arraycopy(bArrSerialize, 0, bArr, i10, bArrSerialize.length);
        return bArrSerialize.length;
    }
}
