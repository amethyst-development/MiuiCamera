package com.android.camera.module;

/* JADX INFO: renamed from: com.android.camera.module.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1554q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15688a;
    public final /* synthetic */ Camera2Module b;

    public /* synthetic */ RunnableC1554q(Camera2Module camera2Module, int i10) {
        this.f15688a = i10;
        this.b = camera2Module;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.Camera2Module.Zc(com.android.camera.module.Camera2Module):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15688a;
        Camera2Module camera2Module = this.b;
        switch (i10) {
            case 0:
                camera2Module.lambda$appendCacheImageDecoder$18();
                break;
            default:
                camera2Module.lambda$onFlashReady$9();
                break;
        }
    }
}
