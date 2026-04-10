package com.arcsoft.camera.wideselfie;

/* JADX INFO: loaded from: classes2.dex */
public class AwsInitParameter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17476a;
    private int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17477c;
    public float cameraViewAngleForHeight;
    public float cameraViewAngleForWidth;
    public int changeDirectionThumbThreshold;
    public boolean convertNV21;
    private int d;
    private int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17478f;
    public int guideStableBarThumbHeight;
    public int guideStopBarThumbHeight;
    public int maxResultWidth;
    public int mode;
    public int progressBarThumbHeight;
    public float progressBarThumbHeightCropRatio;
    public float resultAngleForHeight;
    public float resultAngleForWidth;
    public int thumbnailHeight;
    public int thumbnailWidth;

    private AwsInitParameter() {
    }

    public static AwsInitParameter getDefaultInitParams(int i10, int i11, int i12, int i13) {
        AwsInitParameter awsInitParameter = new AwsInitParameter();
        awsInitParameter.f17476a = 0;
        awsInitParameter.mode = 64;
        awsInitParameter.cameraViewAngleForHeight = 42.9829f;
        awsInitParameter.cameraViewAngleForWidth = 55.3014f;
        awsInitParameter.resultAngleForWidth = 180.0f;
        awsInitParameter.resultAngleForHeight = 180.0f;
        awsInitParameter.changeDirectionThumbThreshold = 120;
        awsInitParameter.b = i12;
        awsInitParameter.f17477c = i10;
        awsInitParameter.d = i11;
        awsInitParameter.e = i12;
        awsInitParameter.thumbnailWidth = i10;
        awsInitParameter.thumbnailHeight = i11;
        awsInitParameter.f17478f = i13;
        awsInitParameter.guideStopBarThumbHeight = 0;
        awsInitParameter.maxResultWidth = 0;
        awsInitParameter.progressBarThumbHeight = 0;
        awsInitParameter.guideStableBarThumbHeight = 5;
        awsInitParameter.progressBarThumbHeightCropRatio = 0.0f;
        awsInitParameter.convertNV21 = false;
        return awsInitParameter;
    }

    public int getBufferSize() {
        return this.f17476a;
    }

    public int getDeviceOrientation() {
        return this.f17478f;
    }

    public int getFullImageHeight() {
        return this.d;
    }

    public int getFullImageWidth() {
        return this.f17477c;
    }

    public int getSrcFormat() {
        return this.b;
    }

    public int getThumbForamt() {
        return this.e;
    }

    public int getThumbnailHeight() {
        return this.thumbnailHeight;
    }

    public int getThumbnailWidth() {
        return this.thumbnailWidth;
    }
}
