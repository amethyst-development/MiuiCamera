package com.android.camera.fragment.top;

import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.fragment.top.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1520g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14927a;
    public final /* synthetic */ FragmentTopAlert b;

    public /* synthetic */ C1520g(FragmentTopAlert fragmentTopAlert, int i10) {
        this.f14927a = i10;
        this.b = fragmentTopAlert;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f14927a;
        FragmentTopAlert fragmentTopAlert = this.b;
        switch (i10) {
            case 0:
                fragmentTopAlert.lambda$setRecordingTimeState$19((L) obj);
                break;
            default:
                fragmentTopAlert.lambda$alertParameterDescriptionTip$49((S3.j) obj);
                break;
        }
    }
}
