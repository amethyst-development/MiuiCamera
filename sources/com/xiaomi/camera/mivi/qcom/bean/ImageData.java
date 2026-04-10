package com.xiaomi.camera.mivi.qcom.bean;

import A.N;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ImageData {
    public int format;
    public int height;
    public int width;

    public ImageData(int i10, int i11, int i12) {
        this.width = i10;
        this.height = i11;
        this.format = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != ImageData.class) {
            return false;
        }
        ImageData imageData = (ImageData) obj;
        return this.format == imageData.format && this.width == imageData.width && this.height == imageData.height;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.format), Integer.valueOf(this.width), Integer.valueOf(this.height));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ImageData{format=");
        sb2.append(this.format);
        sb2.append(", width=");
        sb2.append(this.width);
        sb2.append(", height=");
        return N.h(sb2, this.height, '}');
    }
}
