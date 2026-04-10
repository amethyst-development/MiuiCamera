package com.xiaomi.camera.imagecodec;

import android.media.Image;
import androidx.annotation.NonNull;
import com.xiaomi.camera.isp.ISPResult;
import com.xiaomi.protocol.ICustomCaptureResult;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ReprocessData {
    private static final int DEFAULT_JPEG_QUALITY = 100;
    public static int REPROCESS_FUNCTION_NONE = 0;
    public static int REPROCESS_FUNCTION_RAW_MFNR = 1;
    public static int REPROCESS_FUNCTION_RAW_MFNR_2ND = 2;
    public static int REPROCESS_FUNCTION_RAW_SUPERNIGHT = 3;
    public static int REPROCESS_FUNCTION_RAW_SUPERNIGHT_2ND = 4;
    private int[] mCropRegion;
    private DataStatusCallback mDataStatusCallback;
    private String mImageName;
    private String mImageTag;
    private boolean mIsFrontCamera;
    private boolean mIsFrontMirror;
    private boolean mIsMainImageFromPool;
    private int mIsRemosaic;
    private boolean mIsTuningImageFromPool;
    private int mJpegQuality;
    private boolean mKeepTuningImage;
    private ArrayList<Image> mMainImageList;
    private int mOrientation;
    private int mOutputFormat;
    private int mOutputHeight;
    private int mOutputWidth;
    private int mRawInputHeight;
    private int mRawInputWidth;
    private int mReprocessFunctionType;
    private OnDataAvailableListener mResultListener;
    private boolean mRotateOrientationToZero;
    private byte mSiqeType;
    private ICustomCaptureResult mTotalCaptureResult;
    private ArrayList<Image> mTuningImageList;
    private int mYuvInputHeight;
    private int mYuvInputWidth;

    public interface DataStatusCallback {
        void onImageClosed(List<Image> list);
    }

    public interface OnDataAvailableListener {
        void onEarlyMetaAvailable(ISPResult iSPResult);

        void onError(String str, String str2);

        void onJpegAvailable(byte[] bArr, String str);

        void onJpegImageAvailable(Image image, String str, boolean z4);

        void onTuningImageAvailable(Image image, String str, boolean z4);

        void onYuvAvailable(Image image, String str, boolean z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReprocessData(@NonNull Image image, @NonNull String str, int i10, @NonNull ICustomCaptureResult iCustomCaptureResult, boolean z4, int i11, int i12, int i13, @NonNull OnDataAvailableListener onDataAvailableListener) {
        this.mOrientation = -1;
        this.mJpegQuality = 100;
        ArrayList<Image> arrayList = new ArrayList<>(1);
        this.mMainImageList = arrayList;
        arrayList.add(image);
        this.mImageTag = str;
        this.mIsRemosaic = i10;
        this.mTotalCaptureResult = iCustomCaptureResult;
        this.mIsFrontCamera = z4;
        this.mOutputWidth = i11;
        this.mOutputHeight = i12;
        this.mOutputFormat = i13;
        this.mResultListener = onDataAvailableListener;
        this.mJpegQuality = 100;
    }

    public int[] getCropRegion() {
        return this.mCropRegion;
    }

    public DataStatusCallback getDataStatusCallback() {
        return this.mDataStatusCallback;
    }

    public String getImageName() {
        return this.mImageName;
    }

    public String getImageTag() {
        return this.mImageTag;
    }

    public int getJpegQuality() {
        return this.mJpegQuality;
    }

    public ArrayList<Image> getMainImage() {
        return this.mMainImageList;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getOutputFormat() {
        return this.mOutputFormat;
    }

    public int getOutputHeight() {
        return this.mOutputHeight;
    }

    public int getOutputWidth() {
        return this.mOutputWidth;
    }

    public int getRawInputHeight() {
        return this.mRawInputHeight;
    }

    public int getRawInputWidth() {
        return this.mRawInputWidth;
    }

    public int getReprocessFunctionType() {
        return this.mReprocessFunctionType;
    }

    public OnDataAvailableListener getResultListener() {
        return this.mResultListener;
    }

    public byte getSiqeType() {
        return this.mSiqeType;
    }

    public ICustomCaptureResult getTotalCaptureResult() {
        return this.mTotalCaptureResult;
    }

    public ArrayList<Image> getTuningImage() {
        return this.mTuningImageList;
    }

    public int getYuvInputHeight() {
        return this.mYuvInputHeight;
    }

    public int getYuvInputWidth() {
        return this.mYuvInputWidth;
    }

    public boolean isFrontCamera() {
        return this.mIsFrontCamera;
    }

    public boolean isFrontMirror() {
        return this.mIsFrontMirror;
    }

    public boolean isImageFromPool() {
        return this.mIsMainImageFromPool;
    }

    public boolean isKeepTuningImage() {
        return this.mKeepTuningImage;
    }

    public int isRemosaic() {
        return this.mIsRemosaic;
    }

    public boolean isRotateOrientationToZero() {
        return this.mRotateOrientationToZero;
    }

    public boolean isTuningImageFromPool() {
        return this.mIsTuningImageFromPool;
    }

    public void setCropRegion(int[] iArr) {
        this.mCropRegion = iArr;
    }

    public void setDataStatusCallback(DataStatusCallback dataStatusCallback) {
        this.mDataStatusCallback = dataStatusCallback;
    }

    public void setFrontMirror(boolean z4) {
        this.mIsFrontMirror = z4;
    }

    public void setImageFromPool(boolean z4) {
        this.mIsMainImageFromPool = z4;
    }

    public void setImageName(String str) {
        this.mImageName = str;
    }

    public void setJpegQuality(int i10) {
        if (i10 < 1 || i10 > 100) {
            this.mJpegQuality = 100;
        } else {
            this.mJpegQuality = i10;
        }
    }

    public void setKeepTuningImage(boolean z4) {
        this.mKeepTuningImage = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ArrayList<Image> setMainImage(ArrayList<Image> arrayList) {
        ArrayList<Image> arrayList2 = this.mMainImageList;
        this.mMainImageList = arrayList;
        return arrayList2;
    }

    public void setOrientation(int i10) {
        this.mOrientation = i10;
    }

    public void setRawInputSize(int i10, int i11) {
        this.mRawInputWidth = i10;
        this.mRawInputHeight = i11;
    }

    public void setReprocessFunctionType(int i10) {
        this.mReprocessFunctionType = i10;
    }

    public void setRotateOrientationToZero(boolean z4) {
        this.mRotateOrientationToZero = z4;
    }

    public void setSiqeType(byte b) {
        this.mSiqeType = b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ArrayList<Image> setTuningImage(ArrayList<Image> arrayList) {
        ArrayList<Image> arrayList2 = this.mTuningImageList;
        this.mTuningImageList = arrayList;
        return arrayList2;
    }

    public void setTuningImageFromPool(boolean z4) {
        this.mIsTuningImageFromPool = z4;
    }

    public void setYuvInputSize(int i10, int i11) {
        this.mYuvInputWidth = i10;
        this.mYuvInputHeight = i11;
    }

    public ArrayList<Image> setMainImage(Image image) {
        ArrayList<Image> arrayList = this.mMainImageList;
        ArrayList<Image> arrayList2 = new ArrayList<>(1);
        this.mMainImageList = arrayList2;
        arrayList2.add(image);
        return arrayList;
    }

    public ArrayList<Image> setTuningImage(Image image) {
        ArrayList<Image> arrayList = this.mTuningImageList;
        ArrayList<Image> arrayList2 = new ArrayList<>(1);
        this.mTuningImageList = arrayList2;
        arrayList2.add(image);
        return arrayList;
    }

    public ReprocessData(@NonNull ArrayList<Image> arrayList, @NonNull String str, @NonNull ICustomCaptureResult iCustomCaptureResult, boolean z4, int i10, int i11, int i12, @NonNull OnDataAvailableListener onDataAvailableListener) {
        this.mOrientation = -1;
        this.mJpegQuality = 100;
        this.mMainImageList = arrayList;
        this.mImageTag = str;
        this.mTotalCaptureResult = iCustomCaptureResult;
        this.mIsFrontCamera = z4;
        this.mOutputWidth = i10;
        this.mOutputHeight = i11;
        this.mOutputFormat = i12;
        this.mResultListener = onDataAvailableListener;
    }
}
