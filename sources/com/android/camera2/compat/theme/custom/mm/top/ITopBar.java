package com.android.camera2.compat.theme.custom.mm.top;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.fragment.InterfaceC1480a;
import com.android.camera.fragment.top.FragmentTopAlert;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ITopBar extends S3.a, InterfaceC1480a, k3.j {
    @Override // com.android.camera.fragment.InterfaceC1480a
    /* bridge */ /* synthetic */ default void addPaddingProvideEvent(Runnable runnable) {
    }

    @Override // com.android.camera.fragment.InterfaceC1480a, k3.j
    /* synthetic */ boolean canProvide();

    /* bridge */ /* synthetic */ default void clearPaddingProvideEvent() {
    }

    int getFragmentInto();

    int getLayoutResourceId();

    FragmentTopAlert getTopAlert();

    void initView(View view);

    @Override // com.android.camera.fragment.InterfaceC1480a
    /* synthetic */ boolean isEnableClick();

    @Override // com.android.camera.fragment.InterfaceC1480a
    /* synthetic */ boolean needViewClear();

    @Override // com.android.camera.fragment.InterfaceC1480a
    /* synthetic */ void notifyAfterFrameAvailable(int i10);

    @Override // com.android.camera.fragment.InterfaceC1480a
    /* synthetic */ void notifyDataChanged(int i10, int i11);

    @Override // k3.j
    /* synthetic */ void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar);

    @Override // com.android.camera.fragment.InterfaceC1480a
    /* synthetic */ void notifyThemeChanged(int i10, int i11);

    void onAttach();

    void onDetach();

    @Override // k3.j
    /* synthetic */ void onLayoutChange(k3.g gVar, k3.g gVar2);

    @Override // com.android.camera.fragment.InterfaceC1480a
    /* synthetic */ void onShot(X.h hVar);

    void onStop();

    @Override // com.android.camera.fragment.InterfaceC1480a
    /* synthetic */ void provideAnimateElement(int i10, List list, int i11);

    @Override // com.android.camera.fragment.InterfaceC1480a
    /* synthetic */ void provideRotateItem(List list, int i10);

    @Override // S3.a
    /* synthetic */ void registerProtocol();

    @Override // com.android.camera.fragment.InterfaceC1480a
    /* synthetic */ void setClickEnable(boolean z4);

    @Override // S3.a
    /* synthetic */ void unRegisterProtocol();

    void updateView(View view, @Nullable Bundle bundle);
}
