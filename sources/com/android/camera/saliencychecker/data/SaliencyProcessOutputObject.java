package com.android.camera.saliencychecker.data;

import A.N;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class SaliencyProcessOutputObject {
    private byte[] bufferData;
    private int isSegmentation = 0;
    private int imgHeight = 0;
    private int imgWidth = 0;
    private int imgStride = 0;
    private int rotateAngle = 0;
    public int imgFormat = 0;
    private long bufferSize = 0;
    private int left = 0;
    private int top = 0;
    private int width = 0;
    private int height = 0;

    public byte[] getBufferData() {
        return this.bufferData;
    }

    public long getBufferSize() {
        return this.bufferSize;
    }

    public int getHeight() {
        return this.height;
    }

    public int getImgFormat() {
        return this.imgFormat;
    }

    public int getImgHeight() {
        return this.imgHeight;
    }

    public int getImgStride() {
        return this.imgStride;
    }

    public int getImgWidth() {
        return this.imgWidth;
    }

    public int getIsSegmentation() {
        return this.isSegmentation;
    }

    public int getLeft() {
        return this.left;
    }

    public int getRotateAngle() {
        return this.rotateAngle;
    }

    public int getTop() {
        return this.top;
    }

    public int getWidth() {
        return this.width;
    }

    public void setBufferData(byte[] bArr) {
        this.bufferData = bArr;
    }

    public void setBufferSize(long j10) {
        this.bufferSize = j10;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setImgFormat(int i10) {
        this.imgFormat = i10;
    }

    public void setImgHeight(int i10) {
        this.imgHeight = i10;
    }

    public void setImgStride(int i10) {
        this.imgStride = i10;
    }

    public void setImgWidth(int i10) {
        this.imgWidth = i10;
    }

    public void setIsSegmentation(int i10) {
        this.isSegmentation = i10;
    }

    public void setLeft(int i10) {
        this.left = i10;
    }

    public void setRotateAngle(int i10) {
        this.rotateAngle = i10;
    }

    public void setTop(int i10) {
        this.top = i10;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SaliencyProcessOutputObject{isSegmentation=");
        sb2.append(this.isSegmentation);
        sb2.append(", imgHeight=");
        sb2.append(this.imgHeight);
        sb2.append(", imgWidth=");
        sb2.append(this.imgWidth);
        sb2.append(", imgStride=");
        sb2.append(this.imgStride);
        sb2.append(", rotateAngle=");
        sb2.append(this.rotateAngle);
        sb2.append(", imgFormat=");
        sb2.append(this.imgFormat);
        sb2.append(", bufferData=");
        sb2.append(this.bufferData);
        sb2.append(", bufferSize=");
        sb2.append(this.bufferSize);
        sb2.append(", left=");
        sb2.append(this.left);
        sb2.append(", top=");
        sb2.append(this.top);
        sb2.append(", width=");
        sb2.append(this.width);
        sb2.append(", height=");
        return N.h(sb2, this.height, '}');
    }
}
