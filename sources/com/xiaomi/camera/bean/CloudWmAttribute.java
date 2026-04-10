package com.xiaomi.camera.bean;

import A.S;
import androidx.annotation.Keep;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class CloudWmAttribute {
    private static final String TAG = "CloudWmAttribute";
    public byte[] mUserConfigData;
    public String mVersion = "0.0.1";
    public String mWatermarkId;

    public CloudWmAttribute(String str, byte[] bArr) {
        this.mWatermarkId = str;
        if (bArr != null) {
            this.mUserConfigData = bArr;
        } else {
            Log.d(TAG, S.g(4, new StringBuilder("CloudWmAttribute userConfigData == null | caller=")), new Object[0]);
            this.mUserConfigData = new byte[0];
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CloudWmAttribute version=");
        sb2.append(this.mVersion);
        sb2.append(" watermarkId=");
        sb2.append(this.mWatermarkId);
        sb2.append(" userConfigData len=");
        byte[] bArr = this.mUserConfigData;
        sb2.append(bArr == null ? -1 : bArr.length);
        return sb2.toString();
    }
}
