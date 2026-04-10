package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class MarketDownloadInfo {
    private String downloadUrl;
    private String fileHash;
    private int fileSize;

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getFileHash() {
        return this.fileHash;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setFileHash(String str) {
        this.fileHash = str;
    }

    public void setFileSize(int i10) {
        this.fileSize = i10;
    }
}
