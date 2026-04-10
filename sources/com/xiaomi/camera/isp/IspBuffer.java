package com.xiaomi.camera.isp;

import android.media.Image;

/* JADX INFO: loaded from: classes5.dex */
public class IspBuffer {
    public Image bufferImage;
    public long streamId;
    public Image tuningImage;

    public IspBuffer(long j10, Image image, Image image2) {
        this.streamId = j10;
        this.bufferImage = image;
        this.tuningImage = image2;
    }
}
