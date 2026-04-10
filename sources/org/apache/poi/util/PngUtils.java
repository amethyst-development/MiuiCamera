package org.apache.poi.util;

import com.google.common.base.Ascii;
import org.apache.poi.hslf.model.PPFont;

/* JADX INFO: loaded from: classes7.dex */
public final class PngUtils {
    private static final byte[] PNG_FILE_HEADER = {-119, PPFont.FF_DECORATIVE, 78, 71, 13, 10, Ascii.SUB, 10};

    private PngUtils() {
    }

    public static boolean matchesPngHeader(byte[] bArr, int i10) {
        if (bArr == null || bArr.length - i10 < PNG_FILE_HEADER.length) {
            return false;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr2 = PNG_FILE_HEADER;
            if (i11 >= bArr2.length) {
                return true;
            }
            if (bArr2[i11] != bArr[i11 + i10]) {
                return false;
            }
            i11++;
        }
    }
}
