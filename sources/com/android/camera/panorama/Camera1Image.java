package com.android.camera.panorama;

/* JADX INFO: loaded from: classes2.dex */
public class Camera1Image extends CaptureImage {
    private final int mHeight;
    private final int mWidth;

    public Camera1Image(byte[] bArr, int i10, int i11) {
        super(bArr);
        this.mWidth = i10;
        this.mHeight = i11;
    }

    @Override // com.android.camera.panorama.CaptureImage
    public int getHeight() {
        return this.mHeight;
    }

    @Override // com.android.camera.panorama.CaptureImage
    public String getImageFormat() {
        return PanoramaGP3ImageFormat.YVU420_SEMIPLANAR;
    }

    @Override // com.android.camera.panorama.CaptureImage
    public int getWidth() {
        return this.mWidth;
    }
}
