package com.android.camera.fragment.dialog;

import android.widget.ImageView;
import com.android.camera.ui.FastmotionTextureVideoView;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements FastmotionTextureVideoView.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f14043a;

    public b(ImageView imageView) {
        this.f14043a = imageView;
    }

    @Override // com.android.camera.ui.FastmotionTextureVideoView.i
    public final void a(int i10) {
        if (i10 == 3) {
            this.f14043a.setVisibility(8);
        }
    }

    @Override // com.android.camera.ui.FastmotionTextureVideoView.i
    public final void stop() {
        this.f14043a.setVisibility(0);
    }
}
