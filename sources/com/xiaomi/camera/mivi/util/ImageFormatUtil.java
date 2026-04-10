package com.xiaomi.camera.mivi.util;

import A.B2;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public class ImageFormatUtil {
    private static final int HAL_PIXEL_FORMAT_BLOB = 33;
    private static final int HAL_PIXEL_FORMAT_IMPLEMENTATION_DEFINED = 34;
    private static final int HAL_PIXEL_FORMAT_RAW10 = 37;
    private static final int HAL_PIXEL_FORMAT_RAW12 = 38;
    private static final int HAL_PIXEL_FORMAT_RAW16 = 32;
    private static final int HAL_PIXEL_FORMAT_RAW_OPAQUE = 36;
    private static final int HAL_PIXEL_FORMAT_Y16 = 540422489;
    private static final int HAL_PIXEL_FORMAT_YCbCr_420_888 = 35;
    private static final String TAG = "ImageFormatUtil";

    @JacocoForceIgnore
    private ImageFormatUtil() {
    }

    public static int getOptResultType(int i10, int i11) {
        if (i10 != 17 && i10 != 35 && i10 != 256) {
            return i10 != HAL_PIXEL_FORMAT_Y16 ? 0 : 2;
        }
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            return 1;
        }
        Log.d(TAG, B2.e(i11, i10, "optResultType: please check the mock camera callback data in HAL, index ", ", format "), new Object[0]);
        throw new IllegalArgumentException("Wrong mock camera callback image in MIHAL");
    }

    public static int imageFormatToPublic(int i10) {
        if (i10 != 33) {
            return i10;
        }
        return 256;
    }
}
