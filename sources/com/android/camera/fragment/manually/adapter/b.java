package com.android.camera.fragment.manually.adapter;

import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.AbstractC1571c;
import i2.InterfaceC2753i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<T> extends AbstractC1571c.a implements AbstractC1571c.InterfaceC0218c {
    protected InterfaceC2753i mZoomValueListener;

    @Override // com.android.camera.ui.J
    public abstract T mapPositionToValue(float f10);

    public abstract float mapValueToPosition(T t10);

    @Override // com.android.camera.ui.J
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public void onCustomWheelScroll(boolean z4) {
    }
}
