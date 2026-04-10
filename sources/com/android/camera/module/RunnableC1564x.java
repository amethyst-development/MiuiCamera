package com.android.camera.module;

import com.android.camera.log.Log;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;

/* JADX INFO: renamed from: com.android.camera.module.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1564x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15825a = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC1564x() {
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.CloneModule.Aa():void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15825a) {
            case 0:
                CloneModule.lambda$onCloneMessage$1();
                break;
            default:
                Log.d("CameraMainViewModel", "onTTSStopped.", new Object[0]);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC1564x(CameraMainViewModel.a aVar, boolean z4) {
    }
}
