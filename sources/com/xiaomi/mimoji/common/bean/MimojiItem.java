package com.xiaomi.mimoji.common.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import com.android.camera.log.Log;
import com.android.camera.resource.BaseResourceItem;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ParcelCreator"})
public class MimojiItem extends BaseResourceItem {
    private static final String TAG = "MIMOJI_MimojiItem";
    public boolean isEdited;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public void fillDetailData(JSONObject jSONObject) {
        Log.d(TAG, "fillDetailData: ", new Object[0]);
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public String getIDPrefix() {
        return null;
    }

    public boolean isEdited() {
        return this.isEdited;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public void onDecompressFailed(String str, String str2) {
        Log.d(TAG, "onDecompressFailed: ", new Object[0]);
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public void onDecompressFinished(String str, boolean z4) {
        Log.d(TAG, "onDecompressFinished: ", new Object[0]);
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public void parseSummaryData(JSONObject jSONObject, int i10) {
        Log.d(TAG, "parseSummaryData: ", new Object[0]);
    }

    public void setEdited(boolean z4) {
        this.isEdited = z4;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public boolean simpleVerification(String str) {
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        Log.d(TAG, "writeToParcel: ", new Object[0]);
    }
}
