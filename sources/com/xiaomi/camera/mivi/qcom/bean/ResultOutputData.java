package com.xiaomi.camera.mivi.qcom.bean;

import A.N;
import P9.o;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Size;
import com.android.camera.log.Log;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ResultOutputData {
    private static final String TAG = "ResultData";
    public static final int TYPE_RGB_RAW = 4;
    public static final int TYPE_ULTRA_RAW = 2;
    public static final int TYPE_WRITE_EXIF = 1;
    private TotalCaptureResult mCaptureResult;
    private int mClientId;
    private long mFrameNumber;
    private String mMetadata;
    private OutputData[] mOutputData;
    private int mOutputFormat;
    private Size mOutputSize;
    private o mParallelTaskData;
    private String mPictureName;
    private long mTimestamp;
    private int mType;

    public class OutputData {
        public byte[] data;
        public int format;
        public int height;
        public int width;

        public OutputData() {
        }
    }

    public ResultOutputData(ResultImageData resultImageData) {
        this.mClientId = 0;
        this.mOutputData = new OutputData[resultImageData.getImages().length];
        this.mTimestamp = resultImageData.getTimestamp();
        this.mCaptureResult = resultImageData.getCaptureResult();
        this.mPictureName = resultImageData.getPictureName();
        this.mFrameNumber = resultImageData.getFrameNumber();
        this.mMetadata = resultImageData.getMetadata();
        this.mOutputSize = resultImageData.getOutputSize();
        this.mType = resultImageData.getType();
        this.mClientId = resultImageData.getClientId();
        this.mParallelTaskData = resultImageData.getParallelTaskData();
    }

    public void addOutputData(byte[] bArr, int i10, int i11, int i12, int i13) {
        Log.d(TAG, "addOutputData: " + bArr, new Object[0]);
        OutputData outputData = new OutputData();
        outputData.data = bArr;
        outputData.format = i10;
        outputData.width = i11;
        outputData.height = i12;
        this.mOutputData[i13] = outputData;
    }

    public void clearOutputData() {
        this.mOutputData = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResultOutputData resultOutputData = (ResultOutputData) obj;
        return this.mTimestamp == resultOutputData.mTimestamp && this.mOutputFormat == resultOutputData.mOutputFormat && Arrays.equals(this.mOutputData, resultOutputData.mOutputData) && Objects.equals(this.mCaptureResult, resultOutputData.mCaptureResult);
    }

    public TotalCaptureResult getCaptureResult() {
        return this.mCaptureResult;
    }

    public int getClientId() {
        return this.mClientId;
    }

    public long getFrameNumber() {
        return this.mFrameNumber;
    }

    public String getMetadata() {
        return this.mMetadata;
    }

    public OutputData[] getOutputData() {
        return this.mOutputData;
    }

    public int getOutputFormat() {
        return this.mOutputFormat;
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
        return Arrays.hashCode(this.mOutputData) + (Objects.hash(Long.valueOf(this.mTimestamp), this.mCaptureResult, Integer.valueOf(this.mOutputFormat)) * 31);
    }

    public boolean isDataReady() {
        boolean z4 = true;
        for (OutputData outputData : this.mOutputData) {
            z4 = z4 && outputData != null;
            if (!z4) {
                break;
            }
        }
        return z4 && this.mCaptureResult != null;
    }

    public boolean isRgb16ForUltraRaw() {
        return (this.mType & 4) != 0;
    }

    public boolean isUltraRawType() {
        OutputData[] outputDataArr = this.mOutputData;
        if (outputDataArr == null || outputDataArr.length != 2) {
            return false;
        }
        int i10 = this.mType;
        if ((i10 & 2) != 0 || (i10 & 4) != 0) {
            return true;
        }
        for (OutputData outputData : outputDataArr) {
            if (outputData.format == 32) {
                return true;
            }
        }
        return false;
    }

    public boolean needWriteExif() {
        return (this.mType & 1) != 0;
    }

    public void setCaptureResult(TotalCaptureResult totalCaptureResult) {
        this.mCaptureResult = totalCaptureResult;
    }

    public void setClientId(int i10) {
        this.mClientId = i10;
    }

    public void setOutputFormat(int i10) {
        this.mOutputFormat = i10;
    }

    public void setParallelTaskData(o oVar) {
        this.mParallelTaskData = oVar;
    }

    public void setTimestamp(long j10) {
        this.mTimestamp = j10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ResultOutputData{mPictureName=");
        sb2.append(this.mPictureName);
        sb2.append(", mFrameNumber=");
        sb2.append(this.mFrameNumber);
        sb2.append(", mTimestamp=");
        sb2.append(this.mTimestamp);
        sb2.append(", mOutputData=");
        sb2.append(Arrays.toString(this.mOutputData));
        sb2.append(", mCaptureResult=");
        sb2.append(this.mCaptureResult);
        sb2.append(", mParallelTaskData=");
        sb2.append(this.mParallelTaskData);
        sb2.append(", mOutputFormat=");
        return N.h(sb2, this.mOutputFormat, '}');
    }
}
