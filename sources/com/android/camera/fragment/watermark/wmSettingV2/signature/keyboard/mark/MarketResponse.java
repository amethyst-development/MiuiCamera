package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class MarketResponse<T> {
    private int apiCode;
    private T apiData;
    private String apiMessage;

    public int getApiCode() {
        return this.apiCode;
    }

    public T getApiData() {
        return this.apiData;
    }

    public String getApiMessage() {
        return this.apiMessage;
    }

    public void setApiCode(int i10) {
        this.apiCode = i10;
    }

    public void setApiData(T t10) {
        this.apiData = t10;
    }

    public void setApiMessage(String str) {
        this.apiMessage = str;
    }
}
