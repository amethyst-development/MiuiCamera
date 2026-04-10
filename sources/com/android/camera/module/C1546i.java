package com.android.camera.module;

import android.view.KeyEvent;
import java.util.function.Function;

/* JADX INFO: renamed from: com.android.camera.module.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1546i implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15657a;
    public final /* synthetic */ KeyEvent b;

    public /* synthetic */ C1546i(int i10, KeyEvent keyEvent) {
        this.f15657a = i10;
        this.b = keyEvent;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10 = this.f15657a;
        KeyEvent keyEvent = this.b;
        V3.J j10 = (V3.J) obj;
        switch (i10) {
            case 0:
                return BaseModule.lambda$parseKeyCameraTriggerMode$8(keyEvent, j10);
            default:
                return Camera2Module.lambda$performKeyClicked$47(keyEvent, j10);
        }
    }
}
