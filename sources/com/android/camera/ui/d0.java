package com.android.camera.ui;

import android.graphics.Bitmap;
import f6.InterfaceC2342g;

/* JADX INFO: loaded from: classes2.dex */
public interface d0 {
    boolean Db();

    void L6(InterfaceC2342g interfaceC2342g, Q0.b bVar);

    void T(int i10);

    void Td(int i10);

    int getDisplayRotation();

    boolean isPurePreview();

    void mi(Bitmap bitmap);

    void n();

    void onPreviewPixelsRead(byte[] bArr, int i10, int i11, De.c cVar, boolean z4);

    void onRenderRequested();

    void onSurfaceTextureUpdated(Q0.b bVar);

    void v4();
}
