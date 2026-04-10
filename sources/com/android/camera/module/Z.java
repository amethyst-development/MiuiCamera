package com.android.camera.module;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15637a;
    public final /* synthetic */ VideoModule b;

    public /* synthetic */ Z(VideoModule videoModule, int i10) {
        this.f15637a = i10;
        this.b = videoModule;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.VideoModule.Af(com.android.camera.module.VideoModule):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15637a;
        VideoModule videoModule = this.b;
        switch (i10) {
            case 0:
                videoModule.lambda$stopVideoRecording$30();
                break;
            default:
                videoModule.lambda$startVideoRecordingIfNeeded$11();
                break;
        }
    }
}
