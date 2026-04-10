package com.android.camera2.compat.theme.custom.mm;

/* JADX INFO: loaded from: classes2.dex */
public interface StopPointValueListener {
    void onZoomDataChanged(String str, int i10, boolean z4, boolean z7, boolean z10);

    void onZoomDataChangedWithoutSetting(String str, int i10, float f10);

    void onZoomItemSlideOn(boolean z4);

    void setIsSpeedDown(boolean z4, boolean z7);

    void setIsSpeedUp(boolean z4);

    void showBlurCover();
}
