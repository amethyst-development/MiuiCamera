package org.apache.poi.xssf.util;

import A3.H2;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.poi.ss.formula.ptg.DeletedRef3DPtg;

/* JADX INFO: loaded from: classes7.dex */
public class EvilUnclosedBRFixingInputStream extends InputStream {
    private static byte[] detect = {DeletedRef3DPtg.sid, 98, 114, 62};
    private InputStream source;
    private byte[] spare;

    public EvilUnclosedBRFixingInputStream(InputStream inputStream) {
        this.source = inputStream;
    }

    private void addToSpare(byte[] bArr, int i10, int i11, boolean z4) {
        byte[] bArr2 = this.spare;
        if (bArr2 == null) {
            byte[] bArr3 = new byte[i11];
            this.spare = bArr3;
            System.arraycopy(bArr, i10, bArr3, 0, i11);
            return;
        }
        byte[] bArr4 = new byte[bArr2.length + i11];
        if (z4) {
            System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
            System.arraycopy(bArr, i10, bArr4, this.spare.length, i11);
        } else {
            System.arraycopy(bArr, i10, bArr4, 0, i11);
            byte[] bArr5 = this.spare;
            System.arraycopy(bArr5, 0, bArr4, i11, bArr5.length);
        }
        this.spare = bArr4;
    }

    private int fixUp(byte[] bArr, int i10, int i11) {
        int i12;
        int i13 = 0;
        while (true) {
            if (i13 >= detect.length - 1) {
                break;
            }
            int i14 = ((i10 + i11) - 1) - i13;
            if (i14 >= 0) {
                boolean z4 = true;
                for (int i15 = 0; i15 <= i13 && z4; i15++) {
                    if (bArr[i14 + i15] != detect[i15]) {
                        z4 = false;
                    }
                }
                if (z4) {
                    addToSpare(bArr, i14, i13 + 1, true);
                    i11 = (i11 - 1) - i13;
                    break;
                }
            }
            i13++;
        }
        ArrayList arrayList = new ArrayList();
        int i16 = i10;
        while (true) {
            i12 = i10 + i11;
            if (i16 > i12 - detect.length) {
                break;
            }
            int i17 = 0;
            boolean z7 = true;
            while (true) {
                byte[] bArr2 = detect;
                if (i17 >= bArr2.length || !z7) {
                    break;
                }
                if (bArr[i16 + i17] != bArr2[i17]) {
                    z7 = false;
                }
                i17++;
            }
            if (z7) {
                arrayList.add(Integer.valueOf(i16));
            }
            i16++;
        }
        if (arrayList.size() == 0) {
            return i11;
        }
        int size = arrayList.size() + i12;
        int length = size - bArr.length;
        if (length > 0) {
            Iterator it = arrayList.iterator();
            int i18 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int iIntValue = ((Integer) it.next()).intValue();
                if (iIntValue > H2.a(i12, detect.length, length, i18)) {
                    length = H2.a(size, iIntValue, 1, i18);
                    break;
                }
                i18++;
            }
            addToSpare(bArr, i12 - length, length, false);
            i11 -= length;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            int iIntValue2 = ((Integer) arrayList.get(size2)).intValue();
            if (iIntValue2 < i11 + i10 && iIntValue2 <= i11 - 3) {
                int i19 = (i11 - iIntValue2) - 3;
                byte[] bArr3 = new byte[i19];
                int i20 = iIntValue2 + 3;
                System.arraycopy(bArr, i20, bArr3, 0, i19);
                bArr[i20] = 47;
                System.arraycopy(bArr3, 0, bArr, iIntValue2 + 4, i19);
                i11++;
            }
        }
        return i11;
    }

    private int readFromSpare(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.spare;
        if (bArr2 == null) {
            return 0;
        }
        if (i11 == 0) {
            throw new IllegalArgumentException("Asked to read 0 bytes");
        }
        if (bArr2.length <= i11) {
            System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
            int length = this.spare.length;
            this.spare = null;
            return length;
        }
        int length2 = bArr2.length - i11;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr, i10, i11);
        System.arraycopy(this.spare, i11, bArr3, 0, length2);
        this.spare = bArr3;
        return i11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.source.read();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int fromSpare = readFromSpare(bArr, i10, i11);
        int i12 = this.source.read(bArr, i10 + fromSpare, i11 - fromSpare);
        if (i12 != -1 && i12 != 0) {
            fromSpare += i12;
        }
        return fromSpare > 0 ? fixUp(bArr, i10, fromSpare) : fromSpare;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
