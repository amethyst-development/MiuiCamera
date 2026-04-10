package com.miui.extravideoxmalgo.xaiomiAlogMedia;

import android.media.MediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public class MediaParamsHolder {
    public String mimeType;
    public int videoWidth = 0;
    public int videoHeight = 0;
    public int videoDegree = 0;
    public int stride = 0;
    public int topPaddingSize = 0;
    public int leftPaddingSize = 0;
    public int intervalPaddingSize = 0;

    public void setFormat(MediaFormat mediaFormat) {
        this.stride = mediaFormat.getInteger("stride");
        this.topPaddingSize = mediaFormat.getInteger("crop-top");
        int integer = mediaFormat.getInteger("crop-bottom");
        this.leftPaddingSize = mediaFormat.getInteger("crop-left");
        int integer2 = mediaFormat.getInteger("height");
        int i10 = this.topPaddingSize;
        this.intervalPaddingSize = (integer2 - ((integer - i10) + 1)) - i10;
    }
}
