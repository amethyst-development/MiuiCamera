package com.xiaomi.engine;

import A.N;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ResultData {
    private static final String TAG = "ResultData";
    private int[] mCropRegion;
    private int mFlawResult;
    private Map<String, String> mMetadata;
    private int mResultId;
    private long mTimeStamp;

    public int[] getCropRegion() {
        return this.mCropRegion;
    }

    public int getFlawResult() {
        return this.mFlawResult;
    }

    public Map<String, String> getMetaResult() {
        return this.mMetadata;
    }

    public int getResultId() {
        return this.mResultId;
    }

    public long getTimeStamp() {
        return this.mTimeStamp;
    }

    public void setCropRegion(int[] iArr) {
        this.mCropRegion = iArr;
    }

    public void setFlawResult(int i10) {
        this.mFlawResult = i10;
    }

    public void setMetaResult(HashMap<String, String> map) {
        this.mMetadata = map;
    }

    public void setResultId(int i10) {
        this.mResultId = i10;
    }

    public void setTimeStamp(long j10) {
        this.mTimeStamp = j10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ResultData{ mResultId=");
        sb2.append(this.mResultId);
        sb2.append(", mFlawResult=");
        return N.h(sb2, this.mFlawResult, '}');
    }
}
