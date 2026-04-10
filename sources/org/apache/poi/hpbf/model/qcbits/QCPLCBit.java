package org.apache.poi.hpbf.model.qcbits;

import A.C0542c0;
import A.C0644w3;
import K2.j;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class QCPLCBit extends QCBit {
    protected int numberOfPLCs;
    protected long[] plcValA;
    protected long[] plcValB;
    protected int[] preData;
    protected int typeOfPLCS;

    public static class Type0 extends QCPLCBit {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Type0(String str, String str2, byte[] bArr) {
            super(str, str2, bArr);
            int[] iArr = new int[4];
            this.preData = iArr;
            iArr[0] = LittleEndian.getUShort(bArr, 8);
            this.preData[1] = LittleEndian.getUShort(bArr, 10);
            this.preData[2] = LittleEndian.getUShort(bArr, 12);
            this.preData[3] = LittleEndian.getUShort(bArr, 14);
            for (int i10 = 0; i10 < this.numberOfPLCs; i10++) {
                int i11 = i10 * 4;
                this.plcValA[i10] = LittleEndian.getUShort(bArr, i11 + 16);
                this.plcValB[i10] = LittleEndian.getUShort(bArr, i11 + 18);
            }
        }
    }

    public static class Type12 extends QCPLCBit {
        private static final int oneStartsAt = 76;
        private static final int threePlusIncrement = 22;
        private static final int twoStartsAt = 104;
        private String[] hyperlinks;

        public int getAllTextEndAt() {
            return this.preData[this.numberOfPLCs + 1];
        }

        public String getHyperlink(int i10) {
            return this.hyperlinks[i10];
        }

        public int getNumberOfHyperlinks() {
            return this.hyperlinks.length;
        }

        public int getTextStartAt(int i10) {
            return this.preData[i10 + 1];
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Type12(String str, String str2, byte[] bArr) {
            super(str, str2, bArr);
            int iE = 52;
            if (bArr.length == 52) {
                this.hyperlinks = new String[0];
            } else {
                this.hyperlinks = new String[this.numberOfPLCs];
            }
            this.preData = new int[this.numberOfPLCs + 2];
            int i10 = 0;
            while (true) {
                int[] iArr = this.preData;
                if (i10 >= iArr.length) {
                    break;
                }
                iArr[i10] = (int) LittleEndian.getUInt(bArr, (i10 * 4) + 8);
                i10++;
            }
            int i11 = this.numberOfPLCs;
            int i12 = (i11 * 4) + 16;
            if (i11 == 1 && this.hyperlinks.length == 1) {
                iE = 76;
            } else if (i11 >= 2) {
                iE = C0542c0.e(i11, 2, 22, 104);
            }
            this.plcValA = new long[(iE - i12) / 2];
            this.plcValB = new long[0];
            int i13 = 0;
            while (true) {
                long[] jArr = this.plcValA;
                if (i13 >= jArr.length) {
                    break;
                }
                jArr[i13] = LittleEndian.getUShort(bArr, (i13 * 2) + i12);
                i13++;
            }
            for (int i14 = 0; i14 < this.hyperlinks.length; i14++) {
                int uShort = LittleEndian.getUShort(bArr, iE);
                int i15 = iE + 2;
                if (LittleEndian.getUShort(bArr, i15) == 0) {
                    this.hyperlinks[i14] = "";
                    iE += uShort;
                } else {
                    this.hyperlinks[i14] = StringUtil.getFromUnicodeLE(bArr, i15, uShort);
                    iE = j.c(uShort, 2, 2, iE);
                }
            }
        }
    }

    public static class Type4 extends QCPLCBit {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Type4(String str, String str2, byte[] bArr) {
            super(str, str2, bArr);
            int[] iArr = new int[4];
            this.preData = iArr;
            iArr[0] = LittleEndian.getUShort(bArr, 8);
            this.preData[1] = LittleEndian.getUShort(bArr, 10);
            this.preData[2] = LittleEndian.getUShort(bArr, 12);
            this.preData[3] = LittleEndian.getUShort(bArr, 14);
            for (int i10 = 0; i10 < this.numberOfPLCs; i10++) {
                int i11 = i10 * 8;
                this.plcValA[i10] = LittleEndian.getUInt(bArr, i11 + 16);
                this.plcValB[i10] = LittleEndian.getUInt(bArr, i11 + 20);
            }
        }
    }

    public static class Type8 extends QCPLCBit {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Type8(String str, String str2, byte[] bArr) {
            super(str, str2, bArr);
            int[] iArr = new int[7];
            this.preData = iArr;
            iArr[0] = LittleEndian.getUShort(bArr, 8);
            this.preData[1] = LittleEndian.getUShort(bArr, 10);
            this.preData[2] = LittleEndian.getUShort(bArr, 12);
            this.preData[3] = LittleEndian.getUShort(bArr, 14);
            this.preData[4] = LittleEndian.getUShort(bArr, 16);
            this.preData[5] = LittleEndian.getUShort(bArr, 18);
            this.preData[6] = LittleEndian.getUShort(bArr, 20);
            for (int i10 = 0; i10 < this.numberOfPLCs; i10++) {
                int i11 = i10 * 8;
                this.plcValA[i10] = LittleEndian.getUInt(bArr, i11 + 22);
                this.plcValB[i10] = LittleEndian.getUInt(bArr, i11 + 26);
            }
        }
    }

    public static QCPLCBit createQCPLCBit(String str, String str2, byte[] bArr) {
        int uInt = (int) LittleEndian.getUInt(bArr, 4);
        if (uInt == 0) {
            return new Type0(str, str2, bArr);
        }
        if (uInt == 4) {
            return new Type4(str, str2, bArr);
        }
        if (uInt == 8) {
            return new Type8(str, str2, bArr);
        }
        if (uInt == 12) {
            return new Type12(str, str2, bArr);
        }
        throw new IllegalArgumentException(C0644w3.i("Sorry, I don't know how to deal with PLCs of type ", uInt));
    }

    public int getNumberOfPLCs() {
        return this.numberOfPLCs;
    }

    public long[] getPlcValA() {
        return this.plcValA;
    }

    public long[] getPlcValB() {
        return this.plcValB;
    }

    public int[] getPreData() {
        return this.preData;
    }

    public int getTypeOfPLCS() {
        return this.typeOfPLCS;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private QCPLCBit(String str, String str2, byte[] bArr) {
        super(str, str2, bArr);
        this.numberOfPLCs = (int) LittleEndian.getUInt(bArr, 0);
        this.typeOfPLCS = (int) LittleEndian.getUInt(bArr, 4);
        int i10 = this.numberOfPLCs;
        this.plcValA = new long[i10];
        this.plcValB = new long[i10];
    }
}
