package com.android.camera.saliencychecker.data;

import A.W;
import android.text.TextUtils;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class SaliencyInitInputObject {
    private double ratio = 1.0d;
    private int imgHeight = 0;
    private int imgWidth = 0;
    private int defaultBoxHeight = 0;
    private int defaultBoxWidth = 0;
    private String assetPath = "";
    private String adspPath = "";

    public String getAdspPath() {
        return this.adspPath;
    }

    public String getAssetPath() {
        return this.assetPath;
    }

    public int getDefaultBoxHeight() {
        return this.defaultBoxHeight;
    }

    public int getDefaultBoxWidth() {
        return this.defaultBoxWidth;
    }

    public int getImgHeight() {
        return this.imgHeight;
    }

    public int getImgWidth() {
        return this.imgWidth;
    }

    public double getRatio() {
        return this.ratio;
    }

    public boolean isInvalid() {
        return this.imgHeight <= 0 || this.imgWidth <= 0 || this.defaultBoxHeight <= 0 || this.defaultBoxWidth <= 0 || TextUtils.isEmpty(this.assetPath) || TextUtils.isEmpty(this.adspPath);
    }

    public void setAdspPath(String str) {
        this.adspPath = str;
    }

    public void setAssetPath(String str) {
        this.assetPath = str;
    }

    public void setDefaultBoxHeight(int i10) {
        this.defaultBoxHeight = i10;
    }

    public void setDefaultBoxWidth(int i10) {
        this.defaultBoxWidth = i10;
    }

    public void setImgHeight(int i10) {
        this.imgHeight = i10;
    }

    public void setImgWidth(int i10) {
        this.imgWidth = i10;
    }

    public void setRatio(double d) {
        this.ratio = d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SaliencyInitInputObject{ratio=");
        sb2.append(this.ratio);
        sb2.append(", imgHeight=");
        sb2.append(this.imgHeight);
        sb2.append(", imgWidth=");
        sb2.append(this.imgWidth);
        sb2.append(", defaultBoxHeight=");
        sb2.append(this.defaultBoxHeight);
        sb2.append(", defaultBoxWidth=");
        sb2.append(this.defaultBoxWidth);
        sb2.append(", assetPath='");
        sb2.append(this.assetPath);
        sb2.append("', adspPath='");
        return W.h(sb2, this.adspPath, "'}");
    }
}
