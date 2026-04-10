package com.android.camera.fragment.clone;

import Xb.C1113c;
import android.content.res.AssetFileDescriptor;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.ui.TextureVideoView;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends TextureVideoView.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AssetFileDescriptor f13950a;
    public final /* synthetic */ TextureVideoView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f13951c;

    public b(AssetFileDescriptor assetFileDescriptor, TextureVideoView textureVideoView, ImageView imageView) {
        this.f13950a = assetFileDescriptor;
        this.b = textureVideoView;
        this.f13951c = imageView;
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void a(int i10, int i11) {
        if (i10 == 3) {
            TextureVideoView textureVideoView = this.b;
            Integer num = (Integer) textureVideoView.getTag(R.id.clone_video_state);
            if (num == null || num.equals(1)) {
                this.f13951c.setVisibility(4);
                textureVideoView.setTag(R.id.clone_video_state, 0);
            }
        }
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void onPrepared() {
        C1113c.b(this.f13950a);
    }
}
