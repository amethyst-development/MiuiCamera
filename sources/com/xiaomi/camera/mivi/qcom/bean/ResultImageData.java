package com.xiaomi.camera.mivi.qcom.bean;

import A.C0644w3;
import A.N;
import P9.o;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.util.Size;
import android.util.SparseArray;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.camera.mivi.ImagePoolAdapter;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import d6.I;
import d6.K;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ResultImageData {
    public static final int LENS_FACING_FRONT_ID = 0;
    private static final String TAG = "ResultImageData";
    private TotalCaptureResult mCaptureResult;
    private int mClientId;
    private boolean mFacing;
    private long mFrameNumber;
    private int mImageCount;
    private final Image[] mImages;
    private String mMetadata;
    private Size mOutputSize;
    private o mParallelTaskData;
    private String mPictureName;
    private long mTimestamp;
    private int mType;

    public ResultImageData(RequestData requestData) {
        this.mType = 0;
        this.mClientId = 0;
        int size = requestData.getImages().size();
        this.mImageCount = size;
        this.mImages = new Image[size];
        setTimestamp(requestData.getTimestampUs());
        setFacing(isFrontCamera(requestData.getCameraId()));
        this.mFrameNumber = requestData.getFrameNumber();
        this.mMetadata = requestData.getMetadata();
        this.mPictureName = requestData.getImageName();
        this.mType = requestData.getType();
        this.mClientId = requestData.getClientId();
    }

    @JacocoIgnore(ignore = false, key = "!supportMIVI3OutputJpeg", type = 0)
    private void initOutputSize() {
        Size size;
        TotalCaptureResult totalCaptureResult = this.mCaptureResult;
        if (totalCaptureResult == null || (size = (Size) K.j(totalCaptureResult, I.f20770Y1, 47806)) == null) {
            size = null;
        } else {
            Log.d(TAG, C0644w3.j("initOutputSize(from meta): ", size), new Object[0]);
        }
        if (size == null && this.mImages[0] != null) {
            size = new Size(this.mImages[0].getWidth(), this.mImages[0].getHeight());
            Log.d(TAG, C0644w3.j("initOutputSize(from image): ", size), new Object[0]);
        }
        this.mOutputSize = size;
    }

    private boolean isFrontCamera(int i10) {
        SparseArray<CameraCharacteristics> cameraCharacteristics = MIVISDKConfig.getInstance().getCameraCharacteristics();
        if (cameraCharacteristics == null || cameraCharacteristics.size() == 0) {
            Log.e(TAG, "isFrontCamera:characteristicsSparseArray is null", new Object[0]);
            return false;
        }
        CameraCharacteristics cameraCharacteristics2 = cameraCharacteristics.get(i10);
        if (cameraCharacteristics2 == null) {
            Log.e(TAG, "isFrontCamera:characteristics is null", new Object[0]);
            return false;
        }
        Integer num = (Integer) cameraCharacteristics2.get(CameraCharacteristics.LENS_FACING);
        return num != null && num.intValue() == 0;
    }

    public void addImage(Image image, int i10) {
        LogC.v(TAG, C0644w3.i("addImage: ", i10), new Object[0]);
        this.mImages[i10] = image;
        if (i10 == 0) {
            initOutputSize();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResultImageData resultImageData = (ResultImageData) obj;
        return this.mTimestamp == resultImageData.mTimestamp && Objects.equals(this.mCaptureResult, resultImageData.mCaptureResult);
    }

    public TotalCaptureResult getCaptureResult() {
        return this.mCaptureResult;
    }

    public int getClientId() {
        return this.mClientId;
    }

    public boolean getFacing() {
        return this.mFacing;
    }

    public long getFrameNumber() {
        return this.mFrameNumber;
    }

    public int getImageCount() {
        return this.mImageCount;
    }

    public Image[] getImages() {
        return this.mImages;
    }

    public String getMetadata() {
        return this.mMetadata;
    }

    public Size getOutputSize() {
        return this.mOutputSize;
    }

    public o getParallelTaskData() {
        return this.mParallelTaskData;
    }

    public String getPictureName() {
        return this.mPictureName;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public int getType() {
        return this.mType;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mTimestamp), this.mImages, this.mCaptureResult);
    }

    public boolean isDataReady() {
        if (this.mCaptureResult == null) {
            return false;
        }
        boolean z4 = true;
        for (Image image : this.mImages) {
            z4 = z4 && image != null;
        }
        return z4;
    }

    public void release() {
        this.mMetadata = null;
        Image[] imageArr = this.mImages;
        if (imageArr != null) {
            for (int length = imageArr.length - 1; length >= 0; length--) {
                Image image = this.mImages[length];
                if (image != null) {
                    Log.d(TAG, "release: " + image, new Object[0]);
                    image.close();
                    ImagePoolAdapter.releaseImage(image);
                    this.mImages[length] = null;
                }
            }
        }
    }

    public void setCaptureResult(TotalCaptureResult totalCaptureResult) {
        this.mCaptureResult = totalCaptureResult;
        String str = (String) K.j(totalCaptureResult, I.f20773Z1, 47806);
        StringBuilder sbI = N.i("setCaptureResult :", str, ", mPictureName :");
        sbI.append(this.mPictureName);
        Log.i(TAG, sbI.toString(), new Object[0]);
        if (str != null) {
            this.mPictureName = str;
        }
        initOutputSize();
    }

    public void setClientId(int i10) {
        this.mClientId = i10;
    }

    public void setFacing(boolean z4) {
        this.mFacing = z4;
    }

    public void setMetadata(String str) {
        this.mMetadata = str;
    }

    public void setParallelTaskData(o oVar) {
        this.mParallelTaskData = oVar;
    }

    public void setTimestamp(long j10) {
        this.mTimestamp = j10;
    }

    public void setType(int i10) {
        this.mType = i10 | this.mType;
    }

    public String toString() {
        return "FrameData{mPictureName=" + this.mPictureName + ", mFrameNumber=" + this.mFrameNumber + ", mTimestamp=" + this.mTimestamp + ", mImage=" + this.mImages + ", mCaptureResult=" + this.mCaptureResult + ", mOutputSize=" + getOutputSize() + '}';
    }

    public void updateOutputSize(int i10, int i11) {
        this.mOutputSize = new Size(i10, i11);
    }
}
