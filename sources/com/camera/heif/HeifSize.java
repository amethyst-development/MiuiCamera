package com.camera.heif;

import A.N;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class HeifSize {
    private int height;
    private int width;

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("HeifSize{width=");
        sb2.append(this.width);
        sb2.append(", height=");
        return N.h(sb2, this.height, '}');
    }
}
