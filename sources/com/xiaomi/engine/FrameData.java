package com.xiaomi.engine;

import android.media.Image;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class FrameData {
    private static final String TAG = "FrameData";
    private Image mBufferImage;
    private Parcelable mCaptureRequestMetadataNative;
    private Parcelable mCaptureResultMetadataNative;
    private long mFrameNumber;
    private FrameStatusCallback mFrameStatusCallback;
    private int mImageFlag;
    private Parcelable mPhysicalResultMetadataNative;
    private int mSequenceId;

    public interface FrameStatusCallback {
        void onFrameImageClosed(Image image);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FrameData(int i10, int i11, long j10, Parcelable parcelable, Image image) {
        this.mImageFlag = i10;
        this.mSequenceId = i11;
        this.mFrameNumber = j10;
        this.mCaptureResultMetadataNative = parcelable;
        this.mBufferImage = image;
    }

    public Image getBufferImage() {
        return this.mBufferImage;
    }

    public Parcelable getCaptureRequestMetaDataNative() {
        return this.mCaptureRequestMetadataNative;
    }

    public Parcelable getCaptureResultMetaDataNative() {
        return this.mCaptureResultMetadataNative;
    }

    public FrameStatusCallback getFrameCallback() {
        return this.mFrameStatusCallback;
    }

    public long getFrameNumber() {
        return this.mFrameNumber;
    }

    public int getImageFlag() {
        return this.mImageFlag;
    }

    public Parcelable getPhysicalResultMetadata() {
        return this.mPhysicalResultMetadataNative;
    }

    public int getSequenceId() {
        return this.mSequenceId;
    }

    public void release() {
        if (this.mBufferImage != null) {
            Log.d(TAG, "release: close Image: " + this.mBufferImage);
            this.mBufferImage.close();
            FrameStatusCallback frameStatusCallback = this.mFrameStatusCallback;
            if (frameStatusCallback != null) {
                frameStatusCallback.onFrameImageClosed(this.mBufferImage);
            }
        }
    }

    public void setBufferImage(Image image) {
        this.mBufferImage = image;
    }

    public void setCaptureRequestMetaDataNative(Parcelable parcelable) {
        this.mCaptureRequestMetadataNative = parcelable;
    }

    public void setCaptureResultMetaDataNative(Parcelable parcelable) {
        this.mCaptureResultMetadataNative = parcelable;
    }

    public void setFrameCallback(FrameStatusCallback frameStatusCallback) {
        this.mFrameStatusCallback = frameStatusCallback;
    }

    public void setFrameNumber(long j10) {
        this.mFrameNumber = j10;
    }

    public void setImageFlag(int i10) {
        this.mImageFlag = i10;
    }

    public void setPhysicalResultMetadata(Parcelable parcelable) {
        this.mPhysicalResultMetadataNative = parcelable;
    }

    public void setSequenceId(int i10) {
        this.mSequenceId = i10;
    }

    public String toString() {
        return "FrameData{ mImageFlag=" + this.mImageFlag + ", mFrameNumber=" + this.mFrameNumber + ", mCaptureResultMetadataNative=" + this.mCaptureResultMetadataNative + ", mCaptureRequestMetadataNative=" + this.mCaptureRequestMetadataNative + ", mBufferImage=" + this.mBufferImage + '}';
    }

    public FrameData(int i10, int i11, long j10, Parcelable parcelable, Parcelable parcelable2, Image image) {
        this.mImageFlag = i10;
        this.mSequenceId = i11;
        this.mFrameNumber = j10;
        this.mCaptureResultMetadataNative = parcelable;
        this.mCaptureRequestMetadataNative = parcelable2;
        this.mBufferImage = image;
    }
}
