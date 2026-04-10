package com.android.camera.ui;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: com.android.camera.ui.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1573d extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurBackgroundView f16901a;

    public C1573d(BlurBackgroundView blurBackgroundView) {
        this.f16901a = blurBackgroundView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        BlurBackgroundView blurBackgroundView = this.f16901a;
        outline.setRoundRect(0, 0, blurBackgroundView.getWidth(), blurBackgroundView.getHeight(), blurBackgroundView.getCornerRadius());
        outline.setAlpha(0.0f);
    }
}
