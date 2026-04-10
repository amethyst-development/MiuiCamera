package com.xiaomi.camera.imagecodec;

import android.graphics.Rect;
import android.media.Image;
import android.util.Size;
import com.xiaomi.engine.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class MiImage {
    private static final String TAG = "MiImage";
    private Rect mCropRect;
    private int mFormat;
    private int mHeight;
    private Plane[] mPlanes;
    private long mTimeStamp;
    private int mWidth;

    public class Plane {
        private ByteBuffer mBuffer;
        private final int mPixelStride;
        private final int mRowStride;

        public Plane(int i10, int i11, ByteBuffer byteBuffer) {
            this.mRowStride = i10;
            this.mPixelStride = i11;
            this.mBuffer = byteBuffer;
            byteBuffer.order(ByteOrder.nativeOrder());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBuffer() {
            if (this.mBuffer == null) {
                return;
            }
            this.mBuffer = null;
        }

        public ByteBuffer getBuffer() {
            return this.mBuffer;
        }

        public int getPixelStride() {
            return this.mPixelStride;
        }

        public int getRowStride() {
            return this.mRowStride;
        }
    }

    public MiImage(Image image) {
        this.mWidth = -1;
        this.mHeight = -1;
        this.mFormat = -1;
        this.mFormat = image.getFormat();
        this.mWidth = image.getWidth();
        this.mHeight = image.getHeight();
        this.mCropRect = image.getCropRect();
        this.mTimeStamp = image.getTimestamp();
        Image.Plane[] planes = image.getPlanes();
        int length = planes.length;
        this.mPlanes = new Plane[length];
        for (int i10 = 0; i10 < length; i10++) {
            this.mPlanes[i10] = new Plane(planes[i10].getPixelStride() * getEffectivePlaneSizeForImage(i10).getWidth(), planes[i10].getPixelStride(), ByteBuffer.allocate(planes[i10].getBuffer().limit()));
        }
        fromImage(image);
    }

    private void fromImage(Image image) {
        long j10;
        Plane[] planeArr;
        Size size;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Image.Plane[] planes = image.getPlanes();
        Plane[] planes2 = getPlanes();
        int i10 = 0;
        while (i10 < planes2.length) {
            int rowStride = planes[i10].getRowStride();
            int rowStride2 = planes2[i10].getRowStride();
            ByteBuffer buffer = planes[i10].getBuffer();
            ByteBuffer buffer2 = planes2[i10].getBuffer();
            if (planes[i10].getPixelStride() != planes2[i10].getPixelStride()) {
                throw new IllegalArgumentException("source plane image pixel stride " + planes[i10].getPixelStride() + " must be same as destination image pixel stride " + planes2[i10].getPixelStride());
            }
            int iPosition = buffer.position();
            buffer.rewind();
            buffer2.rewind();
            if (rowStride == rowStride2) {
                buffer2.put(buffer);
                j10 = jCurrentTimeMillis;
            } else {
                int iPosition2 = buffer.position();
                int iPosition3 = buffer2.position();
                Size effectivePlaneSizeForImage = getEffectivePlaneSizeForImage(i10);
                int width = effectivePlaneSizeForImage.getWidth() * planes[i10].getPixelStride();
                byte[] bArr = new byte[width];
                j10 = jCurrentTimeMillis;
                int i11 = 0;
                while (i11 < effectivePlaneSizeForImage.getHeight()) {
                    buffer.position(iPosition2);
                    buffer2.position(iPosition3);
                    if (i11 == effectivePlaneSizeForImage.getHeight() - 1) {
                        int iRemaining = buffer.remaining();
                        if (width > iRemaining) {
                            String str = TAG;
                            Locale locale = Locale.ENGLISH;
                            size = effectivePlaneSizeForImage;
                            planeArr = planes2;
                            Log.d(str, "srcPlane[" + i10 + "].remain=" + iRemaining);
                            width = iRemaining;
                        } else {
                            planeArr = planes2;
                            size = effectivePlaneSizeForImage;
                        }
                        int iRemaining2 = buffer2.remaining();
                        if (width > iRemaining2) {
                            String str2 = TAG;
                            Locale locale2 = Locale.ENGLISH;
                            Log.d(str2, "dstPlane[" + i10 + "].remain=" + iRemaining2);
                            width = iRemaining2;
                        }
                    } else {
                        planeArr = planes2;
                        size = effectivePlaneSizeForImage;
                    }
                    buffer.get(bArr, 0, width);
                    buffer2.put(bArr, 0, width);
                    iPosition2 += rowStride;
                    iPosition3 += rowStride2;
                    i11++;
                    effectivePlaneSizeForImage = size;
                    planes2 = planeArr;
                }
            }
            Plane[] planeArr2 = planes2;
            buffer.position(iPosition);
            buffer2.rewind();
            i10++;
            jCurrentTimeMillis = j10;
            planes2 = planeArr2;
        }
        long j11 = jCurrentTimeMillis;
        Log.d(TAG, "fromImage: cost=" + (System.currentTimeMillis() - j11));
    }

    private Size getEffectivePlaneSizeForImage(int i10) {
        int format = getFormat();
        if (format != 1 && format != 2 && format != 3 && format != 4) {
            if (format == 16) {
                return i10 == 0 ? new Size(getWidth(), getHeight()) : new Size(getWidth(), getHeight() / 2);
            }
            if (format != 17) {
                if (format != 20 && format != 32 && format != 256) {
                    if (format != 842094169) {
                        if (format == 34) {
                            return new Size(0, 0);
                        }
                        if (format != 35) {
                            if (format != 37 && format != 38) {
                                throw new UnsupportedOperationException(String.format("Invalid image format %d", Integer.valueOf(getFormat())));
                            }
                        }
                    }
                }
            }
            return i10 == 0 ? new Size(getWidth(), getHeight()) : new Size(getWidth() / 2, getHeight() / 2);
        }
        return new Size(getWidth(), getHeight());
    }

    public void close() {
        if (this.mPlanes == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            Plane[] planeArr = this.mPlanes;
            if (i10 >= planeArr.length) {
                return;
            }
            Plane plane = planeArr[i10];
            if (plane != null) {
                plane.clearBuffer();
                this.mPlanes[i10] = null;
            }
            i10++;
        }
    }

    public int getFormat() {
        return this.mFormat;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public Plane[] getPlanes() {
        return this.mPlanes;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void toImage(Image image) {
        long j10;
        Image.Plane[] planeArr;
        Size size;
        if (getFormat() != image.getFormat()) {
            throw new IllegalArgumentException("src and dst images should have the same format");
        }
        Size size2 = new Size(getWidth(), getHeight());
        Size size3 = new Size(image.getWidth(), image.getHeight());
        if (!size2.equals(size3)) {
            throw new IllegalArgumentException("source image size " + size2 + " is different with destination image size " + size3);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Plane[] planes = getPlanes();
        Image.Plane[] planes2 = image.getPlanes();
        int length = planes.length - 1;
        while (length >= 0) {
            int rowStride = planes[length].getRowStride();
            int rowStride2 = planes2[length].getRowStride();
            ByteBuffer buffer = planes[length].getBuffer();
            ByteBuffer buffer2 = planes2[length].getBuffer();
            if (planes[length].getPixelStride() != planes2[length].getPixelStride()) {
                throw new IllegalArgumentException("source plane image pixel stride " + planes[length].getPixelStride() + " must be same as destination image pixel stride " + planes2[length].getPixelStride());
            }
            int iPosition = buffer.position();
            buffer.rewind();
            buffer2.rewind();
            if (rowStride == rowStride2) {
                buffer2.put(buffer);
                j10 = jCurrentTimeMillis;
            } else {
                int iPosition2 = buffer.position();
                int iPosition3 = buffer2.position();
                Size effectivePlaneSizeForImage = getEffectivePlaneSizeForImage(length);
                int pixelStride = planes[length].getPixelStride() * effectivePlaneSizeForImage.getWidth();
                byte[] bArr = new byte[pixelStride];
                j10 = jCurrentTimeMillis;
                int i10 = pixelStride;
                int i11 = 0;
                int i12 = iPosition3;
                int i13 = iPosition2;
                while (i11 < effectivePlaneSizeForImage.getHeight()) {
                    buffer.position(i13);
                    buffer2.position(i12);
                    if (i11 == effectivePlaneSizeForImage.getHeight() - 1) {
                        int iRemaining = buffer.remaining();
                        if (i10 > iRemaining) {
                            String str = TAG;
                            Locale locale = Locale.ENGLISH;
                            size = effectivePlaneSizeForImage;
                            planeArr = planes2;
                            Log.d(str, "srcPlane[" + length + "].remain=" + iRemaining);
                            i10 = iRemaining;
                        } else {
                            planeArr = planes2;
                            size = effectivePlaneSizeForImage;
                        }
                        int iRemaining2 = buffer2.remaining();
                        if (i10 > iRemaining2) {
                            String str2 = TAG;
                            Locale locale2 = Locale.ENGLISH;
                            Log.d(str2, "dstPlane[" + length + "].remain=" + iRemaining2);
                            i10 = iRemaining2;
                        }
                    } else {
                        planeArr = planes2;
                        size = effectivePlaneSizeForImage;
                    }
                    buffer.get(bArr, 0, i10);
                    buffer2.put(bArr, 0, i10);
                    i13 += rowStride;
                    i12 += rowStride2;
                    i11++;
                    effectivePlaneSizeForImage = size;
                    planes2 = planeArr;
                }
            }
            Image.Plane[] planeArr2 = planes2;
            buffer.position(iPosition);
            buffer2.rewind();
            length--;
            jCurrentTimeMillis = j10;
            planes2 = planeArr2;
        }
        long j11 = jCurrentTimeMillis;
        Log.d(TAG, "toImage: cost=" + (System.currentTimeMillis() - j11));
    }
}
