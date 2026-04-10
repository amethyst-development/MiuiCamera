package com.xiaomi.camera.isp;

/* JADX INFO: loaded from: classes5.dex */
public class IspStream {
    public int format;
    public int height;
    public long streamId;
    public int[] stride;
    public int width;

    public IspStream(long j10, int i10, int i11, int[] iArr, int i12) {
        this.streamId = j10;
        this.width = i10;
        this.height = i11;
        this.stride = iArr;
        this.format = i12;
    }
}
