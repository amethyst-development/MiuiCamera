package com.xiaomi.camera.mivi.mtk;

import A.O;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.util.SparseArray;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public class OfflineImageData {
    private static final String TAG = "OfflineImageData";
    private boolean isPortrait;
    private Image mDepthImage;
    private long mFrameNumber;
    private String mImageName;
    private SparseArray<Image> mImages = new SparseArray<>();
    private Image mMainImage;
    private Image mRawImage;
    private TotalCaptureResult mResult;
    private Image mSubImage;
    private long mTimestamp;
    private Image mTuningImage;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public OfflineImageData(TotalCaptureResult totalCaptureResult, long j10) {
        this.mResult = totalCaptureResult;
        this.mTimestamp = j10;
    }

    public Image getDepthImage() {
        return this.mDepthImage;
    }

    public long getFrameNumber() {
        return this.mFrameNumber;
    }

    public String getImageName() {
        return this.mImageName;
    }

    public Image getMainImage() {
        return this.mMainImage;
    }

    public Image getRawImage() {
        return this.mRawImage;
    }

    public SparseArray<Image> getReProcessImages() {
        return this.mImages;
    }

    public Image getSubImage() {
        return this.mSubImage;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public Image getTuningImage() {
        return this.mTuningImage;
    }

    public boolean isDataReady(boolean z4) {
        Log.d(TAG, "isDataReady(): mResult: " + this.mResult + " mMainImage: " + this.mMainImage + " mSubImage: " + this.mSubImage + " mDepthImage: " + this.mDepthImage + " mTuningImage: " + this.mTuningImage + " mRawImage: " + this.mRawImage, new Object[0]);
        boolean z7 = true;
        if (!z4 ? this.mResult == null || this.mMainImage == null || this.mTuningImage == null : this.mResult == null || this.mMainImage == null || this.mSubImage == null || this.mDepthImage == null || this.mTuningImage == null) {
            z7 = false;
        }
        Log.d(TAG, O.b("isDataReady(): ", z7), new Object[0]);
        return z7;
    }

    public boolean isPortrait() {
        return this.isPortrait;
    }

    public void setFrameNumber(long j10) {
        this.mFrameNumber = j10;
    }

    public void setImage(Image image, int i10) {
        if (i10 == 0) {
            this.mMainImage = image;
            this.mImages.append(i10, image);
            return;
        }
        if (i10 == 5) {
            this.mTuningImage = image;
            return;
        }
        if (i10 == 4) {
            this.mSubImage = image;
            this.mImages.append(i10, image);
        } else if (i10 == 2) {
            this.mDepthImage = image;
        } else if (i10 == 3) {
            this.mRawImage = image;
        }
    }

    public void setImageName(String str) {
        this.mImageName = str;
    }

    public void setPortrait(boolean z4) {
        this.isPortrait = z4;
    }

    public void setResult(TotalCaptureResult totalCaptureResult) {
        this.mResult = totalCaptureResult;
    }

    public void setTimestamp(long j10) {
        this.mTimestamp = j10;
    }

    public OfflineImageData(Image image, int i10, long j10) {
        this.mTimestamp = j10;
        setImage(image, i10);
    }

    public OfflineImageData(long j10, String str, long j11) {
        this.mTimestamp = j10;
        this.mImageName = str;
        this.mFrameNumber = j11;
    }
}
