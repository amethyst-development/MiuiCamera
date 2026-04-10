package org.apache.poi.util;

/* JADX INFO: loaded from: classes7.dex */
public class BitField {
    private final int _mask;
    private final int _shift_count;

    public BitField(int i10) {
        this._mask = i10;
        int i11 = 0;
        if (i10 != 0) {
            while ((i10 & 1) == 0) {
                i11++;
                i10 >>= 1;
            }
        }
        this._shift_count = i11;
    }

    public int clear(int i10) {
        return (~this._mask) & i10;
    }

    public byte clearByte(byte b) {
        return (byte) clear(b);
    }

    public short clearShort(short s9) {
        return (short) clear(s9);
    }

    public int getRawValue(int i10) {
        return this._mask & i10;
    }

    public short getShortRawValue(short s9) {
        return (short) getRawValue(s9);
    }

    public short getShortValue(short s9) {
        return (short) getValue(s9);
    }

    public int getValue(int i10) {
        return getRawValue(i10) >>> this._shift_count;
    }

    public boolean isAllSet(int i10) {
        int i11 = this._mask;
        return (i10 & i11) == i11;
    }

    public boolean isSet(int i10) {
        return (this._mask & i10) != 0;
    }

    public int set(int i10) {
        return this._mask | i10;
    }

    public int setBoolean(int i10, boolean z4) {
        return z4 ? set(i10) : clear(i10);
    }

    public byte setByte(byte b) {
        return (byte) set(b);
    }

    public byte setByteBoolean(byte b, boolean z4) {
        return z4 ? setByte(b) : clearByte(b);
    }

    public short setShort(short s9) {
        return (short) set(s9);
    }

    public short setShortBoolean(short s9, boolean z4) {
        return z4 ? setShort(s9) : clearShort(s9);
    }

    public short setShortValue(short s9, short s10) {
        return (short) setValue(s9, s10);
    }

    public int setValue(int i10, int i11) {
        int i12 = this._mask;
        return ((i11 << this._shift_count) & i12) | (i10 & (~i12));
    }
}
