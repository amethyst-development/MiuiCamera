package com.android.camera.panorama;

import android.media.Image;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AttachHelper {
    private boolean isNativeBuffer;
    protected CaptureImage srcImage;
    protected final ByteBuffer[] byteBuffer = new ByteBuffer[3];
    protected final int[] rowStride = new int[3];
    protected final int[] pixelStride = new int[3];

    private static ByteBuffer createBuffer(byte[] bArr, int i10, int i11) {
        ByteBuffer byteBufferAllocateBuffer = NativeMemoryAllocator.allocateBuffer(i11);
        byteBufferAllocateBuffer.put(bArr, i10, i11);
        byteBufferAllocateBuffer.clear();
        return byteBufferAllocateBuffer;
    }

    private void setPlane(Image.Plane plane, int i10) {
        if (plane == null) {
            throw new IllegalStateException("image already closed!");
        }
        this.byteBuffer[i10] = plane.getBuffer();
        this.rowStride[i10] = plane.getRowStride();
        this.pixelStride[i10] = plane.getPixelStride();
    }

    public boolean attach(CaptureImage captureImage) {
        Image image = captureImage.image();
        if (image != null) {
            Image.Plane[] planes = image.getPlanes();
            setPlane(planes[0], 0);
            setPlane(planes[1], 1);
            setPlane(planes[2], 2);
        } else {
            int width = captureImage.getWidth();
            int height = captureImage.getHeight();
            byte[] bArrRaw = captureImage.raw();
            int i10 = height * width;
            this.byteBuffer[0] = createBuffer(bArrRaw, 0, i10);
            int i11 = i10 / 2;
            this.byteBuffer[1] = createBuffer(bArrRaw, i10 + 1, i11 - 1);
            this.byteBuffer[2] = createBuffer(bArrRaw, i10, i11);
            int[] iArr = this.rowStride;
            iArr[0] = width;
            iArr[1] = width;
            iArr[2] = width;
            int[] iArr2 = this.pixelStride;
            iArr2[0] = 1;
            iArr2[1] = 2;
            iArr2[2] = 2;
            this.isNativeBuffer = true;
        }
        this.srcImage = captureImage;
        return handleAttachImage();
    }

    public void closeSrc() {
        this.srcImage.close();
        if (this.isNativeBuffer) {
            NativeMemoryAllocator.freeBuffer(this.byteBuffer[0]);
            NativeMemoryAllocator.freeBuffer(this.byteBuffer[1]);
            NativeMemoryAllocator.freeBuffer(this.byteBuffer[2]);
            ByteBuffer[] byteBufferArr = this.byteBuffer;
            byteBufferArr[0] = null;
            byteBufferArr[1] = null;
            byteBufferArr[2] = null;
            this.isNativeBuffer = false;
        }
    }

    public abstract boolean handleAttachImage();
}
