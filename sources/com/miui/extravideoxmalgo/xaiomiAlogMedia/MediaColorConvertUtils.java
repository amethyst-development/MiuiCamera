package com.miui.extravideoxmalgo.xaiomiAlogMedia;

/* JADX INFO: loaded from: classes4.dex */
public class MediaColorConvertUtils {
    public static void convertDecodeColorToEncode(byte[] bArr, byte[] bArr2, MediaParamsHolder mediaParamsHolder, int i10) {
        if (i10 != 19) {
            ColorConverterJNI.convertYuv420spToYvu420sp(mediaParamsHolder.videoWidth, mediaParamsHolder.videoHeight, bArr, bArr2, mediaParamsHolder.intervalPaddingSize, mediaParamsHolder.topPaddingSize, mediaParamsHolder.leftPaddingSize, mediaParamsHolder.stride, false);
        } else {
            ColorConverterJNI.convertYuv420pToYvu420sp(mediaParamsHolder.videoWidth, mediaParamsHolder.videoHeight, bArr, bArr2);
        }
    }

    public static void toggleYUV(byte[] bArr, int i10, int i11) {
        for (int i12 = i10 * i11; i12 < bArr.length; i12 += 2) {
            byte b = bArr[i12];
            int i13 = i12 + 1;
            bArr[i12] = bArr[i13];
            bArr[i13] = b;
        }
    }
}
