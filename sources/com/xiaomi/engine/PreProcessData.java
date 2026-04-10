package com.xiaomi.engine;

import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class PreProcessData {
    private int mCameraId;
    private Parcelable mCaptureRequestMetadataNative;
    private int mFormat;
    private int mHeight;
    private int mWidth;

    public PreProcessData(int i10, int i11, int i12, int i13, Parcelable parcelable) {
        this.mCameraId = i10;
        this.mWidth = i11;
        this.mHeight = i12;
        this.mFormat = i13;
        this.mCaptureRequestMetadataNative = parcelable;
    }

    public int getCameraId() {
        return this.mCameraId;
    }

    public Parcelable getCaptureRequestMetaDataNative() {
        return this.mCaptureRequestMetadataNative;
    }

    public int getFormat() {
        return this.mFormat;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void setCameraId(int i10) {
        this.mCameraId = i10;
    }

    public void setCaptureRequestMetaDataNative(Parcelable parcelable) {
        this.mCaptureRequestMetadataNative = parcelable;
    }

    public void setFormat(int i10) {
        this.mFormat = i10;
    }

    public void setHeight(int i10) {
        this.mHeight = i10;
    }

    public void setWidth(int i10) {
        this.mWidth = i10;
    }

    public String toString() {
        return "PreProcessData{ mCameraId=" + this.mCameraId + ", mWidth=" + this.mWidth + ", mHeight=" + this.mHeight + ", mFormat=" + this.mFormat + ", mCaptureRequestMetadataNative=" + this.mCaptureRequestMetadataNative + '}';
    }
}
