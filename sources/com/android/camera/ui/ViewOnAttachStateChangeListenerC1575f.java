package com.android.camera.ui;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.android.camera.ui.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnAttachStateChangeListenerC1575f implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurBackgroundView f16911a;

    public ViewOnAttachStateChangeListenerC1575f(BlurBackgroundView blurBackgroundView) {
        this.f16911a = blurBackgroundView;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NonNull View view) {
        this.f16911a.setSupportBlur(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NonNull View view) {
    }
}
