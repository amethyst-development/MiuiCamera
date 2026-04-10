package com.android.camera.module;

/* JADX INFO: renamed from: com.android.camera.module.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1555s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15690a;
    public final /* synthetic */ Camera2Module b;

    public /* synthetic */ RunnableC1555s(Camera2Module camera2Module, int i10) {
        this.f15690a = i10;
        this.b = camera2Module;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15690a;
        Camera2Module camera2Module = this.b;
        switch (i10) {
            case 0:
                camera2Module.lambda$notifyFirstFrameArrived$36();
                break;
            default:
                camera2Module.lambda$onShutter$30();
                break;
        }
    }
}
