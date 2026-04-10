package com.android.camera.module;

import V3.O0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15644a;
    public final /* synthetic */ VideoModule b;

    public /* synthetic */ c0(VideoModule videoModule, int i10) {
        this.f15644a = i10;
        this.b = videoModule;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f15644a;
        VideoModule videoModule = this.b;
        switch (i10) {
            case 0:
                videoModule.lambda$doStop$34((S3.e) obj);
                break;
            default:
                videoModule.lambda$prepareRecordingUI$15((O0) obj);
                break;
        }
    }
}
