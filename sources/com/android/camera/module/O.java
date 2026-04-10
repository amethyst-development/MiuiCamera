package com.android.camera.module;

import V3.InterfaceC1069f0;
import androidx.fragment.app.FragmentActivity;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15598a;
    public final /* synthetic */ VideoBase b;

    public /* synthetic */ O(VideoBase videoBase, int i10) {
        this.f15598a = i10;
        this.b = videoBase;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f15598a;
        VideoBase videoBase = this.b;
        switch (i10) {
            case 0:
                videoBase.lambda$showAlert$13((InterfaceC1069f0) obj);
                break;
            default:
                videoBase.lambda$enterSavePowerMode$1((FragmentActivity) obj);
                break;
        }
    }
}
