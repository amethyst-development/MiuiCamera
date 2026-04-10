package x5;

import android.content.res.AssetFileDescriptor;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import java.lang.ref.WeakReference;
import v5.C3485a;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends d {
    public final AssetFileDescriptor d;

    public h(VideoPlayerView videoPlayerView, AssetFileDescriptor assetFileDescriptor, C3485a c3485a) {
        super(videoPlayerView, c3485a);
        this.d = assetFileDescriptor;
    }

    @Override // x5.d
    public final void e(WeakReference weakReference) {
        VideoPlayerView videoPlayerView = (VideoPlayerView) weakReference.get();
        if (videoPlayerView == null) {
            return;
        }
        videoPlayerView.setDataSource(this.d);
    }

    @Override // x5.d
    public final u5.c f() {
        return u5.c.f28756r;
    }

    @Override // x5.d
    public final u5.c g() {
        return u5.c.f28755q;
    }
}
