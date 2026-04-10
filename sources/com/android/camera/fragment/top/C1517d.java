package com.android.camera.fragment.top;

import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.fragment.top.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1517d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14923a;
    public final /* synthetic */ FragmentTopAlert b;

    public /* synthetic */ C1517d(FragmentTopAlert fragmentTopAlert, int i10) {
        this.f14923a = i10;
        this.b = fragmentTopAlert;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f14923a;
        FragmentTopAlert fragmentTopAlert = this.b;
        switch (i10) {
            case 0:
                fragmentTopAlert.lambda$showSoftLightSwitch$9((S3.j) obj);
                break;
            default:
                fragmentTopAlert.lambda$setRecordingTimeState$17((L) obj);
                break;
        }
    }
}
