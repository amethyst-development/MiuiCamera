package com.android.camera.module;

import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.module.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1553p implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15672a;
    public final /* synthetic */ Camera2Module b;

    public /* synthetic */ C1553p(Camera2Module camera2Module, int i10) {
        this.f15672a = i10;
        this.b = camera2Module;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f15672a;
        Camera2Module camera2Module = this.b;
        switch (i10) {
            case 0:
                camera2Module.lambda$updateEnablePreviewThumbnail$26((K) obj);
                break;
            default:
                camera2Module.lambda$prepareNormalCapture$2((V3.U) obj);
                break;
        }
    }
}
