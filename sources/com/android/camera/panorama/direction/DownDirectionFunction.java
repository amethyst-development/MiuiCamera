package com.android.camera.panorama.direction;

import android.util.Size;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class DownDirectionFunction extends DirectionFunction {
    public DownDirectionFunction(int i10, int i11, int i12, int i13, float f10, int i14) {
        super(i10, i11, i12, i13, f10, i14);
        this.mDirection = 3;
    }

    @Override // com.android.camera.panorama.direction.DirectionFunction
    public boolean enabled() {
        return true;
    }

    @Override // com.android.camera.panorama.direction.DirectionFunction
    @JacocoForceIgnore
    public Size getPreviewSize() {
        return getVerticalPreviewSize();
    }
}
