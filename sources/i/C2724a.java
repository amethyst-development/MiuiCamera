package i;

import okio.Utf8;
import org.apache.poi.hslf.model.PPFont;
import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.ss.formula.ptg.AreaErrPtg;

/* JADX INFO: renamed from: i.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2724a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f22514a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, PPFont.FF_DECORATIVE, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, PPFont.FF_MODERN, 49, 50, 51, 52, 53, 54, 55, PaletteRecord.STANDARD_PALETTE_SIZE, 57, AreaErrPtg.sid, 47};
    public static final byte[] b = new byte[255];

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 255; i11++) {
            b[i11] = -1;
        }
        while (true) {
            byte[] bArr = f22514a;
            if (i10 >= bArr.length) {
                byte[] bArr2 = b;
                bArr2[9] = -2;
                bArr2[10] = -2;
                bArr2[13] = -2;
                bArr2[32] = -2;
                bArr2[61] = -3;
                return;
            }
            b[bArr[i10]] = (byte) i10;
            i10++;
        }
    }

    public static final byte[] a(byte[] bArr) throws IllegalArgumentException {
        int i10 = 0;
        int i11 = 0;
        for (byte b4 : bArr) {
            byte b10 = b[b4];
            if (b10 >= 0) {
                bArr[i11] = b10;
                i11++;
            } else if (b10 == -1) {
                throw new IllegalArgumentException("Invalid base 64 string");
            }
        }
        while (i11 > 0 && bArr[i11 - 1] == -3) {
            i11--;
        }
        int i12 = (i11 * 3) / 4;
        byte[] bArr2 = new byte[i12];
        int i13 = 0;
        while (i10 < i12 - 2) {
            int i14 = i13 + 1;
            bArr2[i10] = (byte) (((bArr[i13] << 2) & 255) | ((bArr[i14] >>> 4) & 3));
            int i15 = i13 + 2;
            bArr2[i10 + 1] = (byte) (((bArr[i14] << 4) & 255) | ((bArr[i15] >>> 2) & 15));
            bArr2[i10 + 2] = (byte) (((bArr[i15] << 6) & 255) | (bArr[i13 + 3] & Utf8.REPLACEMENT_BYTE));
            i13 += 4;
            i10 += 3;
        }
        if (i10 < i12) {
            bArr2[i10] = (byte) (((bArr[i13] << 2) & 255) | ((bArr[i13 + 1] >>> 4) & 3));
        }
        int i16 = i10 + 1;
        if (i16 < i12) {
            bArr2[i16] = (byte) (((bArr[i13 + 2] >>> 2) & 15) | ((bArr[i13 + 1] << 4) & 255));
        }
        return bArr2;
    }
}
