package com.xiaomi.milive.data;

import d0.k;

/* JADX INFO: loaded from: classes6.dex */
public class LiveVideoClip implements k {
    private int segmentDuration;
    private int segmentIndex;
    private float speed;
    private String thumbPath;
    private String videoPath;

    public static class Builder {
        private int segmentDuration;
        private int segmentIndex;
        private float speed;
        private String thumbPath;
        private String videoPath;

        public LiveVideoClip build() {
            return new LiveVideoClip(this);
        }

        public Builder setSegmentDuration(int i10) {
            this.segmentDuration = i10;
            return this;
        }

        public Builder setSegmentIndex(int i10) {
            this.segmentIndex = i10;
            return this;
        }

        public Builder setSpeed(float f10) {
            this.speed = f10;
            return this;
        }

        public Builder setThumbPath(String str) {
            this.thumbPath = str;
            return this;
        }

        public Builder setVideoPath(String str) {
            this.videoPath = str;
            return this;
        }
    }

    public LiveVideoClip(Builder builder) {
        this.speed = builder.speed;
        this.segmentIndex = builder.segmentIndex;
        this.segmentDuration = builder.segmentDuration;
        this.videoPath = builder.videoPath;
        this.thumbPath = builder.thumbPath;
    }

    @Override // d0.k
    public int getDisplayRotation() {
        return 0;
    }

    @Override // d0.k
    public long getDuration() {
        return this.segmentDuration;
    }

    @Override // d0.k
    public long getNextPos() {
        return 0L;
    }

    @Override // d0.k
    public String getPath() {
        return this.videoPath;
    }

    public int getSegmentIndex() {
        return this.segmentIndex;
    }

    @Override // d0.k
    public float getSpeed() {
        return this.speed;
    }

    public String getThumbPath() {
        return this.thumbPath;
    }

    public void setSegmentDuration(int i10) {
        this.segmentDuration = i10;
    }

    public void setSegmentIndex(int i10) {
        this.segmentIndex = i10;
    }

    public void setSpeed(float f10) {
        this.speed = f10;
    }

    public void setThumbPath(String str) {
        this.thumbPath = str;
    }

    public void setVideoPath(String str) {
        this.videoPath = str;
    }
}
