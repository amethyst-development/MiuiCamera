package h6;

import A.C0542c0;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: h6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2688a {
    public static byte[] a(Image image) {
        int iE;
        int format = image.getFormat();
        if (format != 17 && format != 35 && format != 842094169) {
            throw new UnsupportedOperationException("can't convert Image to byte array, format " + image.getFormat());
        }
        Rect cropRect = image.getCropRect();
        int format2 = image.getFormat();
        int iWidth = cropRect.width();
        int iHeight = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        int i10 = iWidth * iHeight;
        byte[] bArr = new byte[(ImageFormat.getBitsPerPixel(format2) * i10) / 8];
        int i11 = 0;
        byte[] bArr2 = new byte[planes[0].getRowStride()];
        int i12 = 1;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1;
        while (i13 < planes.length) {
            if (i13 != 0) {
                if (i13 == i12) {
                    i14 = i10 + 1;
                } else if (i13 == 2) {
                    i14 = i10;
                }
                i15 = 2;
            } else {
                i14 = i11;
                i15 = i12;
            }
            ByteBuffer buffer = planes[i13].getBuffer();
            int rowStride = planes[i13].getRowStride();
            int pixelStride = planes[i13].getPixelStride();
            int i16 = i13 == 0 ? i11 : i12;
            int i17 = iWidth >> i16;
            int i18 = iHeight >> i16;
            int i19 = iWidth;
            int i20 = iHeight;
            buffer.position(((cropRect.left >> i16) * pixelStride) + ((cropRect.top >> i16) * rowStride));
            for (int i21 = 0; i21 < i18; i21++) {
                if (pixelStride == 1 && i15 == 1) {
                    buffer.get(bArr, i14, i17);
                    i14 += i17;
                    iE = i17;
                } else {
                    iE = C0542c0.e(i17, 1, pixelStride, 1);
                    buffer.get(bArr2, 0, iE);
                    for (int i22 = 0; i22 < i17; i22++) {
                        bArr[i14] = bArr2[i22 * pixelStride];
                        i14 += i15;
                    }
                }
                if (i21 < i18 - 1) {
                    buffer.position((buffer.position() + rowStride) - iE);
                }
            }
            i13++;
            iWidth = i19;
            iHeight = i20;
            i11 = 0;
            i12 = 1;
        }
        return bArr;
    }
}
