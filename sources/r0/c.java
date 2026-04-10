package r0;

import android.widget.ImageView;
import com.android.camera.ui.FastmotionTextureVideoView;

/* JADX INFO: loaded from: classes.dex */
public final class c implements FastmotionTextureVideoView.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f27799a;

    public c(ImageView imageView) {
        this.f27799a = imageView;
    }

    @Override // com.android.camera.ui.FastmotionTextureVideoView.i
    public final void a(int i10) {
    }

    @Override // com.android.camera.ui.FastmotionTextureVideoView.i
    public final void stop() {
        this.f27799a.setVisibility(0);
    }
}
