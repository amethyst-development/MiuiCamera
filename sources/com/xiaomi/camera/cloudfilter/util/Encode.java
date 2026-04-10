package com.xiaomi.camera.cloudfilter.util;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;

/* JADX INFO: loaded from: classes4.dex */
public class Encode {
    private static final String[] HEXDIGITS = {SessionDescription.SUPPORTED_SDP_VERSION, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", "a", "b", "c", "d", "e", "f"};

    private Encode() {
    }

    public static String byteArrayToHexString(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            String[] strArr = HEXDIGITS;
            sb2.append(strArr[(bArr[i10] >>> 4) & 15]);
            sb2.append(strArr[bArr[i10] & 15]);
        }
        return sb2.toString();
    }
}
