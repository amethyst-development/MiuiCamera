package com.android.camera2.compat.theme.custom.mm.friend;

import A.W;
import Z.a;
import androidx.annotation.NonNull;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.l0;
import ob.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class FriendModeParam {
    private static final String TAG = "FriendModeParam";
    private boolean isSupportedRealSquare;
    private String mCenterMark;
    private String mGradienter;
    private String mRatio;
    private String mReference;
    private String mReferenceType;
    private String mTimer;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FriendModeParam() {
    }

    private void jsonPut(JSONObject jSONObject, int i10, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            jSONObject.put(String.valueOf(i10), obj);
        } catch (JSONException e) {
            throw new s(e.toString());
        }
    }

    public String getCenterMark() {
        return this.mCenterMark;
    }

    public String getGradienter() {
        return this.mGradienter;
    }

    public String getRatio() {
        return this.mRatio;
    }

    public String getReference() {
        return this.mReference;
    }

    public String getReferenceType() {
        return this.mReferenceType;
    }

    public String getTimer() {
        return this.mTimer;
    }

    public boolean isSupportedRealSquare() {
        return this.isSupportedRealSquare;
    }

    public String objectToString() {
        JSONObject jSONObject = new JSONObject();
        jsonPut(jSONObject, 162, this.mTimer);
        jsonPut(jSONObject, 167, this.mRatio);
        jsonPut(jSONObject, 163, this.mReference);
        jsonPut(jSONObject, 164, this.mReferenceType);
        jsonPut(jSONObject, 165, this.mGradienter);
        jsonPut(jSONObject, 166, this.mCenterMark);
        jsonPut(jSONObject, 172, Boolean.valueOf(this.isSupportedRealSquare));
        return jSONObject.toString();
    }

    public void setCenterMark(String str) {
        this.mCenterMark = str;
    }

    public void setGradienter(String str) {
        this.mGradienter = str;
    }

    public void setRatio(String str) {
        this.mRatio = str;
    }

    public void setReference(String str) {
        this.mReference = str;
    }

    public void setReferenceType(String str) {
        this.mReferenceType = str;
    }

    public void setSupportedRealSquare(boolean z4) {
        this.isSupportedRealSquare = z4;
    }

    public void setTimer(String str) {
        this.mTimer = str;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FriendModeParam{mTimer='");
        sb2.append(this.mTimer);
        sb2.append("', mRatio='");
        sb2.append(this.mRatio);
        sb2.append("', mReference='");
        sb2.append(this.mReference);
        sb2.append("', mReferenceType='");
        sb2.append(this.mReferenceType);
        sb2.append("', mGradienter='");
        sb2.append(this.mGradienter);
        sb2.append("', mCenterMark='");
        return W.h(sb2, this.mCenterMark, "'}");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FriendModeParam(@NonNull String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.mTimer = jSONObject.optString(String.valueOf(162), SessionDescription.SUPPORTED_SDP_VERSION);
            this.mRatio = jSONObject.optString(String.valueOf(167), SessionDescription.SUPPORTED_SDP_VERSION);
            this.mReference = jSONObject.optString(String.valueOf(163));
            this.mReferenceType = jSONObject.optString(String.valueOf(164));
            this.mGradienter = jSONObject.optString(String.valueOf(165));
            this.mCenterMark = jSONObject.optString(String.valueOf(166));
            this.isSupportedRealSquare = jSONObject.optBoolean(String.valueOf(172), true);
        } catch (JSONException e) {
            Log.e(TAG, "FriendModeParam: " + e, new Object[0]);
        }
    }

    private FriendModeParam(String str, String str2, String str3, String str4, String str5, String str6) {
        this.mTimer = str;
        this.mRatio = str2;
        this.mReference = str3;
        this.mReferenceType = str4;
        this.mGradienter = str5;
        this.mCenterMark = str6;
    }

    public FriendModeParam(int i10) {
        this(((l0) a.i().v(l0.class)).getComponentValue(i10), "4x3", String.valueOf(!o.n().equals("off")), o.n(), String.valueOf(o.K()), String.valueOf(o.E()));
    }
}
