package com.android.camera.saliencychecker.data;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class SaliencyFreeObject {
    private long algoHandle = 0;

    public long getAlgoHandle() {
        return this.algoHandle;
    }

    public void setAlgoHandle(long j10) {
        this.algoHandle = j10;
    }

    public String toString() {
        return "SaliencyFreeObject{algoHandle=" + this.algoHandle + '}';
    }
}
