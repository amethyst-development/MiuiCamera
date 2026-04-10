package com.android.camera.fragment;

import android.view.View;
import io.reactivex.Completable;
import java.util.List;

/* JADX INFO: renamed from: com.android.camera.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1480a {
    default void addPaddingProvideEvent(Runnable runnable) {
    }

    boolean canProvide();

    boolean isEnableClick();

    boolean needViewClear();

    void notifyAfterFrameAvailable(int i10);

    void notifyDataChanged(int i10, int i11);

    void notifyThemeChanged(int i10, int i11);

    void onShot(X.h hVar);

    void provideAnimateElement(int i10, List<Completable> list, int i11);

    void provideRotateItem(List<View> list, int i10);

    void setClickEnable(boolean z4);
}
