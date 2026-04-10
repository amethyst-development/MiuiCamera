package com.android.camera.ui;

/* JADX INFO: loaded from: classes2.dex */
public class ActivateColorImageView extends ActivateImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15890a;

    @Override // android.view.View
    public final boolean isActivated() {
        return this.f15890a;
    }

    @Override // com.android.camera.ui.ActivateImageView
    public final void setActiveOrColorFilter(boolean z4, int i10) {
        this.f15890a = z4;
        setColorFilter(i10);
    }
}
