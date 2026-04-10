package com.android.camera.fragment.top;

import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.fragment.top.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1519f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14926a;
    public final /* synthetic */ FragmentTopAlert b;

    public /* synthetic */ C1519f(FragmentTopAlert fragmentTopAlert, int i10) {
        this.f14926a = i10;
        this.b = fragmentTopAlert;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f14926a;
        FragmentTopAlert fragmentTopAlert = this.b;
        switch (i10) {
            case 0:
                fragmentTopAlert.lambda$setRecordingTimeState$18((Rc.a) obj);
                break;
            default:
                fragmentTopAlert.lambda$updateView$8((L) obj);
                break;
        }
    }
}
