package com.android.camera.foregroundinfo;

import androidx.view.LifecycleEventObserver;
import miui.process.ForegroundInfo;

/* JADX INFO: loaded from: classes2.dex */
public interface IForegroundInfoCamera extends LifecycleEventObserver {
    void onForegroundInfoChanged(ForegroundInfo foregroundInfo);
}
