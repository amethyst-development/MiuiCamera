package com.xiaomi.Video2GifPlayer.datastruct;

/* JADX INFO: loaded from: classes4.dex */
public class VideoSize {
    public float video_height;
    public float video_width;

    public VideoSize(float f10, float f11) {
        this.video_height = f10;
        this.video_width = f11;
    }

    public String toString() {
        return "video_height=" + this.video_height + ",video_width=" + this.video_width;
    }
}
