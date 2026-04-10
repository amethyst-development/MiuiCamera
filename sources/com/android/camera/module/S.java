package com.android.camera.module;

import androidx.fragment.app.FragmentActivity;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15602a;
    public final /* synthetic */ VideoModule b;

    public /* synthetic */ S(VideoModule videoModule, int i10) {
        this.f15602a = i10;
        this.b = videoModule;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f15602a;
        VideoModule videoModule = this.b;
        FragmentActivity fragmentActivity = (FragmentActivity) obj;
        switch (i10) {
            case 0:
                videoModule.lambda$initRecordingSetting$21(fragmentActivity);
                break;
            default:
                videoModule.lambda$checkLapseError$8(fragmentActivity);
                break;
        }
    }
}
