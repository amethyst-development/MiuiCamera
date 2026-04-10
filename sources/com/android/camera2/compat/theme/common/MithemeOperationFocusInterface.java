package com.android.camera2.compat.theme.common;

import android.content.Context;
import android.graphics.Bitmap;
import i5.n;

/* JADX INFO: loaded from: classes2.dex */
public interface MithemeOperationFocusInterface {
    default n getCameraFocusPaintCenterIndicator(Context context) {
        return new n(context);
    }

    default int getFocusViewOuterRectcolor() {
        return -1;
    }

    default void setCenterFlag(n nVar, boolean z4) {
        nVar.o(z4 ? 1 : 2);
    }

    default void setIndicatorBitmapSun(n nVar, Bitmap bitmap) {
    }
}
